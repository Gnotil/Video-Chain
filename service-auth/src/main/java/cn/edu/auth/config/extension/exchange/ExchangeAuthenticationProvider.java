package cn.edu.auth.config.extension.exchange;

import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.auth.service.ExchangeDetailsServiceImpl;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

@Data
public class ExchangeAuthenticationProvider implements AuthenticationProvider {

    private RedisService redisService;
    private UserDetailsService userDetailsService;

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        ExchangeAuthenticationToken authenticationToken = (ExchangeAuthenticationToken) authentication;
        String key = (String) authenticationToken.getPrincipal();

        // check
        if (StringUtils.isEmpty(key)) {
            throw new GlobalException(Status.KEY_NOT_NULL);
        }
        key = Constants.OAUTH_EXCHANGE + key;
        AuthUser user = (AuthUser) redisService.get(key);
        if (user == null) {
            throw new GlobalException(Status.KEY_ERROR);
        }
        redisService.delete(key);

        UserDetails userDetails = ((ExchangeDetailsServiceImpl) userDetailsService).loadUser(user);
        ExchangeAuthenticationToken result = new ExchangeAuthenticationToken(userDetails, authentication.getCredentials(), userDetails.getAuthorities());
        result.setDetails(authentication.getDetails());
        return result;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return ExchangeAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
