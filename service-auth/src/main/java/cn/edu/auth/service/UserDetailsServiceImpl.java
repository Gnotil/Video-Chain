package cn.edu.auth.service;

import cn.edu.admin.api.AdminClient;
import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.auth.enums.AuthenticationMethodEnum;
import cn.edu.auth.model.OAuthUserDetails;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.security.auth.login.CredentialExpiredException;

@Slf4j
@Service
@AllArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdminClient adminClient;
    private final RedisService redisService;

    @SneakyThrows
    @Override
    public UserDetails loadUserByUsername(String username) {
        log.info("========== loadUserByUsername: " + username);
        OAuthUserDetails userDetails = null;
        AuthUser user = getOAuthUser(username);
        if (user != null) {
            userDetails = new OAuthUserDetails(user);
            userDetails.setAuthenticationMethod(AuthenticationMethodEnum.USERNAME.getName());
        }
        log.info(JSON.toJSONString(userDetails));
        if (user == null) {
            throw new UsernameNotFoundException(Status.USERNAME_NOT_FOUND.getMessage());
        } else if (!userDetails.isEnabled()) {
            throw new DisabledException(Status.ACCOUNT_DISABLED.getMessage());
        } else if (!userDetails.isAccountNonExpired()) {
            throw new AccountExpiredException(Status.ACCOUNT_EXPIRED.getMessage());
        } else if (!userDetails.isAccountNonLocked()) {
            throw new LockedException(Status.ACCOUNT_LOCKED.getMessage());
        } else if (!userDetails.isCredentialsNonExpired()) {
            throw new CredentialExpiredException(Status.CREDENTIALS_EXPIRED.getMessage());
        }
        return userDetails;
    }

    private AuthUser getOAuthUser(String username) {
        AuthUser user = (AuthUser) redisService.get(Constants.OAUTH_USER + username);
        if (user == null) {
            user = adminClient.getUserByUsername(username).getData();
            redisService.set(Constants.OAUTH_USER + username, user, Constants.OAUTH_EXPIRE);
        }
        return user;
    }
}
