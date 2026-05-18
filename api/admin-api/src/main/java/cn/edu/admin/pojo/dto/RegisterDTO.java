package cn.edu.admin.pojo.dto;

import cn.edu.admin.pojo.dto.user.UserAddDTO;
import lombok.Data;

import javax.validation.Valid;

@Data
public class RegisterDTO {

    @Valid
    private CompanyDTO company;

    @Valid
    private UserAddDTO user;
}
