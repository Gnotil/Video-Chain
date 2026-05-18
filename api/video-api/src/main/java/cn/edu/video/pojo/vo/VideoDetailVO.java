package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class VideoDetailVO extends BaseVO {
    private VideoVO video;
    private PropVO prop;
    private List<PhaseVO> phases;
}
