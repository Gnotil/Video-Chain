package cn.edu.gateway.filter;

import cn.edu.gateway.async.TaskComponent;
import cn.edu.gateway.model.GatewayLog;
import cn.edu.gateway.utils.IpUtils;
import cn.edu.gateway.utils.JwtUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.reactivestreams.Publisher;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.factory.rewrite.CachedBodyOutputMessage;
import org.springframework.cloud.gateway.support.BodyInserterContext;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.cloud.sleuth.CurrentTraceContext;
import org.springframework.cloud.sleuth.Span;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.cloud.sleuth.instrument.web.WebFluxSleuthOperators;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.core.io.buffer.DataBufferFactory;
import org.springframework.core.io.buffer.DataBufferUtils;
import org.springframework.core.io.buffer.DefaultDataBufferFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.codec.HttpMessageReader;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.http.server.reactive.ServerHttpResponseDecorator;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserter;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.HandlerStrategies;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

// Gateway响应式编程
// ServerHttpRequest ≠ HttpServletRequest

@Slf4j
@Component
@AllArgsConstructor
public class AccessLogFilter implements GlobalFilter, Ordered {
    private static final List<MediaType> BODY_MEDIA_TYPE = Arrays.asList(
            MediaType.APPLICATION_JSON,
            MediaType.APPLICATION_FORM_URLENCODED);
    private static final List<HttpMessageReader<?>> messageReaders = HandlerStrategies.withDefaults().messageReaders();
    private final CurrentTraceContext currentTraceContext;
    private final FilterUrlsConfig filterUrlsConfig;
    private final TaskComponent taskComponent;
    private final Tracer tracer;

    private String getRequestId() {
        Span currentSpan = this.tracer.currentSpan();
        if (currentSpan != null) {
            return currentSpan.context().traceId();
        }
        return "UNKNOWN";
    }

    @Override
    public int getOrder() {
        return -1;
    }

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();

        // 基本信息
        GatewayLog info = new GatewayLog();
        info.setIp(IpUtils.getClientIp(request));
        info.setUri(request.getURI().getPath());
        info.setMethod(request.getMethodValue());
        info.setRequestParam(new JSONObject(new HashMap<>(request.getQueryParams().toSingleValueMap())).toJSONString());
        info.setRequestTime(new Date());

        // 操作用户
        info.setCompanyId(JwtUtils.getCompanyId(request));
        info.setUserId(JwtUtils.getUserId(request));
        info.setUsername(JwtUtils.getUsername(request));

