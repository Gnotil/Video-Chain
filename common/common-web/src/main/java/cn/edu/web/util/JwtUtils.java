package cn.edu.web.util;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.SecurityConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import lombok.SneakyThrows;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Objects;

public class JwtUtils {

    @SneakyThrows
    public static JSONObject getJwtPayload() {
        ServletRequestAttributes sra = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = Objects.requireNonNull(sra).getRequest();
        String payload = request.getHeader(SecurityConstants.JWT_PAYLOAD_KEY);
        if (payload == null) {
            throw new GlobalException(Status.AUTHENTICATION_ENTRY_POINT);
        }
        return JSON.parseObject(URLDecoder.decode(payload, StandardCharsets.UTF_8.name()));
    }

    /**
     * 用户ID
     */
    public static Long getUserId() {
        return getJwtPayload().getLong(SecurityConstants.USER_ID_KEY);
    }

    /**
     * 用户ID（不抛出异常）
     */
    public static Long getUserIdNoException() {
        try {
            return getJwtPayload().getLong(SecurityConstants.USER_ID_KEY);
        } catch (Exception e) {
            return 0L; // 默认匿名用户
        }
    }

    /**
     * 用户名
     */
    public static String getUsername() {
        return getJwtPayload().getString(SecurityConstants.USER_NAME_KEY);
    }

    /**
     * 用户名（不抛出异常）
     */
    public static String getUsernameNoException() {
        try {
            return getJwtPayload().getString(SecurityConstants.USER_NAME_KEY);
        } catch (Exception e) {
            return "*"; // 默认匿名用户
        }
    }

    /**
     * 企业ID
     */
    public static Long getCompanyId() {
        return getJwtPayload().getLong(SecurityConstants.COMPANY_ID_KEY);
    }

    /**
     * 角色列表
     */
    public static List<String> getRoles() {
        List<String> roles = null;
        JSONObject payload = getJwtPayload();
        if (payload.containsKey(SecurityConstants.JWT_AUTHORITIES_KEY)) {
            roles = payload.getJSONArray(SecurityConstants.JWT_AUTHORITIES_KEY).toJavaList(String.class);
        }
        return roles;
    }

    /**
     * 是否GM
     */
    public static boolean isGM() {
        return getRoles().contains(UserRoleEnum.SUPER_ADMIN.getName());
    }

    /**
     * 是否非GM
     */
    public static boolean isNotGM() {
        return !isGM();
    }
}
