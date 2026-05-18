package cn.edu.gateway.auth;

import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.Constants;
import cn.edu.core.utils.SecurityConstants;
import cn.edu.gateway.facade.RuleFacade;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpMethod;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.ReactiveAuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.server.authorization.AuthorizationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@AllArgsConstructor
public class ResourceServerManager implements ReactiveAuthorizationManager<AuthorizationContext> {

    private final RuleFacade ruleFacade;

    @Override
    public Mono<AuthorizationDecision> check(Mono<Authentication> mono, AuthorizationContext authorizationContext) {
        ServerHttpRequest request = authorizationContext.getExchange().getRequest();
        // 跨域放行
        if (request.getMethod() == HttpMethod.OPTIONS) {
            return Mono.just(new AuthorizationDecision(true));
        }
        PathMatcher pathMatcher = new AntPathMatcher();
        String method = request.getMethodValue();
        String path = request.getURI().getPath();
        String restfulPath = method + ":" + path;

        // 移动端请求
        if (pathMatcher.match(Constants.APP_API_PATTERN, path)) {
            // 需要认证，无需鉴权
            String token = request.getHeaders().getFirst(SecurityConstants.AUTHORIZATION_KEY);
            if (StringUtils.isNotEmpty(token) && StringUtils.startsWithIgnoreCase(token, SecurityConstants.JWT_PREFIX)) {
                return Mono.just(new AuthorizationDecision(true));
            } else {
                return Mono.just(new AuthorizationDecision(false));
            }
        }

        // URL-权限-角色
        // [{'key':'GET:/api/v1/users/*','value':['ADMIN','USER']},...]
        Map<String, Object> ruleMap = ruleFacade.listRule();

        // 获取拥有访问请求路径权限的角色
        List<String> authorizedRoles = new ArrayList<>();
        boolean requireCheck = false; // 默认不用鉴权
        for (Map.Entry<String, Object> permRoles : ruleMap.entrySet()) {
            String perm = permRoles.getKey();
            if (pathMatcher.match(perm, restfulPath)) {
                List<String> roles = Convert.toList(String.class, permRoles.getValue());
                authorizedRoles.addAll(Convert.toList(String.class, roles));
                if (!requireCheck) {
                    requireCheck = true;
                }
            }
        }
        if (!requireCheck) {
            return Mono.just(new AuthorizationDecision(true));
        }

        // 判断用户是否拥有访问权限
        return mono
                .filter(Authentication::isAuthenticated)
                .flatMapIterable(Authentication::getAuthorities)
                .map(GrantedAuthority::getAuthority)
                .any(authority -> {
                    String roleCode = authority.substring(SecurityConstants.AUTHORITY_PREFIX.length());
                    if (UserRoleEnum.SUPER_ADMIN.getName().equals(roleCode)) {
                        return true; // 超管放行
                    }
                    return CollectionUtil.isNotEmpty(authorizedRoles) && authorizedRoles.contains(roleCode);
                })
                .map(AuthorizationDecision::new)
                .defaultIfEmpty(new AuthorizationDecision(false));
    }
}
