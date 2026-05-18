package cn.edu.gateway.filter;

import cn.edu.core.base.Status;
import cn.edu.core.utils.SecurityConstants;
import cn.edu.gateway.utils.JwtUtils;
import cn.edu.gateway.utils.ResponseUtils;
import cn.edu.redis.component.RedisService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Component
@AllArgsConstructor
public class PayloadFilter implements WebFilter {

    private final RedisService redisService;

    @SneakyThrows
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        // Authentication: Bearer xxx
        String payload = JwtUtils.getJwtPayload(request);
        if (payload == null) { // 如果没有设置Authentication
            return chain.filter(exchange); // 就不设置payload
        }
        if (isBlack(payload)) {
            ServerHttpResponse response = exchange.getResponse();
            return ResponseUtils.writeErrorInfo(response, Status.TOKEN_ACCESS_FORBIDDEN);
        }
        ServerHttpRequest newRequest = exchange.getRequest().mutate()
                .header(SecurityConstants.JWT_PAYLOAD_KEY, URLEncoder.encode(payload, StandardCharsets.UTF_8.name())).build();
        ServerWebExchange newExchange = exchange.mutate().request(newRequest).build();
        return chain.filter(newExchange);
    }

    // 检查是否黑名单（logout注销）
    private boolean isBlack(String payload) {
        JSONObject jsonObject = JSON.parseObject(payload);
        String jti = jsonObject.getString(SecurityConstants.JWT_JTI_KEY);
        return redisService.hasKey(SecurityConstants.TOKEN_BLACKLIST_PREFIX + jti);
    }
}
