package cn.edu.admin.pojo.dto.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;

@Data
public class UpdatePwdDTO {

    @ApiModelProperty(value = "旧密码")
    @NotEmpty(message = "旧密码不能为空")
    @Length(min = 3, max = 12, message = "密码长度为3-12")
    private String oldPwd;

    @ApiModelProperty(value = "新密码")
    @NotEmpty(message = "新密码不能为空")
    @Length(min = 3, max = 12, message = "密码长度为3-12")
    private String newPwd;
}
