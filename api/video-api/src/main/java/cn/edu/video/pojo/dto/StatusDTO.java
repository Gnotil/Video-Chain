package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class StatusDTO {

    @ApiModelProperty(value = "IDs")
    @NotNull(message = "IDs不能为空")
    private List<Long> ids;

    @ApiModelProperty(value = "status")
    @NotNull(message = "status不能为空")
    private Boolean status;
}
