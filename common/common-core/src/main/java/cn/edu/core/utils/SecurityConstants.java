package cn.edu.core.utils;

public interface SecurityConstants {

    // 密码编码器：委托方式
    String ENCODER_NOOP = "{noop}"; // 明文
    String ENCODER_BCRYPT = "{bcrypt}"; // BCRYPT算法

    // 认证请求头
    String AUTHORIZATION_KEY = "Authorization";
    // JWT认证前缀
    String JWT_PREFIX = "Bearer ";
    // Basic认证前缀
    String BASIC_PREFIX = "Basic ";
    // 刷新Token
    String REFRESH_TOKEN_KEY = "refresh_token";
    // 客户端类型
    String CLIENT_VIDEO_CHAIN_ADMIN = "video-chain-admin"; // 管理端
    String CLIENT_VIDEO_CHAIN_APP = "video-chain-app"; // 移动端

    // 默认字段
    String JWT_PAYLOAD_KEY = "payload"; // 载体
    String JWT_JTI_KEY = "jti"; // 唯一标识
    String JWT_EXP_KEY = "exp"; // 过期时间（单位：秒）
    String JWT_AUTHORITIES_KEY = "authorities"; // 权限
    String AUTHORITY_PREFIX = "ROLE_"; // 权限前缀

    // 扩展字段
    String USER_ID_KEY = "userId"; // 用户ID
    String USER_NAME_KEY = "username"; // 用户名
    String COMPANY_ID_KEY = "companyId"; // 企业ID
    String AUTHENTICATION_METHOD_KEY = "authenticationMethod"; // 认证方式

    // 缓存：黑名单前缀
    String TOKEN_BLACKLIST_PREFIX = "auth:token:blacklist:";
}
