package cn.edu.admin.pojo.dto.page;

import cn.edu.core.dto.PageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserPageQuery extends PageQuery {

    @ApiModelProperty(value = "企业ID")
    private Long companyId;

    @ApiModelProperty(value = "角色ID")
    private Long roleId;
}
