package cn.edu.video.pojo.dto.page;

import cn.edu.core.dto.BasePageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TagRecordPageQuery extends BasePageQuery {

    @ApiModelProperty(value = "视频ID")
    private Long videoId;

    @ApiModelProperty(value = "溯源码")
    private String code;

    @ApiModelProperty(value = "标签状态")
    private Boolean status;

    @ApiModelProperty(value = "false升序/true降序，默认false")
    private boolean sort;
}
