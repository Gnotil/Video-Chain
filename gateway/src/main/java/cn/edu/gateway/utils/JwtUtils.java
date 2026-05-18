package cn.edu.gateway.utils;

import cn.edu.core.utils.SecurityConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.nimbusds.jose.JWSObject;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.server.reactive.ServerHttpRequest;

public class JwtUtils {

    @SneakyThrows
    public static String getJwtPayload(ServerHttpRequest request) {
        String token = request.getHeaders().getFirst(SecurityConstants.AUTHORIZATION_KEY);
        if (StringUtils.isEmpty(token) || !StringUtils.startsWithIgnoreCase(token, SecurityConstants.JWT_PREFIX)) {
            return null;
        }
        token = token.substring(SecurityConstants.JWT_PREFIX.length());
        return JWSObject.parse(token).getPayload().toString();
    }

    /**
     * 企业ID
     */
    public static Long getCompanyId(ServerHttpRequest request) {
        JSONObject jsonObject = JSON.parseObject(getJwtPayload(request));
        return jsonObject == null ? 0L : jsonObject.getLong(SecurityConstants.COMPANY_ID_KEY);
    }

    /**
     * 用户ID
     */
    public static Long getUserId(ServerHttpRequest request) {
        JSONObject jsonObject = JSON.parseObject(getJwtPayload(request));
        return jsonObject == null ? 0L : jsonObject.getLong(SecurityConstants.USER_ID_KEY);
    }

    /**
     * 用户名
     */
    public static String getUsername(ServerHttpRequest request) {
        JSONObject jsonObject = JSON.parseObject(getJwtPayload(request));
        return jsonObject == null ? "*" : jsonObject.getString(SecurityConstants.USER_NAME_KEY);
    }
}
