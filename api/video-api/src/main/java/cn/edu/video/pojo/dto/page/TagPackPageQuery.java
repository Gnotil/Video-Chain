package cn.edu.video.pojo.dto.page;

import cn.edu.core.dto.BasePageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TagPackPageQuery extends BasePageQuery {

    @ApiModelProperty(value = "视频ID")
    private Long videoId;

    @ApiModelProperty(value = "码包状态")
    private Boolean status;

    @ApiModelProperty(value = "false升序/true降序，默认false")
    private boolean sort;
}
