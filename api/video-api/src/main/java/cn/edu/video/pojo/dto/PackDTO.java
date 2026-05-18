package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class PackDTO {

    @ApiModelProperty(value = "视频ID")
    @NotNull(message = "视频ID不能为空")
    private Long videoId;

    @ApiModelProperty(value = "数量")
    @NotNull(message = "数量不能为空")
    private Long count;
}
