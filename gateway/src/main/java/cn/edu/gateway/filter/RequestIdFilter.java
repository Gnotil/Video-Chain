package cn.edu.gateway.filter;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.sleuth.CurrentTraceContext;
import org.springframework.cloud.sleuth.Span;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.cloud.sleuth.instrument.web.WebFluxSleuthOperators;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

// Filter-> Interceptor->Aspect->Controller……

// https://github.com/spring-cloud/spring-cloud-sleuth/issues/1806
// WebFluxSleuthOperators.withSpanInScope(tracer, currentTraceContext, exchange, () -> ...);

@Slf4j
@Component
@AllArgsConstructor
public class RequestIdFilter implements GlobalFilter, Ordered {

    public static final String REQUEST_ID = "RequestId";
    private final CurrentTraceContext currentTraceContext;
    private final Tracer tracer;

    private String getRequestId() {
        Span currentSpan = this.tracer.currentSpan();
        if (currentSpan != null) {
            return currentSpan.context().traceId();
        }
        return "UNKNOWN";
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        return chain.filter(exchange).then(
                Mono.fromRunnable(() -> {
                    WebFluxSleuthOperators.withSpanInScope(tracer, currentTraceContext, exchange, () ->
                            exchange.getResponse().getHeaders().add(REQUEST_ID, getRequestId()));
                })
        );
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
