package cn.edu.admin.facade;

import cn.edu.admin.components.MailService;
import cn.edu.admin.entity.SysUser;
import cn.edu.admin.pojo.dto.RegisterDTO;
import cn.edu.core.enums.UserRoleEnum;
import cn.hutool.core.convert.Convert;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@AllArgsConstructor
public class RegisterFacade {

    private final CompanyFacade companyFacade;
    private final MailService mailService;
    private final UserFacade userFacade;

    public void register(RegisterDTO DTO) {
        // 添加企业
        Long companyId = companyFacade.save(DTO.getCompany());
        // 添加用户
        SysUser user = Convert.convert(SysUser.class, DTO.getUser());
        user.setCompanyId(companyId);
        Long userId = userFacade.saveUser(user, UserRoleEnum.COMPANY_ADMIN);
        // 设置企业管理员
        companyFacade.setCompanyAdmin(companyId, userId);
        // 发送邮件
        String to = user.getEmail();
        String subject = "VIDEO-CHAIN 注册企业";
        String content = "注册成功！！！";
        mailService.send(to, subject, content);
    }
}
