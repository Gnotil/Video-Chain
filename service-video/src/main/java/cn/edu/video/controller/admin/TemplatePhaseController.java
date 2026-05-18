package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.TemplatePhase;
import cn.edu.video.facade.TemplatePhaseFacade;
import cn.edu.video.pojo.dto.PhaseDTO;
import cn.edu.video.pojo.vo.PhaseVO;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "模板管理：环节")
@RestController
@RequestMapping(Constants.API + "/template/phase")
@AllArgsConstructor
public class TemplatePhaseController {

    private final TemplatePhaseFacade facade;

    @ApiOperation("获取所有")
    @GetMapping("/all")
    public Result<List<PhaseVO>> all() {
        List<PhaseVO> list = Convert.convert(new TypeReference<List<PhaseVO>>() {
        }, facade.all(JwtUtils.getCompanyId()));
        return Result.success(list);
    }

    @ApiOperation("获取列表")
    @GetMapping("/list")
    public Result<List<PhaseVO>> list(@Valid PageQuery query) {
        Page<TemplatePhase> page = facade.list(JwtUtils.getCompanyId(), query);
        List<PhaseVO> list = Convert.convert(new TypeReference<List<PhaseVO>>() {
        }, page.getRecords());
        return Result.success(list, page.getTotal());
    }

    @ApiOperation("添加")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid PhaseDTO DTO) {
        return Result.judge(facade.save(DTO));
    }

    @ApiOperation("修改")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id, @RequestBody @Valid PhaseDTO DTO) {
        return Result.judge(facade.update(id, DTO));
    }

    @ApiOperation("删除")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        return Result.judge(facade.delete(id));
    }
}
