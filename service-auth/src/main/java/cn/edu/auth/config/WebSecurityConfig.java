package cn.edu.auth.config;

import cn.edu.auth.config.extension.exchange.ExchangeAuthenticationProvider;
import cn.edu.auth.service.ExchangeDetailsServiceImpl;
import cn.edu.auth.service.UserDetailsServiceImpl;
import cn.edu.redis.component.RedisService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@AllArgsConstructor
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    private final ExchangeDetailsServiceImpl exchangeDetailsService;
    private final RedisService redisService;
    private final UserDetailsServiceImpl userDetailsService;

    /**
     * Security接口拦截配置
     */
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.authorizeRequests()
                .antMatchers("/oauth/**", "/captcha").permitAll()
                .antMatchers("/",
                        "/csrf",
                        "/webjars/**",
                        "/swagger-ui.html",
                        "/swagger-resources/**",
                        "/v2/api-docs",
                        "/actuator/**").permitAll()
                .anyRequest().authenticated()
                .and()
                .csrf().disable();
    }

    @Bean
    public AuthenticationManager authenticationManagerBean() throws Exception {
        return super.authenticationManagerBean();
    }

    @Override
    public void configure(AuthenticationManagerBuilder auth) {
        auth.authenticationProvider(daoAuthenticationProvider()).
                authenticationProvider(exchangeAuthenticationProvider());
    }

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        // 用户不存在
        // true: 隐藏异常
        // false: 抛出异常
        provider.setHideUserNotFoundExceptions(false);
        return provider;
    }

    @Bean
    public ExchangeAuthenticationProvider exchangeAuthenticationProvider() {
        ExchangeAuthenticationProvider provider = new ExchangeAuthenticationProvider();
        provider.setUserDetailsService(exchangeDetailsService);
        provider.setRedisService(redisService);
        return provider;
    }

    /**
     * 密码编码器：委托方式
     * {noop}前缀 -> 明文
     * {bcrypt}前缀 -> BCRYPT算法
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
