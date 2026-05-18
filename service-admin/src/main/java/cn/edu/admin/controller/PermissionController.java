package cn.edu.admin.controller;

import cn.edu.admin.entity.SysPermission;
import cn.edu.admin.facade.PermissionFacade;
import cn.edu.admin.pojo.dto.PermissionDTO;
import cn.edu.admin.pojo.vo.PermissionTreeVO;
import cn.edu.admin.pojo.vo.PermissionVO;
import cn.edu.admin.utils.TreeUtils;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Comparator;
import java.util.List;

@Api(tags = "管理：权限")
@RestController
@RequestMapping(Constants.API + "/permission")
@AllArgsConstructor
public class PermissionController {

    private final PermissionFacade permissionFacade;

    @ApiOperation("获取权限列表")
    @GetMapping("/list")
    public Result<List<PermissionVO>> list() {
        List<PermissionVO> voList = Convert.convert(new TypeReference<List<PermissionVO>>() {
        }, permissionFacade.list());
        return Result.success(voList);
    }

    @ApiOperation("获取权限列表（树型）")
    @GetMapping("/tree")
    public Result<List<PermissionTreeVO>> tree() {
        List<SysPermission> list = permissionFacade.list();
        // 根据sort升序
        list.sort(Comparator.comparingInt(SysPermission::getSort));
        // 递归组合
        List<PermissionTreeVO> tree = TreeUtils.getPermissionTreeByPid(list, 0L);
        return Result.success(tree);
    }

    @ApiOperation("添加权限")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid PermissionDTO DTO) {
        permissionFacade.save(DTO);
        return Result.success();
    }

    @ApiOperation("修改权限")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id,
                                 @RequestBody @Valid PermissionDTO DTO) {
        permissionFacade.update(id, DTO);
        return Result.success();
    }

    @ApiOperation("删除权限")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        permissionFacade.delete(id);
        return Result.success();
    }
}
