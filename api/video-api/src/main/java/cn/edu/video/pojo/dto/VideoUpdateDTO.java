package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class VideoUpdateDTO {

    @ApiModelProperty(value = "视频名称")
    @NotEmpty(message = "视频名称不能为空")
    private String name;

    @ApiModelProperty(value = "视频描述")
    @NotEmpty(message = "视频描述不能为空")
    private String description;
}
