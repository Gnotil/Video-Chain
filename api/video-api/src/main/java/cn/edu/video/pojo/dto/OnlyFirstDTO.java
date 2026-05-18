package cn.edu.video.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class OnlyFirstDTO {

    @ApiModelProperty(value = "IDs")
    @NotNull(message = "IDs不能为空")
    private List<Long> ids;

    @ApiModelProperty(value = "onlyFirst")
    @NotNull(message = "onlyFirst不能为空")
    private Boolean onlyFirst;
}
