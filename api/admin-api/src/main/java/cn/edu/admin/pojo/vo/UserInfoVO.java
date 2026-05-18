package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserInfoVO extends BaseVO {

    // 当前登录用户基本信息
    private Long id;
    private Long companyId;
    private String username;
    private String name;
    private String phone;
    private String email;
    private String avatar;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date birthday;
    private Integer gender;
    private Boolean enabled;

    // 当前登录用户拥有的角色
    private List<String> roles;

    // 当前登录用户拥有的按钮权限（接口权限不对外提供）
    private List<String> perms;
}
