package cn.edu.admin.pojo.dto.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Data
public class UserAddDTO {

    @ApiModelProperty(value = "企业ID")
    private Long companyId;

    @ApiModelProperty(value = "账号")
    @NotEmpty(message = "账号不能为空")
    @Length(min = 3, max = 12, message = "账号长度为3-12")
    private String username;

    @ApiModelProperty(value = "密码")
    @NotEmpty(message = "密码不能为空")
    @Length(min = 3, max = 12, message = "密码长度为3-12")
    private String password;

    @ApiModelProperty(value = "姓名")
    @NotEmpty(message = "姓名不能为空")
    @Length(min = 2, max = 6, message = "姓名长度为3-12")
    private String name;

    @ApiModelProperty(value = "手机")
    @NotEmpty(message = "手机不能为空")
    @Pattern(regexp = "^1[3456789]\\d{9}$", message = "手机不符合Phone规范")
    private String phone;

    @ApiModelProperty(value = "邮箱")
    @NotEmpty(message = "邮箱不能为空")
    @Email(message = "邮箱不符合Email规范")
    private String email;
}
