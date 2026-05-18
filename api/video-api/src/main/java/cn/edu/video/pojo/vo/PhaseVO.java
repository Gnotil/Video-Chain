package cn.edu.video.pojo.vo;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PhaseVO extends ItemsVO {
    private String txId;
}
