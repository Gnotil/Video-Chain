package cn.edu.video.controller.admin;

import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import cn.edu.video.config.QrcodeConfig;
import cn.edu.video.entity.TagRecord;
import cn.edu.video.mapper.TagMapper;
import cn.edu.video.pojo.dto.OnlyFirstDTO;
import cn.edu.video.pojo.dto.StatusDTO;
import cn.edu.video.pojo.dto.page.TagRecordPageQuery;
import cn.edu.video.pojo.vo.TagRecordVO;
import cn.edu.video.service.TagRecordService;
import cn.edu.video.utils.UriUtils;
import cn.edu.web.util.JwtUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Api(tags = "标签管理：记录")
@RestController
@RequestMapping(Constants.API + "/tag/record")
@AllArgsConstructor
public class TagRecordController {

    private final QrcodeConfig qrcodeConfig;
    private final TagMapper tagMapper;
    private final TagRecordService tagRecordService;

    @ApiOperation("获取记录列表")
    @GetMapping("/list")
    public Result<List<TagRecordVO>> list(@Valid TagRecordPageQuery query) {
        Page<TagRecordVO> page = new Page<>(query.getPage(), query.getLimit());
        tagMapper.pageRecord(page, JwtUtils.getCompanyId(), query);
        List<TagRecordVO> recordList = page.getRecords();
        recordList.forEach(item -> {
            String qrcode = UriUtils.getQrcode(qrcodeConfig.getHost(), item.getCode());
            item.setQrcode(qrcode);
        });
        return Result.success(recordList, page.getTotal());
    }

    @ApiOperation("修改记录Only First")
    @PostMapping("/onlyFirst")
    public Result<String> onlyFirst(@RequestBody @Valid OnlyFirstDTO DTO) {
        List<TagRecord> recordList = new ArrayList<>();
        Boolean onlyFirst = DTO.getOnlyFirst();
        for (Long id : DTO.getIds()) {
            TagRecord record = new TagRecord().setId(id).setOnlyFirst(onlyFirst);
            recordList.add(record);
        }
        return Result.judge(tagRecordService.updateBatchById(recordList, Constants.BATCH_SIZE));
    }

    @ApiOperation("修改记录Status")
    @PostMapping("/status")
    public Result<String> status(@RequestBody @Valid StatusDTO DTO) {
        List<TagRecord> recordList = new ArrayList<>();
        Boolean status = DTO.getStatus();
        for (Long id : DTO.getIds()) {
            TagRecord record = new TagRecord().setId(id).setStatus(status);
            recordList.add(record);
        }
        return Result.judge(tagRecordService.updateBatchById(recordList, Constants.BATCH_SIZE));
    }
}
