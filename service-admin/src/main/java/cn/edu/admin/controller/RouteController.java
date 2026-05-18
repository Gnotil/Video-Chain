package cn.edu.admin.controller;

import cn.edu.admin.facade.RouteFacade;
import cn.edu.admin.pojo.vo.RouteVO;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "管理：路由")
@RestController
@RequestMapping(Constants.API + "/route")
@AllArgsConstructor
public class RouteController {

    private final RouteFacade routeFacade;

    @ApiOperation("获取路由")
    @GetMapping("")
    public Result<List<RouteVO>> route() {
        List<RouteVO> routeList = routeFacade.listRoute();
        return Result.success(routeList);
    }
}
