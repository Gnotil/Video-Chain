package cn.edu.video.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TagRecordVO extends BaseVO {
    private Long id;
    private Long videoId;
    private String videoName;
    private String code;
    private String qrcode;
    private Boolean status;
    private Boolean onlyFirst;
}
