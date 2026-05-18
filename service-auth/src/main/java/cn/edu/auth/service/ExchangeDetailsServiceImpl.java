package cn.edu.auth.service;

import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.auth.model.OAuthUserDetails;
import com.alibaba.fastjson.JSON;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ExchangeDetailsServiceImpl implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) {
        return null;
    }

    public UserDetails loadUser(AuthUser user) {
        log.info("========== loadUser: " + user);
        OAuthUserDetails userDetails = new OAuthUserDetails(user);
        log.info(JSON.toJSONString(userDetails));
        return userDetails;
    }
}
