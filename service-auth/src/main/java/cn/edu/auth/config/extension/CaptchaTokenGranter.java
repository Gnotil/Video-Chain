package cn.edu.auth.config.extension;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.security.oauth2.provider.*;
import org.springframework.security.oauth2.provider.token.AbstractTokenGranter;
import org.springframework.security.oauth2.provider.token.AuthorizationServerTokenServices;

import java.util.HashMap;
import java.util.Map;

/**
 * 验证码
 */
public class CaptchaTokenGranter extends AbstractTokenGranter {

    private static final String GRANT_TYPE = "captcha";
    private final AuthenticationManager authenticationManager;
    private final RedisService redisService;

    public CaptchaTokenGranter(AuthorizationServerTokenServices tokenServices,
                               ClientDetailsService clientDetailsService,
                               OAuth2RequestFactory requestFactory,
                               AuthenticationManager authenticationManager,
                               RedisService redisService) {
        super(tokenServices, clientDetailsService, requestFactory, GRANT_TYPE);
        this.authenticationManager = authenticationManager;
        this.redisService = redisService;
    }

    @Override
    protected OAuth2Authentication getOAuth2Authentication(ClientDetails client, TokenRequest tokenRequest) {
        Map<String, String> parameters = new HashMap<>(tokenRequest.getRequestParameters());

        // 检查验证码
        String key = parameters.get("key");
        String code = parameters.get("code");
        if (StringUtils.isEmpty(key) || StringUtils.isEmpty(code)) {
            throw new GlobalException(Status.CAPTCHA_NOT_NULL);
        }
        key = Constants.CAPTCHA_KEY + key;
        String redisCode = (String) redisService.get(key);
        if (redisCode == null) {
            throw new GlobalException(Status.CAPTCHA_EXPIRE);
        } else if (!redisCode.equals(code.toLowerCase())) {
            throw new GlobalException(Status.CAPTCHA_ERROR);
        }
        redisService.delete(key);

        // NOTE: 参考账号密码模式
        String username = parameters.get("username");
        String password = parameters.get("password");
        Authentication userAuth = new UsernamePasswordAuthenticationToken(username, password);
        ((AbstractAuthenticationToken) userAuth).setDetails(parameters);

        try {
            userAuth = this.authenticationManager.authenticate(userAuth);
        } catch (Exception e) {
            throw new InvalidGrantException(e.getMessage());
        }

        if (userAuth != null && userAuth.isAuthenticated()) {
            OAuth2Request storedOAuth2Request = this.getRequestFactory().createOAuth2Request(client, tokenRequest);
            return new OAuth2Authentication(storedOAuth2Request, userAuth);
        } else {
            throw new InvalidGrantException("Could not authenticate user: " + username);
        }
    }
}
