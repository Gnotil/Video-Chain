package cn.edu.core.enums;

import lombok.Getter;

import java.util.Objects;
import java.util.stream.Stream;

@Getter
public enum UserRoleEnum {

    SUPER_ADMIN(1L, "SUPER_ADMIN", "超级管理员"),
    COMPANY_ADMIN(2L, "COMPANY_ADMIN", "企业管理员"),
    COMPANY_MEMBER(3L, "COMPANY_MEMBER", "企业员工"),
    USER(4L, "USER", "普通用户");

    private final Long code;
    private final String desc;
    private final String name;

    UserRoleEnum(Long code, String name, String desc) {
        this.code = code;
        this.name = name;
        this.desc = desc;
    }

    public static UserRoleEnum of(Long code) {
        Objects.requireNonNull(code);
        return Stream.of(values())
                .filter(value -> value.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(code + " Not Exist"));
    }
}
