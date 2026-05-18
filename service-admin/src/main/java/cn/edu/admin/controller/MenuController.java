package cn.edu.admin.controller;

import cn.edu.admin.entity.SysMenu;
import cn.edu.admin.facade.MenuFacade;
import cn.edu.admin.pojo.dto.MenuDTO;
import cn.edu.admin.pojo.vo.MenuTreeVO;
import cn.edu.admin.pojo.vo.MenuVO;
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

@Api(tags = "管理：菜单")
@RestController
@RequestMapping(Constants.API + "/menu")
@AllArgsConstructor
public class MenuController {

    private final MenuFacade menuFacade;

    @ApiOperation("获取菜单列表")
    @GetMapping("/list")
    public Result<List<MenuVO>> list() {
        List<MenuVO> voList = Convert.convert(new TypeReference<List<MenuVO>>() {
        }, menuFacade.list());
        return Result.success(voList);
    }

    @ApiOperation("获取菜单列表（树型）")
    @GetMapping("/tree")
    public Result<List<MenuTreeVO>> tree() {
        List<SysMenu> list = menuFacade.list();
        // 根据sort升序
        list.sort(Comparator.comparingInt(SysMenu::getSort));
        // 递归组合
        List<MenuTreeVO> tree = TreeUtils.getMenuTreeByPid(list, 0L);
        return Result.success(tree);
    }

    @ApiOperation("添加菜单")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid MenuDTO DTO) {
        menuFacade.save(DTO);
        return Result.success();
    }

    @ApiOperation("修改菜单")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id,
                                 @RequestBody @Valid MenuDTO DTO) {
        menuFacade.update(id, DTO);
        return Result.success();
    }

    @ApiOperation("删除菜单")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        menuFacade.delete(id);
        return Result.success();
    }
}
