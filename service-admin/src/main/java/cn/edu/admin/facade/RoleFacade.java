package cn.edu.admin.facade;

import cn.edu.admin.entity.SysRole;
import cn.edu.admin.entity.SysRoleMenu;
import cn.edu.admin.entity.SysRolePermission;
import cn.edu.admin.entity.SysUserRole;
import cn.edu.admin.pojo.dto.RoleDTO;
import cn.edu.admin.service.SysRoleMenuService;
import cn.edu.admin.service.SysRolePermissionService;
import cn.edu.admin.service.SysRoleService;
import cn.edu.admin.service.SysUserRoleService;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class RoleFacade {

    private final RedisService redisService;
    private final SysRoleMenuService sysRoleMenuService;
    private final SysRolePermissionService sysRolePermissionService;
    private final SysRoleService sysRoleService;
    private final SysUserRoleService sysUserRoleService;

    public List<SysRole> list() {
        return sysRoleService.list();
    }

    public void save(RoleDTO DTO) {
        SysRole role = Convert.convert(SysRole.class, DTO);
        sysRoleService.save(role);
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }

    public void update(Long id, RoleDTO DTO) {
        SysRole role = Convert.convert(SysRole.class, DTO).setId(id);
        sysRoleService.updateById(role);
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }

    public void delete(Long id) {
        // 不允许删除特殊角色
        if (UserRoleEnum.SUPER_ADMIN.getCode().equals(id)
                || UserRoleEnum.COMPANY_ADMIN.getCode().equals(id)
                || UserRoleEnum.COMPANY_MEMBER.getCode().equals(id)) {
            throw new GlobalException(Status.ROLE_NOT_DELETE);
        }
        if (sysUserRoleService.count(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getRoleId, id)) != 0) {
            throw new GlobalException(Status.ROLE_USE_EXCEPTION);
        }
        sysRoleService.removeById(id);
        sysRoleMenuService.remove(Wrappers.<SysRoleMenu>lambdaQuery().eq(SysRoleMenu::getRoleId, id));
        sysRolePermissionService.remove(Wrappers.<SysRolePermission>lambdaQuery().eq(SysRolePermission::getRoleId, id));
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }

    // 角色-菜单
    public List<Long> getRoleMenuId(Long roleId) {
        return sysRoleMenuService
                .list(Wrappers.<SysRoleMenu>lambdaQuery().eq(SysRoleMenu::getRoleId, roleId))
                .stream()
                .map(SysRoleMenu::getMenuId)
                .collect(Collectors.toList());
    }

    @CacheEvict(value = Constants.RBAC_ROUTE, allEntries = true)
    public void setRoleMenu(Long roleId, List<Long> menuIds) {
        List<Long> dbMenuIds = getRoleMenuId(roleId);
        // 先删除
        if (CollectionUtil.isNotEmpty(dbMenuIds)) {
            List<Long> removeMenuIds = dbMenuIds.stream().filter(item -> !menuIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(removeMenuIds)) {
                sysRoleMenuService.remove(Wrappers.<SysRoleMenu>lambdaQuery()
                        .eq(SysRoleMenu::getRoleId, roleId)
                        .in(SysRoleMenu::getMenuId, removeMenuIds));
            }
        }
        // 再添加
        if (CollectionUtil.isNotEmpty(menuIds)) {
            List<Long> saveMenuIds = menuIds.stream().filter(item -> !dbMenuIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(saveMenuIds)) {
                List<SysRoleMenu> list = saveMenuIds.stream()
                        .map(menuId -> new SysRoleMenu().setRoleId(roleId).setMenuId(menuId))
                        .collect(Collectors.toList());
                sysRoleMenuService.saveBatch(list);
            }
        }
    }

    // 角色-权限
    public List<Long> getRolePermission(Long roleId) {
        return sysRolePermissionService
                .list(Wrappers.<SysRolePermission>lambdaQuery().eq(SysRolePermission::getRoleId, roleId))
                .stream()
                .map(SysRolePermission::getPermissionId)
                .collect(Collectors.toList());
    }

    public void setRolePermission(Long roleId, List<Long> permissionIds) {
        List<Long> dbPermissionIds = getRolePermission(roleId);
        // 先删除
        if (CollectionUtil.isNotEmpty(dbPermissionIds)) {
            List<Long> removePermissionIds = dbPermissionIds.stream().filter(item -> !permissionIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(removePermissionIds)) {
                sysRolePermissionService.remove(Wrappers.<SysRolePermission>lambdaQuery()
                        .eq(SysRolePermission::getRoleId, roleId)
                        .in(SysRolePermission::getPermissionId, removePermissionIds));
            }
        }
        // 再添加
        if (CollectionUtil.isNotEmpty(permissionIds)) {
            List<Long> savePermissionIds = permissionIds.stream().filter(item -> !dbPermissionIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(savePermissionIds)) {
                List<SysRolePermission> list = savePermissionIds.stream()
                        .map(permissionId -> new SysRolePermission().setRoleId(roleId).setPermissionId(permissionId))
                        .collect(Collectors.toList());
                sysRolePermissionService.saveBatch(list);
            }
        }
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
    }
}
