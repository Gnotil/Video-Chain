package cn.edu.admin.utils;

import cn.edu.admin.entity.SysMenu;
import cn.edu.admin.entity.SysPermission;
import cn.edu.admin.pojo.vo.MenuTreeVO;
import cn.edu.admin.pojo.vo.PermissionTreeVO;
import cn.hutool.core.convert.Convert;

import java.util.ArrayList;
import java.util.List;

public class TreeUtils {

    public static List<MenuTreeVO> getMenuTreeByPid(List<SysMenu> list, Long id) {
        List<MenuTreeVO> tree = new ArrayList<>();
        for (SysMenu item : list) {
            if (item.getPid().equals(id)) {
                MenuTreeVO vo = Convert.convert(MenuTreeVO.class, item);
                List<MenuTreeVO> children = getMenuTreeByPid(list, item.getId());
                vo.setChildren(children);
                tree.add(vo);
            }
        }
        return tree.isEmpty() ? null : tree;
    }

    public static List<PermissionTreeVO> getPermissionTreeByPid(List<SysPermission> list, Long id) {
        List<PermissionTreeVO> tree = new ArrayList<>();
        for (SysPermission item : list) {
            if (item.getPid().equals(id)) {
                PermissionTreeVO vo = Convert.convert(PermissionTreeVO.class, item);
                List<PermissionTreeVO> children = getPermissionTreeByPid(list, item.getId());
                vo.setChildren(children);
                tree.add(vo);
            }
        }
        return tree.isEmpty() ? null : tree;
    }
}
