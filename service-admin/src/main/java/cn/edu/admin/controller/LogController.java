package cn.edu.admin.controller;

import cn.edu.admin.entity.SysLog;
import cn.edu.admin.pojo.dto.page.LogPageQuery;
import cn.edu.admin.pojo.vo.LogVO;
import cn.edu.admin.service.SysLogService;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "管理：日志")
@RestController
@RequestMapping(Constants.API + "/log")
@AllArgsConstructor
public class LogController {

    private final SysLogService logService;

    @SuppressWarnings("unchecked")
    @ApiOperation("获取日志列表")
    @GetMapping("/list")
    public Result<List<LogVO>> list(@Valid LogPageQuery query) {
        Page<SysLog> page = new Page<>(query.getPage(), query.getLimit());
        LambdaQueryWrapper<SysLog> wrapper = new LambdaQueryWrapper<SysLog>()
                .like(StringUtils.isNotEmpty(query.getIp()), SysLog::getIp, query.getIp())
                .like(StringUtils.isNotEmpty(query.getUri()), SysLog::getUri, query.getUri())
                .like(StringUtils.isNotEmpty(query.getMethod()), SysLog::getMethod, query.getMethod())
                .like(StringUtils.isNotEmpty(query.getUsername()), SysLog::getUsername, query.getUsername())
                .and(StringUtils.isNotEmpty(query.getKeyword()), wr -> wr
                        .like(SysLog::getRequestParam, query.getKeyword())
                        .or().like(SysLog::getRequestBody, query.getKeyword())
                        .or().like(SysLog::getResponseData, query.getKeyword()))
                .ge(query.getStart() != null, SysLog::getCreateTime, query.getStart())
                .le(query.getEnd() != null, SysLog::getCreateTime, query.getEnd())
                .orderByDesc(query.isSort(), SysLog::getId);
        page = logService.page(page, wrapper);
        List<LogVO> list = Convert.convert(new TypeReference<List<LogVO>>() {
        }, page.getRecords());
        return Result.success(list, page.getTotal());
    }
}
