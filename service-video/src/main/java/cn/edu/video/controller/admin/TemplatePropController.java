package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.TemplateProp;
import cn.edu.video.facade.TemplatePropFacade;
import cn.edu.video.pojo.dto.PropDTO;
import cn.edu.video.pojo.vo.PropVO;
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

@Api(tags = "模板管理：属性")
@RestController
@RequestMapping(Constants.API + "/template/prop")
@AllArgsConstructor
public class TemplatePropController {

    private final TemplatePropFacade facade;

    @ApiOperation("获取所有")
    @GetMapping("/all")
    public Result<List<PropVO>> all() {
        List<PropVO> list = Convert.convert(new TypeReference<List<PropVO>>() {
        }, facade.all(JwtUtils.getCompanyId()));
        return Result.success(list);
    }

    @ApiOperation("获取列表")
    @GetMapping("/list")
    public Result<List<PropVO>> list(@Valid PageQuery query) {
        Page<TemplateProp> page = facade.list(JwtUtils.getCompanyId(), query);
        List<PropVO> list = Convert.convert(new TypeReference<List<PropVO>>() {
        }, page.getRecords());
        return Result.success(list, page.getTotal());
    }

    @ApiOperation("添加")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid PropDTO DTO) {
        return Result.judge(facade.save(DTO));
    }

    @ApiOperation("修改")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id, @RequestBody @Valid PropDTO DTO) {
        return Result.judge(facade.update(id, DTO));
    }

    @ApiOperation("删除")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        return Result.judge(facade.delete(id));
    }
}
