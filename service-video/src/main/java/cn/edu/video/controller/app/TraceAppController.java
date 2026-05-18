package cn.edu.video.controller.app;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.video.facade.TraceFacade;
import cn.edu.video.pojo.vo.ScanVO;
import cn.edu.video.pojo.vo.VideoDetailVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@Api(tags = "【APP】溯源")
@RestController
@RequestMapping(Constants.APP_API + "/trace")
@AllArgsConstructor
public class TraceAppController {

    private final TraceFacade traceFacade;

    @ApiOperation("查询溯源信息")
    @GetMapping("")
    public Result<VideoDetailVO> trace(HttpServletRequest request,
                                       @RequestParam("code") String code) {
        return Result.success(traceFacade.trace(request, code));
    }

    @ApiOperation("获取扫码记录")
    @GetMapping("/scan")
    public Result<List<ScanVO>> getScanList(@RequestParam("code") String code) {
        List<ScanVO> result = traceFacade.getScanList(code);
        return Result.success(result);
    }
}
