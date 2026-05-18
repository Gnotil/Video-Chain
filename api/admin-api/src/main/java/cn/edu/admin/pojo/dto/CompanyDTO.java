package cn.edu.admin.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class CompanyDTO {

    @ApiModelProperty(value = "企业名称")
    @NotEmpty(message = "企业名称不能为空")
    private String name;

    @ApiModelProperty(value = "统一社会信用代码")
    @NotEmpty(message = "统一社会信用代码不能为空")
    private String uscc;

    @ApiModelProperty(value = "法人姓名")
    private String legalPerson;

    @ApiModelProperty(value = "法人身份证号")
    private String legalId;

    @ApiModelProperty(value = "联系方式")
    private String contactInfo;

    @ApiModelProperty(value = "营业执照")
    private String businessLicense;
}
