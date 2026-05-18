package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class UserRecordVO extends BaseVO {

    // 用户基本信息
    private Long id;
    private Long companyId;
    private String companyName;
    private String username;
    private String name;
    private String phone;
    private String email;
    private String avatar;
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    private Date birthday;
    private Integer gender;
    private Boolean enabled;

    // 用户角色
    private List<RoleVO> roles;
}
