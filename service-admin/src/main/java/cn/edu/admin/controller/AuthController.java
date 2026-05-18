package cn.edu.admin.controller;

import cn.edu.admin.entity.*;
import cn.edu.admin.facade.CompanyFacade;
import cn.edu.admin.facade.UserFacade;
import cn.edu.admin.pojo.model.AuthClient;
import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.admin.service.OauthClientDetailsService;
import cn.edu.admin.service.SysUserKeyService;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@Api(tags = "【OAuth认证（远程调用）】")
@RestController
@RequestMapping(Constants.API + "/auth")
@AllArgsConstructor
public class AuthController {

    private final OauthClientDetailsService clientService;
    private final CompanyFacade companyFacade;
    private final SysUserKeyService sysUserKeyService;
    private final UserFacade userFacade;

    @ApiOperation("获取用户信息")
    @GetMapping("/user/{username}")
    public Result<AuthUser> getUserByUsername(@PathVariable("username") String username) {
        SysUser user = userFacade.getByUsername(username);
        if (user == null) {
            return Result.success(null);
        }
        List<String> roles = userFacade.getUserRole(user.getId()).stream().map(SysRole::getValue).collect(Collectors.toList());
        AuthUser authUser = Convert.convert(AuthUser.class, user);
        authUser.setRoles(roles);
        return Result.success(authUser);
    }

    @ApiOperation("获取客户端信息")
    @GetMapping("/client/{clientId}")
    public Result<AuthClient> getClientById(@PathVariable("clientId") String clientId) {
        OauthClientDetails clientDetails = clientService.getOne(Wrappers.<OauthClientDetails>lambdaQuery().eq(OauthClientDetails::getClientId, clientId));
        AuthClient authClient = Convert.convert(AuthClient.class, clientDetails);
        return Result.success(authClient);
    }

    @ApiOperation("获取企业管理员")
    @GetMapping("/companyAdmin/{companyId}")
    public Result<AuthUser> getCompanyAdmin(@PathVariable("companyId") Long companyId) {
        SysCompany company = companyFacade.getById(companyId);
        SysUser user = userFacade.getById(company.getAdminId());
        AuthUser authUser = Convert.convert(AuthUser.class, user);
        return Result.success(authUser);
    }

    @ApiOperation("获取用户密钥")
    @GetMapping("/secret/{userId}")
    public Result<String> getSecretById(@PathVariable("userId") Long userId) {
        SysUserKey key = sysUserKeyService.getOne(Wrappers.<SysUserKey>lambdaQuery().eq(SysUserKey::getUserId, userId));
        return Result.success(key.getPrivateKey());
    }
}
