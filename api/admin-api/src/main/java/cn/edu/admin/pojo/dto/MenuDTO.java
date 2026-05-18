package cn.edu.admin.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class MenuDTO {

    @ApiModelProperty(value = "父节点PID")
    private Long pid;

    @ApiModelProperty(value = "名字")
    @NotEmpty(message = "名字不能为空")
    private String name;

    @ApiModelProperty(value = "路由路径")
    private String path;

    @ApiModelProperty(value = "组件路径")
    private String component;

    @ApiModelProperty(value = "重定向路径")
    private String redirect;

    @ApiModelProperty(value = "图标")
    private String icon;

    @ApiModelProperty(value = "排序")
    private Integer sort;

    @ApiModelProperty(value = "是否隐藏")
    private Boolean hidden;

    public Long getPid() {
        return pid == null ? 0 : pid;
    }
}
