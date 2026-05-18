package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class ScanVO extends BaseVO {
    private Long id;
    private Long videoId;
    private String videoName;
    private String code;
    private String ip;
    private String location;
    private String longitude;
    private String latitude;
}
