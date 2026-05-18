package cn.edu.admin.facade;

import cn.edu.admin.entity.SysPermission;
import cn.edu.admin.entity.SysRolePermission;
import cn.edu.admin.pojo.dto.PermissionDTO;
import cn.edu.admin.service.SysPermissionService;
import cn.edu.admin.service.SysRolePermissionService;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class PermissionFacade {

    private final RedisService redisService;
    private final SysPermissionService sysPermissionService;
    private final SysRolePermissionService sysRolePermissionService;

    public List<SysPermission> list() {
        return sysPermissionService.list();
    }

    public void save(PermissionDTO DTO) {
        SysPermission permission = Convert.convert(SysPermission.class, DTO);
        sysPermissionService.save(permission);
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
    }

    public void update(Long id, PermissionDTO DTO) {
        SysPermission permission = Convert.convert(SysPermission.class, DTO).setId(id);
        sysPermissionService.updateById(permission);
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
    }

    public void delete(Long id) {
        // 判断是否存在Permission子节点
        if (sysPermissionService.count(Wrappers.<SysPermission>lambdaQuery().eq(SysPermission::getPid, id)) != 0) {
            throw new GlobalException(Status.PERMISSION_USE_EXCEPTION);
        }
        sysPermissionService.removeById(id);
        sysRolePermissionService.remove(Wrappers.<SysRolePermission>lambdaQuery().eq(SysRolePermission::getPermissionId, id));
        redisService.delete(Constants.RBAC_RULE); // 删除缓存
    }
}
