package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class CompanyVO extends BaseVO {
    private Long id;
    private String name;
    private String uscc;
    private String legalPerson;
    private String legalId;
    private String contactInfo;
    private String businessLicense;
}
