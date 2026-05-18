package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PermissionVO extends BaseVO {
    private Long id;
    private Long pid;
    private String name;
    private String url;
    private String method;
    private String btnPerm;
    private String icon;
    private Integer sort;
}
