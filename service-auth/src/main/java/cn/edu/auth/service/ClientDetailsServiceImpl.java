package cn.edu.auth.service;

import cn.edu.admin.api.AdminClient;
import cn.edu.admin.pojo.model.AuthClient;
import cn.edu.core.utils.Constants;
import cn.edu.core.utils.SecurityConstants;
import cn.edu.redis.component.RedisService;
import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.provider.ClientDetails;
import org.springframework.security.oauth2.provider.ClientDetailsService;
import org.springframework.security.oauth2.provider.client.BaseClientDetails;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class ClientDetailsServiceImpl implements ClientDetailsService {

    private final AdminClient adminClient;
    private final RedisService redisService;

    @SneakyThrows
    @Override
    public ClientDetails loadClientByClientId(String clientId) {
        log.info("========== loadClientByClientId: " + clientId);
        BaseClientDetails clientDetails = (BaseClientDetails) redisService.get(Constants.OAUTH_CLIENT + clientId);
        if (clientDetails == null) {
            AuthClient client = adminClient.getClientById(clientId).getData();
            clientDetails = new BaseClientDetails(
                    client.getClientId(),
                    client.getResourceIds(),
                    client.getScope(),
                    client.getAuthorizedGrantTypes(),
                    client.getAuthorities(),
                    client.getWebServerRedirectUri()
            );
            clientDetails.setClientSecret(SecurityConstants.ENCODER_NOOP + client.getClientSecret()); // 明文
            clientDetails.setAccessTokenValiditySeconds(client.getAccessTokenValidity());
            clientDetails.setRefreshTokenValiditySeconds(client.getRefreshTokenValidity());
            redisService.set(Constants.OAUTH_CLIENT + clientId, clientDetails, Constants.OAUTH_EXPIRE);
        }
        log.info(JSON.toJSONString(clientDetails));
        return clientDetails;
    }
}
