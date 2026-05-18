package cn.edu.admin.controller;

import cn.edu.admin.entity.SysUser;
import cn.edu.admin.facade.CompanyFacade;
import cn.edu.admin.facade.UserFacade;
import cn.edu.admin.mapper.PermMapper;
import cn.edu.admin.pojo.dto.CompanyDTO;
import cn.edu.admin.pojo.dto.user.UpdatePwdDTO;
import cn.edu.admin.pojo.dto.user.UserInfoDTO;
import cn.edu.admin.pojo.vo.CompanyVO;
import cn.edu.admin.pojo.vo.RoleVO;
import cn.edu.admin.pojo.vo.UserInfoVO;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "个人：用户")
@RestController
@RequestMapping(Constants.API + "/me")
@AllArgsConstructor
public class MeController {

    private final CompanyFacade companyFacade;
    private final PasswordEncoder passwordEncoder;
    private final PermMapper permMapper;
    private final UserFacade userFacade;

    @ApiOperation("获取我的信息")
    @GetMapping("/info")
    public Result<UserInfoVO> getInfo() {
        // 当前登录角色基本信息
        Long userId = JwtUtils.getUserId();
        UserInfoVO userInfoVo = Convert.convert(UserInfoVO.class, userFacade.getById(userId));

        // 当前登录角色拥有的角色
        List<String> roles = JwtUtils.getRoles();
        userInfoVo.setRoles(roles);

        // 当前登录角色拥有的按钮权限（接口权限不对外提供）
        List<String> perms = permMapper.listBtnPerms(JwtUtils.getRoles());
        userInfoVo.setPerms(perms);
        return Result.success(userInfoVo);
    }

    @ApiOperation("获取我的角色列表")
    @GetMapping("/roles")
    public Result<List<RoleVO>> getRoles() {
        Long userId = JwtUtils.getUserId();
        List<RoleVO> roles = Convert.convert(new TypeReference<List<RoleVO>>() {
        }, userFacade.getUserRole(userId));
        return Result.success(roles);
    }

    @ApiOperation("修改信息")
    @PutMapping("/info")
    public Result<String> updateInfo(@RequestBody @Valid UserInfoDTO DTO) {
        Long userId = JwtUtils.getUserId();
        userFacade.updateInfo(userId, DTO);
        return Result.success();
    }

    @ApiOperation("修改密码")
    @PutMapping("/password")
    public Result<String> updatePassword(@RequestBody @Valid UpdatePwdDTO DTO) {
        Long userId = JwtUtils.getUserId();
        SysUser user = userFacade.getById(userId);
        if (!passwordEncoder.matches(DTO.getOldPwd(), user.getPassword())) {
            throw new GlobalException(Status.INVALID_GRANT);
        }
        userFacade.updatePassword(userId, DTO.getNewPwd());
        return Result.success();
    }

    @ApiOperation("获取我的企业信息")
    @GetMapping("/info/company")
    public Result<CompanyVO> getCompanyInfo() {
        Long companyId = JwtUtils.getCompanyId();
        CompanyVO company = Convert.convert(CompanyVO.class, companyFacade.getById(companyId));
        return Result.success(company);
    }

    @ApiOperation("修改我的企业信息")
    @PutMapping("/info/company")
    public Result<String> updateCompanyInfo(@RequestBody @Valid CompanyDTO DTO) {
        Long companyId = JwtUtils.getCompanyId();
        companyFacade.update(companyId, DTO);
        return Result.success();
    }
}