        // body特殊处理
        MediaType mediaType = request.getHeaders().getContentType();
        if (BODY_MEDIA_TYPE.contains(mediaType)) {
            return writeBodyLog(exchange, chain, info);
        } else {
            return writeBasicLog(exchange, chain, info);
        }
    }

    /**
     * 参考: org.springframework.cloud.gateway.filter.factory.rewrite.ModifyRequestBodyGatewayFilterFactory apply
     */
    private Mono writeBodyLog(ServerWebExchange exchange, GatewayFilterChain chain, GatewayLog gatewayLog) {
        ServerRequest serverRequest = ServerRequest.create(exchange, messageReaders);

        // 解决 request body 只能读取一次问题
        Mono<String> modifiedBody = serverRequest.bodyToMono(String.class).flatMap(body -> {
            gatewayLog.setRequestBody(JSON.parseObject(body).toJSONString()); // RequestBody
            return Mono.just(body);
        });
        BodyInserter bodyInserter = BodyInserters.fromPublisher(modifiedBody, String.class);
        HttpHeaders headers = new HttpHeaders();
        headers.putAll(exchange.getRequest().getHeaders());
        // the new content type will be computed by bodyInserter
        // and then set in the request decorator
        headers.remove(HttpHeaders.CONTENT_LENGTH);

        CachedBodyOutputMessage outputMessage = new CachedBodyOutputMessage(exchange, headers);
        return bodyInserter.insert(outputMessage, new BodyInserterContext()).then(Mono.defer(() -> {
            ServerHttpRequest decoratedRequest = requestDecorate(exchange, headers, outputMessage);
            ServerHttpResponseDecorator decoratedResponse = recordResponseLog(exchange, gatewayLog);
            return chain.filter(exchange.mutate().request(decoratedRequest).response(decoratedResponse).build()).then(Mono.fromRunnable(() -> {
                writeAccessLog(exchange, gatewayLog);
            }));
        }));
    }

    /**
     * 参考: org.springframework.cloud.gateway.filter.factory.rewrite.ModifyRequestBodyGatewayFilterFactory decorate
     */
    private ServerHttpRequestDecorator requestDecorate(ServerWebExchange exchange, HttpHeaders headers, CachedBodyOutputMessage outputMessage) {
        return new ServerHttpRequestDecorator(exchange.getRequest()) {
            public HttpHeaders getHeaders() {
                long contentLength = headers.getContentLength();
                HttpHeaders httpHeaders = new HttpHeaders();
                httpHeaders.putAll(headers);
                if (contentLength > 0L) {
                    httpHeaders.setContentLength(contentLength);
                } else {
                    httpHeaders.set(HttpHeaders.TRANSFER_ENCODING, "chunked");
                }

                return httpHeaders;
            }

            public Flux<DataBuffer> getBody() {
                return outputMessage.getBody();
            }
        };
    }

    private ServerHttpResponseDecorator recordResponseLog(ServerWebExchange exchange, GatewayLog gatewayLog) {
        ServerHttpResponse response = exchange.getResponse();
        DataBufferFactory bufferFactory = response.bufferFactory();
        return new ServerHttpResponseDecorator(response) {
            @Override
            public Mono<Void> writeWith(Publisher<? extends DataBuffer> body) {
                if (body instanceof Flux) {
                    gatewayLog.setResponseTime(new Date());
                    // JSON响应类型
                    String mediaType = exchange.getAttribute(ServerWebExchangeUtils.ORIGINAL_RESPONSE_CONTENT_TYPE_ATTR);
                    if (StringUtils.isNotEmpty(mediaType) && mediaType.contains(MediaType.APPLICATION_JSON_VALUE)) {
                        Flux<? extends DataBuffer> fluxBody = Flux.from(body);
                        return super.writeWith(fluxBody.buffer().map(dataBuffers -> {
                            // 合并所有的流，解决截断乱码问题
                            DataBufferFactory dataBufferFactory = new DefaultDataBufferFactory();
                            DataBuffer join = dataBufferFactory.join(dataBuffers);
                            byte[] content = new byte[join.readableByteCount()];
                            join.read(content);

                            // 释放内存
                            DataBufferUtils.release(join);
                            String data = new String(content, StandardCharsets.UTF_8);

                            gatewayLog.setResponseData(JSON.parseObject(data).toJSONString()); // ResponseData
                            return bufferFactory.wrap(content);
                        }));
                    }
                }
                // if body is not a flux. never got there.
                return super.writeWith(body);
            }
        };
    }

    private Mono<Void> writeBasicLog(ServerWebExchange exchange, GatewayFilterChain chain, GatewayLog gatewayLog) {
        ServerHttpResponseDecorator decoratedResponse = recordResponseLog(exchange, gatewayLog);
        return chain.filter(exchange.mutate().response(decoratedResponse).build()).then(Mono.fromRunnable(() -> {
            writeAccessLog(exchange, gatewayLog);
        }));
    }

    private void writeAccessLog(ServerWebExchange exchange, GatewayLog gatewayLog) {
        // RequestId
        WebFluxSleuthOperators.withSpanInScope(tracer, currentTraceContext, exchange, () -> {
            log.info(gatewayLog.toString());

            // 过滤
            String uri = gatewayLog.getUri();
            for (String filterUrl : filterUrlsConfig.getUrls()) {
                if (uri.contains(filterUrl)) {
                    return;
                }
            }
            // 异步保存日志（优化方案：通过队列批量保存）
            taskComponent.addLog(gatewayLog);
        });
    }
}
