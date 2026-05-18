package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VideoVO extends BaseVO {
    private Long id;
    private String cid;
    private String name;
    private String description;
}
