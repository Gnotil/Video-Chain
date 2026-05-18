package cn.edu.auth.config;

import cn.edu.auth.config.extension.CaptchaTokenGranter;
import cn.edu.auth.config.extension.exchange.ExchangeTokenGranter;
import cn.edu.auth.config.extension.refresh.PreAuthenticatedUserDetailsService;
import cn.edu.auth.model.OAuthUserDetails;
import cn.edu.auth.service.ClientDetailsServiceImpl;
import cn.edu.auth.service.UserDetailsServiceImpl;
import cn.edu.core.utils.SecurityConstants;
import cn.edu.redis.component.RedisService;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.oauth2.common.DefaultOAuth2AccessToken;
import org.springframework.security.oauth2.config.annotation.configurers.ClientDetailsServiceConfigurer;
import org.springframework.security.oauth2.config.annotation.web.configuration.AuthorizationServerConfigurerAdapter;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableAuthorizationServer;
import org.springframework.security.oauth2.config.annotation.web.configurers.AuthorizationServerEndpointsConfigurer;
import org.springframework.security.oauth2.provider.CompositeTokenGranter;
import org.springframework.security.oauth2.provider.TokenGranter;
import org.springframework.security.oauth2.provider.token.DefaultTokenServices;
import org.springframework.security.oauth2.provider.token.TokenEnhancer;
import org.springframework.security.oauth2.provider.token.TokenEnhancerChain;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.store.KeyStoreKeyFactory;
import org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationProvider;

import java.security.KeyPair;
import java.util.*;

@Configuration
@AllArgsConstructor
@EnableAuthorizationServer
public class AuthorizationServerConfig extends AuthorizationServerConfigurerAdapter {

    private final AuthenticationManager authenticationManager;
    private final ClientDetailsServiceImpl clientDetailsService;
    private final JwtConfig jwtConfig;
    private final RedisService redisService;
    private final UserDetailsServiceImpl userDetailsService;

    @SneakyThrows
    @Override
    public void configure(ClientDetailsServiceConfigurer clients) {
        clients.withClientDetails(clientDetailsService);
    }

    @Override
    public void configure(AuthorizationServerEndpointsConfigurer endpoints) {
        TokenEnhancerChain tokenEnhancerChain = new TokenEnhancerChain();
        List<TokenEnhancer> tokenEnhancers = new ArrayList<>();
        tokenEnhancers.add(tokenEnhancer());
        tokenEnhancers.add(jwtAccessTokenConverter());
        tokenEnhancerChain.setTokenEnhancers(tokenEnhancers);
        // 默认授权模式
        List<TokenGranter> granterList = new ArrayList<>(Collections.singletonList(endpoints.getTokenGranter()));
        // 添加模式：验证码
        granterList.add(new CaptchaTokenGranter(
                endpoints.getTokenServices(),
                endpoints.getClientDetailsService(),
                endpoints.getOAuth2RequestFactory(),
                authenticationManager, redisService));
        // 添加模式：Key换取Token
        granterList.add(new ExchangeTokenGranter(
                endpoints.getTokenServices(),
                endpoints.getClientDetailsService(),
                endpoints.getOAuth2RequestFactory(),
                authenticationManager));
        CompositeTokenGranter compositeTokenGranter = new CompositeTokenGranter(granterList);
        endpoints.authenticationManager(authenticationManager)
                .accessTokenConverter(jwtAccessTokenConverter())
                .tokenEnhancer(tokenEnhancerChain)
                .tokenGranter(compositeTokenGranter)
                .tokenServices(tokenServices(endpoints));
    }

    public DefaultTokenServices tokenServices(AuthorizationServerEndpointsConfigurer endpoints) {
        DefaultTokenServices tokenServices = new DefaultTokenServices();
        tokenServices.setTokenStore(endpoints.getTokenStore());
        tokenServices.setClientDetailsService(endpoints.getClientDetailsService());
        tokenServices.setTokenEnhancer(endpoints.getTokenEnhancer());
        tokenServices.setSupportRefreshToken(true);
        // 重复使用：token刷新时，refresh_token的过期时间不改变。
        // 非重复使用：token刷新时，refresh_token的过期时间延续。
        tokenServices.setReuseRefreshToken(false);
        // 代码设置无效，配置数据库表字段
        // oauth_client_details: access_token_validity, refresh_token_validity
        tokenServices.setAccessTokenValiditySeconds(-1);
        tokenServices.setRefreshTokenValiditySeconds(-1);

        // 自定义映射
        Map<String, UserDetailsService> clientUserDetailsServiceMap = new HashMap<>();
        clientUserDetailsServiceMap.put(SecurityConstants.CLIENT_VIDEO_CHAIN_ADMIN, userDetailsService); // 管理端
        clientUserDetailsServiceMap.put(SecurityConstants.CLIENT_VIDEO_CHAIN_APP, null); // 移动端
        PreAuthenticatedAuthenticationProvider provider = new PreAuthenticatedAuthenticationProvider();

        // 根据客户端ID、认证方式，自定义获取用户认证信息
        provider.setPreAuthenticatedUserDetailsService(new PreAuthenticatedUserDetailsService<>(clientUserDetailsServiceMap));
        tokenServices.setAuthenticationManager(new ProviderManager(Collections.singletonList(provider)));
        return tokenServices;
    }

    /**
     * JWT签名
     */
    @Bean
    public JwtAccessTokenConverter jwtAccessTokenConverter() {
        JwtAccessTokenConverter converter = new JwtAccessTokenConverter();
        converter.setKeyPair(keyPair());
        return converter;
    }

    /**
     * 加载密钥对
     */
    @Bean
    public KeyPair keyPair() {
        Resource resource = new ClassPathResource(jwtConfig.getPrivateKey());
        char[] password = jwtConfig.getPassword().toCharArray();
        KeyStoreKeyFactory factory = new KeyStoreKeyFactory(resource, password);
        return factory.getKeyPair("jwt", password);
    }

    /**
     * JWT扩展字段
     */
    @Bean
    public TokenEnhancer tokenEnhancer() {
        return (accessToken, authentication) -> {
            Map<String, Object> additionalInfo = new HashMap<>();
            OAuthUserDetails OAuthUserDetails = (OAuthUserDetails) authentication.getUserAuthentication().getPrincipal();
            additionalInfo.put(SecurityConstants.USER_ID_KEY, OAuthUserDetails.getUserId());
            additionalInfo.put(SecurityConstants.USER_NAME_KEY, OAuthUserDetails.getUsername());
            additionalInfo.put(SecurityConstants.COMPANY_ID_KEY, OAuthUserDetails.getCompanyId());
            additionalInfo.put(SecurityConstants.AUTHENTICATION_METHOD_KEY, OAuthUserDetails.getAuthenticationMethod());
            ((DefaultOAuth2AccessToken) accessToken).setAdditionalInformation(additionalInfo);
            return accessToken;
        };
    }
}
