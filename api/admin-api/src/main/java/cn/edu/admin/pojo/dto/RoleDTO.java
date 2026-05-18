package cn.edu.admin.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class RoleDTO {

    @ApiModelProperty(value = "角色名字")
    @NotEmpty(message = "角色名字不能为空")
    private String name;

    @ApiModelProperty(value = "角色标签")
    @NotEmpty(message = "角色标签不能为空")
    private String value;
}
