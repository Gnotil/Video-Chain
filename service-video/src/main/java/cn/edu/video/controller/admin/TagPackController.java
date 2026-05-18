package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.TagPack;
import cn.edu.video.facade.QrcodeFacade;
import cn.edu.video.mapper.TagMapper;
import cn.edu.video.pojo.dto.OnlyFirstDTO;
import cn.edu.video.pojo.dto.PackDTO;
import cn.edu.video.pojo.dto.StatusDTO;
import cn.edu.video.pojo.dto.page.TagPackPageQuery;
import cn.edu.video.pojo.vo.TagPackVO;
import cn.edu.video.service.TagPackService;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Api(tags = "标签管理：码包")
@RestController
@RequestMapping(Constants.API + "/tag/pack")
@AllArgsConstructor
public class TagPackController {

    private final QrcodeFacade qrcodeFacade;
    private final TagMapper tagMapper;
    private final TagPackService tagPackService;

    @ApiOperation("获取码包列表")
    @GetMapping("/list")
    public Result<List<TagPackVO>> list(@Valid TagPackPageQuery query) {
        Page<TagPackVO> page = new Page<>(query.getPage(), query.getLimit());
        tagMapper.pagePack(page, JwtUtils.getCompanyId(), query);
        return Result.success(page.getRecords(), page.getTotal());
    }

    @ApiOperation("修改码包Only First")
    @PostMapping("/onlyFirst")
    public Result<String> onlyFirst(@RequestBody @Valid OnlyFirstDTO DTO) {
        List<TagPack> packList = new ArrayList<>();
        Boolean onlyFirst = DTO.getOnlyFirst();
        for (Long id : DTO.getIds()) {
            TagPack video = new TagPack().setId(id).setOnlyFirst(onlyFirst);
            packList.add(video);
        }
        return Result.judge(tagPackService.updateBatchById(packList, Constants.BATCH_SIZE));
    }

    @ApiOperation("修改码包Status")
    @PostMapping("/status")
    public Result<String> status(@RequestBody @Valid StatusDTO DTO) {
        List<TagPack> packList = new ArrayList<>();
        Boolean status = DTO.getStatus();
        for (Long id : DTO.getIds()) {
            TagPack pack = new TagPack().setId(id).setStatus(status);
            packList.add(pack);
        }
        return Result.judge(tagPackService.updateBatchById(packList, Constants.BATCH_SIZE));
    }

    @ApiOperation("生成码包")
    @PostMapping("/generate")
    public Result<String> generate(@RequestBody @Valid PackDTO DTO) {
        TagPack pack = Convert.convert(TagPack.class, DTO);
        pack.setCompanyId(JwtUtils.getCompanyId());
        pack.setStatus(true);
        tagPackService.save(pack);
        boolean result = qrcodeFacade.generate(pack.getId(), pack.getCount());
        return Result.judge(result);
    }

    @ApiOperation("下载文字码包")
    @GetMapping("/download/text/{id}")
    public void getPackText(HttpServletResponse response, @PathVariable("id") Long id) throws IOException {
        qrcodeFacade.getPackText(response, id);
    }

    @ApiOperation("下载图片码包")
    @GetMapping("/download/image/{id}")
    public void getPackImage(HttpServletResponse response, @PathVariable("id") Long id) throws IOException {
        qrcodeFacade.getPackImage(response, id);
    }
}
