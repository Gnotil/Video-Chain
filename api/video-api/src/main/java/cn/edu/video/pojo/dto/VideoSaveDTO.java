package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class VideoSaveDTO {

    @ApiModelProperty(value = "视频CID")
    @NotEmpty(message = "视频CID不能为空")
    private String cid;

    @ApiModelProperty(value = "视频名称")
    @NotEmpty(message = "视频名称不能为空")
    private String name;

    @ApiModelProperty(value = "视频描述")
    @NotEmpty(message = "视频描述不能为空")
    private String description;
}
