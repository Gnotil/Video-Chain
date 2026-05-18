package cn.edu.admin.pojo.dto.user;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UserEnabledDTO {

    @ApiModelProperty(value = "用户状态")
    @NotNull(message = "用户状态不能为空")
    private Boolean enabled;
}
