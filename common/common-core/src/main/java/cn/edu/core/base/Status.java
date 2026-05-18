package cn.edu.core.base;

import lombok.Getter;

@Getter
public enum Status {

    // 服务器
    SUCCESS(0, "SUCCESS"),
    FAILURE(250, "FAILURE"),
    FORBIDDEN(403, "拒绝执行"),
    NOT_FOUND(404, "请求失败"),
    BIND_EXCEPTION(999, "参数错误"),

    // 认证权限
    TOKEN_ACCESS_FORBIDDEN(1000, "Token不允许使用！"),
    ACCESS_DENIED(1001, "权限不足：拒绝访问"),
    AUTHENTICATION_ENTRY_POINT(1002, "权限不足：token无效/token过期"),
    USERNAME_NOT_FOUND(1003, "认证失败：用户不存在"),
    INVALID_GRANT(1004, "认证失败：密码错误"),
    ACCOUNT_DISABLED(1005, "认证失败：账号不可用"),
    ACCOUNT_EXPIRED(1006, "认证失败：账号过期"),
    ACCOUNT_LOCKED(1007, "认证失败：账号锁定"),
    CREDENTIALS_EXPIRED(1008, "认证失败：证书过期"),
    KEY_NOT_NULL(1010, "Key不能为空！"),
    KEY_ERROR(1011, "Key错误！"),

    // 基础组件
    FILE_UPLOAD_ERROR(2000, "IPFS上传失败！"),
    FILE_DOWNLOAD_ERROR(2001, "IPFS下载失败！"),
    CAPTCHA_NOT_NULL(2010, "验证码不能为空！"),
    CAPTCHA_EXPIRE(2011, "验证码过期！"),
    CAPTCHA_ERROR(2012, "验证码错误！"),
    MAIL_SEND_ERROR(2020, "发送邮件失败！"),
    MAP_LOCATION_ERROR(2030, "地图定位服务出错！"),

    // 用户
    USERNAME_EXIST(10000, "用户已经存在！"),
    COMPANY_USE_EXCEPTION(10001, "企业下还有用户！"),
    ROLE_USE_EXCEPTION(10002, "角色下还有用户！"),
    ROLE_NOT_DELETE(10003, "不允许删除角色！"),
    MENU_USE_EXCEPTION(10004, "菜单下还有子节点！"),
    PERMISSION_USE_EXCEPTION(10005, "权限下还有子节点！"),

    // 溯源
    TRACE_PROP_NOT_FOUND(20000, "属性不存在，无法修改/删除！"),
    TRACE_PROP_ON_CHAIN(20001, "属性已经上链，无法修改/删除！"),
    TRACE_PHASE_NOT_FOUND(20002, "环节不存在，无法修改/删除！"),
    TRACE_PHASE_ON_CHAIN(20003, "环节已经上链，无法修改/删除！"),
    TRACE_NOT_FOUND(20010, "溯源不存在！"),
    TRACE_NOT_OPEN(20010, "溯源码已关闭，溯源数据不可见！"),
    TRACE_NOT_FIRST(20010, "非首次扫码，溯源数据不可见！"),
    TRACE_IS_ERROR(20011, "溯源数据和区块链数据不一致，可能发生篡改！"),

    PACK_NOT_FOUND(30000, "码包不存在"),

    // FISCO
    FISCO_ERROR(50000, "FISCO：操作失败！"),
    WEBASE_REQUEST_FAILED(50010, "WeBASE请求失败"),
    DECODE_ABI_NOT_FOUND(50020, "仓库没有登记ABI模板"),
    DECODE_INPUT_FAILED(50021, "input解析失败"),
    DECODE_OUTPUT_FAILED(50022, "output解析失败"),
    DECODE_LOG_FAILED(50023, "log解析失败"),
    DECODE_DEPLOY_FAILED(50024, "部署解析失败"),
    DECODE_TRANSACTION_FAILED(50025, "交易解析失败"),
    ;

    private final Integer code;
    private final String message;

    Status(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
