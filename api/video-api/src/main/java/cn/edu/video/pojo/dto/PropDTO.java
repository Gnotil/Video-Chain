package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PropDTO extends ItemsDTO {

    @ApiModelProperty(value = "视频ID")
    private Long videoId;
}
