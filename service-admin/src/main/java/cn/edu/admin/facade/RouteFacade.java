package cn.edu.admin.facade;

import cn.edu.admin.mapper.RouteMapper;
import cn.edu.admin.pojo.model.Route;
import cn.edu.admin.pojo.vo.RouteVO;
import cn.edu.core.utils.Constants;
import cn.edu.redis.component.RedisService;
import cn.hutool.core.collection.CollectionUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class RouteFacade {

    private final RedisService redisService;
    private final RouteMapper routeMapper;

    public List<RouteVO> listRoute() {
        List<RouteVO> routeList = (List<RouteVO>) redisService.get(Constants.RBAC_ROUTE);
        if (routeList == null) {
            List<Route> list = routeMapper.list();
            routeList = recursionRoute(0L, list);
            redisService.set(Constants.RBAC_ROUTE, routeList, Constants.RBAC_EXPIRE);
        }
        return routeList;
    }

    private List<RouteVO> recursionRoute(Long parentId, List<Route> routeList) {
        List<RouteVO> list = new ArrayList<>();
        routeList.stream().filter(menu -> menu.getPid().equals(parentId))
                .forEach(menu -> {
                    RouteVO routeVo = new RouteVO();
                    routeVo.setName(String.valueOf(menu.getId()));
                    routeVo.setPath(menu.getPath());
                    routeVo.setComponent(menu.getComponent());
                    routeVo.setRedirect(menu.getRedirect());
                    routeVo.setHidden(menu.getHidden());
                    RouteVO.Meta meta = new RouteVO.Meta(menu.getName(), menu.getIcon(), menu.getRoles());
                    routeVo.setMeta(meta);
                    List<RouteVO> children = recursionRoute(menu.getId(), routeList);
                    routeVo.setChildren(children);
                    if (CollectionUtil.isNotEmpty(children)) {
                        routeVo.setAlwaysShow(Boolean.TRUE); // 显示子节点
                    }
                    list.add(routeVo);
                });
        return list;
    }
}
