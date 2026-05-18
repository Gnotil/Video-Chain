package cn.edu.gateway.filter;

import cn.edu.gateway.utils.IpUtils;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Component
public class ClientIpFilter implements WebFilter {

    private static final String HEADER_X_REAL_IP = "X-Forwarded-For";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String clientIp = IpUtils.getClientIp(request);
        ServerHttpRequest newRequest = exchange.getRequest().mutate()
                .header(HEADER_X_REAL_IP, clientIp).build();
        ServerWebExchange newExchange = exchange.mutate().request(newRequest).build();
        return chain.filter(newExchange);
    }
}
