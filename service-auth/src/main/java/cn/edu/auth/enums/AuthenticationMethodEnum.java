package cn.edu.auth.enums;

import lombok.Getter;

@Getter
public enum AuthenticationMethodEnum {

    USERNAME("username", "用户名"),
    GM("gm", "超管进入企业后台"),
    OPENID("wechat", "微信登录"); // 暂未实现

    private final String desc;
    private final String name;

    AuthenticationMethodEnum(String name, String desc) {
        this.name = name;
        this.desc = desc;
    }

    public static AuthenticationMethodEnum getByName(String name) {
        AuthenticationMethodEnum methodEnum = null;
        for (AuthenticationMethodEnum item : values()) {
            if (item.getName().equals(name)) {
                methodEnum = item;
                break;
            }
        }
        return methodEnum;
    }
}
