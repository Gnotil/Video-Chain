package cn.edu.admin.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class PermissionDTO {

    @ApiModelProperty(value = "父节点PID")
    private Long pid;

    @ApiModelProperty(value = "名字")
    @NotEmpty(message = "权限名字不能为空")
    private String name;

    @ApiModelProperty(value = "接口路径")
    private String url;

    @ApiModelProperty(value = "接口方法（*、GET、POST、PUT、DELETE等）")
    private String method;

    @ApiModelProperty(value = "按钮权限")
    private String btnPerm;

    @ApiModelProperty(value = "图标")
    private String icon;

    @ApiModelProperty(value = "排序")
    private Integer sort;

    public Long getPid() {
        return pid == null ? 0 : pid;
    }
}
