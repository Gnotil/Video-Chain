package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.video.facade.TraceFacade;
import cn.edu.video.pojo.vo.VideoDetailVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "溯源管理（预览功能）")
@RestController
@RequestMapping(Constants.API + "/trace")
@AllArgsConstructor
public class TraceController {

    private final TraceFacade traceFacade;

    @ApiOperation("获取溯源信息")
    @GetMapping("/detail")
    public Result<VideoDetailVO> detail(@RequestParam("videoId") Long videoId) {
        return Result.success(traceFacade.detail(videoId, false));
    }
}
