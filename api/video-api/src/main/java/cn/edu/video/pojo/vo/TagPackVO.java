package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TagPackVO extends BaseVO {
    private Long id;
    private Long videoId;
    private String videoName;
    private Integer count;
    private Boolean status;
    private Boolean onlyFirst;
}
