package cn.edu.gateway.utils;

import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;

import java.net.InetSocketAddress;
import java.util.Objects;

public class IpUtils {

    public static String getClientIp(ServerHttpRequest request) {
        String[] headerNames = new String[]{"X-Forwarded-For", "X-Real-IP", "Proxy-Client-IP", "WL-Proxy-Client-IP", "HTTP_CLIENT_IP", "HTTP_X_FORWARDED_FOR"};
        HttpHeaders headers = request.getHeaders();
        for (String headerName : headerNames) {
            String ip = headers.getFirst(headerName);
            if (ip != null && ip.length() != 0 && !"unknown".equalsIgnoreCase(ip)) {
                return getMultistageReverseProxyIp(ip);
            }
        }
        InetSocketAddress remoteAddress = request.getRemoteAddress();
        return Objects.requireNonNull(remoteAddress).getAddress().getHostAddress();
    }

    private static String getMultistageReverseProxyIp(String ip) {
        // X-Forwarded-For 多次反向代理后会有多个ip值，第一个ip才是真实ip
        if (ip.contains(",")) {
            return ip.split(",")[0];
        }
        // others
        return ip;
    }
}
