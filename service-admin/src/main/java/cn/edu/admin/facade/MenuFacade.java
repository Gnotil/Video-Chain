package cn.edu.admin.facade;

import cn.edu.admin.entity.SysMenu;
import cn.edu.admin.entity.SysRoleMenu;
import cn.edu.admin.pojo.dto.MenuDTO;
import cn.edu.admin.service.SysMenuService;
import cn.edu.admin.service.SysRoleMenuService;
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
public class MenuFacade {

    private final RedisService redisService;
    private final SysMenuService sysMenuService;
    private final SysRoleMenuService sysRoleMenuService;

    public List<SysMenu> list() {
        return sysMenuService.list();
    }

    public void save(MenuDTO DTO) {
        SysMenu menu = Convert.convert(SysMenu.class, DTO);
        sysMenuService.save(menu);
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }

    public void update(Long id, MenuDTO DTO) {
        SysMenu menu = Convert.convert(SysMenu.class, DTO).setId(id);
        sysMenuService.updateById(menu);
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }

    public void delete(Long id) {
        // 判断是否存在Menu子节点
        if (sysMenuService.count(Wrappers.<SysMenu>lambdaQuery().eq(SysMenu::getPid, id)) != 0) {
            throw new GlobalException(Status.MENU_USE_EXCEPTION);
        }
        sysMenuService.removeById(id);
        sysRoleMenuService.remove(Wrappers.<SysRoleMenu>lambdaQuery().eq(SysRoleMenu::getMenuId, id));
        redisService.delete(Constants.RBAC_ROUTE); // 删除缓存
    }
}
