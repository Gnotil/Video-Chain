package cn.edu.auth.utils;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.SecurityConstants;
import cn.hutool.core.codec.Base64;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.nimbusds.jose.JWSObject;
import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;

public class RequestUtils {

    /**
     * 客户端ID
     */
    @SneakyThrows
    public static String getOAuth2ClientId() {
        ServletRequestAttributes sra = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = Objects.requireNonNull(sra).getRequest();
        // 从请求头获取Authorization
        String basic = request.getHeader(SecurityConstants.AUTHORIZATION_KEY);
        if (StringUtils.isEmpty(basic) || !StringUtils.startsWithIgnoreCase(basic, SecurityConstants.BASIC_PREFIX)) {
            throw new GlobalException(Status.FORBIDDEN);
        }
        basic = basic.substring(SecurityConstants.BASIC_PREFIX.length());
        String basicPlainText = new String(Base64.decode(basic));
        return basicPlainText.split(":")[0]; // client:secret
    }

    /**
     * 认证方式
     */
    @SneakyThrows
    public static String getAuthenticationMethod() {
        ServletRequestAttributes sra = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = Objects.requireNonNull(sra).getRequest();
        // 从请求参数获取refreshToken
        String refreshToken = request.getParameter(SecurityConstants.REFRESH_TOKEN_KEY);
        String payload = JWSObject.parse(refreshToken).getPayload().toString();
        JSONObject jsonObject = JSON.parseObject(payload);
        return jsonObject.getString(SecurityConstants.AUTHENTICATION_METHOD_KEY);
    }
}
