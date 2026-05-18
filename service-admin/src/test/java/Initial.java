import cn.edu.admin.facade.RegisterFacade;
import cn.edu.admin.pojo.dto.CompanyDTO;
import cn.edu.admin.pojo.dto.RegisterDTO;
import cn.edu.admin.pojo.dto.user.UserAddDTO;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class Initial extends BaseTest {

    @Autowired
    private RegisterFacade registerFacade;

    @Test
    public void generateAdmin() {
        // 企业
        CompanyDTO companyDTO = new CompanyDTO();
        companyDTO.setName("roro幼儿园");
        companyDTO.setUscc("123456");
        companyDTO.setLegalPerson("张张张");
        companyDTO.setLegalId("445281199711271015");
        companyDTO.setContactInfo("中国上海市长宁区，张先生，15521106350");
        companyDTO.setBusinessLicense("QmVDpawRRb97Emqsx9eiPapXGsV8HixoT6rwVdroH5UGqr");

        // 用户
        UserAddDTO userAddDTO = new UserAddDTO();
        userAddDTO.setUsername("admin");
        userAddDTO.setPassword("admin");
        userAddDTO.setName("张张张");
        userAddDTO.setPhone("15521106350");
        userAddDTO.setEmail("1656704949@qq.com");

        // 注册
        RegisterDTO registerDTO = new RegisterDTO();
        registerDTO.setCompany(companyDTO);
        registerDTO.setUser(userAddDTO);
        registerFacade.register(registerDTO);
    }
}
