package cn.edu.core.utils;

public class Constants {

    // API路径
    public static final String API = "/api/v1"; // 来自 video-chain-admin
    public static final String APP_API = "/app-api/v1"; // 来自 video-chain-app
    public static final String APP_API_PATTERN = "/*/app-api/**"; // 匹配路径

    // 数据库
    public static final int BATCH_SIZE = 64;

    // 验证码
    public static final Integer CAPTCHA_WIDTH = 120;
    public static final Integer CAPTCHA_HEIGHT = 38;
    public static final Integer CAPTCHA_LENGTH = 4;
    public static final Integer CAPTCHA_EXPIRE = 60;
    public static final String CAPTCHA_KEY = "captcha:";

    // OAuth2
    public static final long OAUTH_EXPIRE = 60 * 10;
    public static final String OAUTH_USER = "oauth_user:";
    public static final String OAUTH_CLIENT = "oauth_client:";
    public static final String OAUTH_EXCHANGE = "oauth_exchange:";

    // RBAC
    public static final long RBAC_EXPIRE = 60 * 10;
    public static final String RBAC_RULE = "rbac_rule";
    public static final String RBAC_ROUTE = "rbac_route";

    // user
    public static final String CACHE_USER = "user";
    public static final String CACHE_COMPANY = "company";

    // video
    public static final String CACHE_PROP = "prop";
    public static final String CACHE_PHASE = "phase";
}
