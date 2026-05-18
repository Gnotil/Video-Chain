package cn.edu.admin.controller;

import cn.edu.admin.facade.UserFacade;
import cn.edu.admin.pojo.dto.page.UserPageQuery;
import cn.edu.admin.pojo.dto.user.UpdatePasswordDTO;
import cn.edu.admin.pojo.dto.user.UserAddDTO;
import cn.edu.admin.pojo.dto.user.UserEnabledDTO;
import cn.edu.admin.pojo.dto.user.UserInfoDTO;
import cn.edu.admin.pojo.vo.UserRecordVO;
import cn.edu.core.base.Result;
import cn.edu.core.dto.IdsRequest;
import cn.edu.core.utils.Constants;
import cn.edu.web.util.JwtUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "管理：用户")
@RestController
@RequestMapping(Constants.API + "/user")
@AllArgsConstructor
public class UserController {

    private final UserFacade userFacade;

    @ApiOperation("获取用户列表")
    @GetMapping("/list")
    public Result<List<UserRecordVO>> list(@Valid UserPageQuery query) {
        Page<UserRecordVO> page = userFacade.list(JwtUtils.getCompanyId(), query);
        return Result.success(page.getRecords(), page.getTotal());
    }

    @ApiOperation("添加用户")
    @PostMapping("")
    public Result<Long> save(@RequestBody @Valid UserAddDTO DTO) {
        DTO.setCompanyId(JwtUtils.getCompanyId());
        Long userId = userFacade.save(DTO);
        return Result.success(userId);
    }

    @ApiOperation("修改用户信息")
    @PutMapping("/info/{id}")
    public Result<String> updateInfo(@PathVariable("id") Long id,
                                     @RequestBody @Valid UserInfoDTO DTO) {
        userFacade.updateInfo(id, DTO);
        return Result.success();
    }

    @ApiOperation("修改用户密码")
    @PutMapping("/password/{id}")
    public Result<String> updatePassword(@PathVariable("id") Long id,
                                         @RequestBody @Valid UpdatePasswordDTO DTO) {
        userFacade.updatePassword(id, DTO.getPassword());
        return Result.success();
    }

    @ApiOperation("修改用户状态")
    @PostMapping("/enabled/{id}")
    public Result<String> updateEnabled(@PathVariable("id") Long id,
                                        @RequestBody @Valid UserEnabledDTO DTO) {
        userFacade.updateEnabled(id, DTO.getEnabled());
        return Result.success();
    }

    @ApiOperation("删除用户")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        userFacade.delete(id);
        return Result.success();
    }

    @ApiOperation("获取用户对应角色列表")
    @GetMapping("/role/{userId}")
    public Result<List<Long>> getUserRole(@PathVariable("userId") Long userId) {
        List<Long> list = userFacade.getUserRoleId(userId);
        return Result.success(list);
    }

    @ApiOperation("设置用户对应角色列表")
    @PostMapping("/role/{userId}")
    public Result<String> setUserRole(@PathVariable("userId") Long userId,
                                      @RequestBody @Valid IdsRequest request) {
        userFacade.setUserRole(userId, request.getIds());
        return Result.success();
    }
}
