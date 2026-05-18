package cn.edu.auth.config.extension.refresh;

import cn.edu.auth.enums.AuthenticationMethodEnum;
import cn.edu.auth.service.UserDetailsServiceImpl;
import cn.edu.auth.utils.RequestUtils;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.SecurityConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.AuthenticationUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Map;

/**
 * 刷新Token，再次认证
 */
@Slf4j
public class PreAuthenticatedUserDetailsService<T extends Authentication> implements AuthenticationUserDetailsService<T> {

    private final Map<String, UserDetailsService> userDetailsServiceMap;

    public PreAuthenticatedUserDetailsService(Map<String, UserDetailsService> userDetailsServiceMap) {
        this.userDetailsServiceMap = userDetailsServiceMap;
    }

    @Override
    public UserDetails loadUserDetails(T authentication) throws UsernameNotFoundException {
        // 区分客户端ID
        String clientId = RequestUtils.getOAuth2ClientId();
        UserDetailsService userDetailsService = userDetailsServiceMap.get(clientId);
        // 区分认证类型
        String methodName = RequestUtils.getAuthenticationMethod();
        AuthenticationMethodEnum authenticationMethodEnum = AuthenticationMethodEnum.getByName(methodName);
        log.info("PreAuthenticatedUserDetailsService: " + clientId + " " + methodName);
        // 自定义获取用户认证信息
        if (clientId.equals(SecurityConstants.CLIENT_VIDEO_CHAIN_ADMIN)) {
            switch (authenticationMethodEnum) {
                case USERNAME:
                case GM:
                    UserDetailsServiceImpl userDetailsServiceImpl = (UserDetailsServiceImpl) userDetailsService;
                    return userDetailsServiceImpl.loadUserByUsername(authentication.getName());
                default:
                    throw new GlobalException(Status.FORBIDDEN);
            }
        } else {
            return userDetailsService.loadUserByUsername(authentication.getName());
        }
    }
}
