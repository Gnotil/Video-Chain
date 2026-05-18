package cn.edu.admin.controller;

import cn.edu.admin.entity.SysCompany;
import cn.edu.admin.facade.CompanyFacade;
import cn.edu.admin.pojo.dto.CompanyDTO;
import cn.edu.admin.pojo.vo.CompanyVO;
import cn.edu.core.base.Result;
import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "管理：企业")
@RestController
@RequestMapping(Constants.API + "/company")
@AllArgsConstructor
public class CompanyController {

    private final CompanyFacade companyFacade;

    @ApiOperation("根据ID获取企业")
    @GetMapping("/{id}")
    public Result<CompanyVO> getById(@PathVariable("id") Long id) {
        CompanyVO item = Convert.convert(CompanyVO.class, companyFacade.getById(id));
        return Result.success(item);
    }

    @ApiOperation("获取企业列表")
    @GetMapping("/list")
    public Result<List<CompanyVO>> list(@Valid PageQuery query) {
        Page<SysCompany> page = companyFacade.list(query);
        List<CompanyVO> list = Convert.convert(new TypeReference<List<CompanyVO>>() {
        }, page.getRecords());
        return Result.success(list, page.getTotal());
    }

    @ApiOperation("修改企业")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id,
                                 @RequestBody @Valid CompanyDTO DTO) {
        companyFacade.update(id, DTO);
        return Result.success();
    }

    @ApiOperation("删除企业")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        companyFacade.delete(id);
        return Result.success();
    }
}
