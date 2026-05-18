package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MenuVO extends BaseVO {
    private Long id;
    private Long pid;
    private String name;
    private String path;
    private String component;
    private String redirect;
    private String icon;
    private Integer sort;
    private Boolean hidden;
}
