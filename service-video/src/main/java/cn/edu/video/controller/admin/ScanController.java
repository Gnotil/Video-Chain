package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.video.mapper.ScanMapper;
import cn.edu.video.pojo.dto.page.ScanPageQuery;
import cn.edu.video.pojo.dto.page.StatPageQuery;
import cn.edu.video.pojo.vo.ScanVO;
import cn.edu.video.pojo.vo.StatVO;
import cn.edu.web.util.JwtUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "扫码管理")
@RestController
@RequestMapping(Constants.API + "/scan")
@AllArgsConstructor
public class ScanController {

    private final ScanMapper scanMapper;

    @ApiOperation("扫码记录")
    @GetMapping("/list")
    public Result<List<ScanVO>> list(@Valid ScanPageQuery query) {
        Page<ScanVO> page = new Page<>(query.getPage(), query.getLimit());
        scanMapper.pageScan(page, JwtUtils.getCompanyId(), query); // 联表查询
        return Result.success(page.getRecords(), page.getTotal());
    }

    @ApiOperation("扫码统计")
    @GetMapping("/stat")
    public Result<List<StatVO>> stat(@Valid StatPageQuery query) {
        return Result.success(scanMapper.listStat(JwtUtils.getCompanyId(), query));
    }
}
