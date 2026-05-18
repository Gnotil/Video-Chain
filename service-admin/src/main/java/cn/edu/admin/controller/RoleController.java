package cn.edu.admin.controller;

import cn.edu.admin.facade.RoleFacade;
import cn.edu.admin.pojo.dto.RoleDTO;
import cn.edu.admin.pojo.vo.RoleVO;
import cn.edu.core.base.Result;
import cn.edu.core.dto.IdsRequest;
import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.Constants;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "管理：角色")
@RestController
@RequestMapping(Constants.API + "/role")
@AllArgsConstructor
public class RoleController {

    private final RoleFacade roleFacade;

    @ApiOperation("获取角色列表")
    @GetMapping("/list")
    public Result<List<RoleVO>> list() {
        List<RoleVO> voList = Convert.convert(new TypeReference<List<RoleVO>>() {
        }, roleFacade.list());
        // 非超管不允许设置超管角色
        if (JwtUtils.isNotGM()) {
            voList.forEach(item -> {
                if (UserRoleEnum.SUPER_ADMIN.getCode().equals(item.getId())) {
                    item.setDisabled(true);
                }
            });
        }
        return Result.success(voList);
    }

    @ApiOperation("添加角色")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid RoleDTO DTO) {
        roleFacade.save(DTO);
        return Result.success();
    }

    @ApiOperation("修改角色")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id,
                                 @RequestBody @Valid RoleDTO DTO) {
        roleFacade.update(id, DTO);
        return Result.success();
    }

    @ApiOperation("删除角色")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        roleFacade.delete(id);
        return Result.success();
    }

    // 角色-菜单
    @ApiOperation("获取角色对应菜单列表")
    @GetMapping("/menu/{roleId}")
    public Result<List<Long>> getRoleMenu(@PathVariable("roleId") Long roleId) {
        List<Long> list = roleFacade.getRoleMenuId(roleId);
        return Result.success(list);
    }

    @ApiOperation("设置角色对应菜单列表")
    @PostMapping("/menu/{roleId}")
    public Result<String> setRoleMenu(@PathVariable("roleId") Long roleId,
                                      @RequestBody @Valid IdsRequest request) {
        roleFacade.setRoleMenu(roleId, request.getIds());
        return Result.success();
    }

    // 角色-权限
    @ApiOperation("获取角色对应权限列表")
    @GetMapping("/permission/{roleId}")
    public Result<List<Long>> getRolePermission(@PathVariable("roleId") Long roleId) {
        List<Long> list = roleFacade.getRolePermission(roleId);
        return Result.success(list);
    }

    @ApiOperation("设置角色对应权限列表")
    @PostMapping("/permission/{roleId}")
    public Result<String> setRolePermission(@PathVariable("roleId") Long roleId,
                                            @RequestBody @Valid IdsRequest request) {
        roleFacade.setRolePermission(roleId, request.getIds());
        return Result.success();
    }
}
