package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class RoleVO extends BaseVO {
    private Long id;
    private String name;
    private String value;
    private Boolean disabled;
}
