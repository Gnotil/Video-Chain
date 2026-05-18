package cn.edu.video.controller.admin;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.VideoPhase;
import cn.edu.video.facade.EvidenceFacade;
import cn.edu.video.pojo.dto.PhaseDTO;
import cn.edu.video.pojo.vo.PhaseVO;
import cn.edu.video.service.VideoPhaseService;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Date;
import java.util.List;

@Api(tags = "视频管理：环节")
@RestController
@RequestMapping(Constants.API + "/video/phase")
@AllArgsConstructor
public class VideoPhaseController {

    private final EvidenceFacade evidenceFacade;
    private final VideoPhaseService videoPhaseService;

    @ApiOperation("根据视频ID获取环节列表")
    @GetMapping("/{videoId}")
    public Result<List<PhaseVO>> getByVideoId(@PathVariable("videoId") Long videoId) {
        List<VideoPhase> phaseList = videoPhaseService.list(Wrappers.<VideoPhase>lambdaQuery().eq(VideoPhase::getVideoId, videoId));
        List<PhaseVO> phaseVOList = Convert.convert(new TypeReference<List<PhaseVO>>() {
        }, phaseList);
        return Result.success(phaseVOList);
    }

    @ApiOperation("添加")
    @PostMapping("")
    public Result<Long> save(@RequestBody @Valid PhaseDTO DTO) {
        // 转换类型
        VideoPhase phase = Convert.convert(VideoPhase.class, DTO);
        // 添加视频环节信息（一个视频多份环节）
        videoPhaseService.save(phase);
        return Result.success(phase.getId());
    }

    @ApiOperation("修改")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id, @RequestBody @Valid PhaseDTO DTO) {
        // 前提：环节存在
        valid(id);
        // 转换类型
        VideoPhase phase = Convert.convert(VideoPhase.class, DTO);
        phase.setId(id);
        return Result.judge(videoPhaseService.updateById(phase));
    }

    @ApiOperation("删除")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        // 前提：环节存在
        valid(id);
        return Result.judge(videoPhaseService.removeById(id));
    }

    @ApiOperation("上链")
    @PostMapping("/chain/{id}")
    public Result<PhaseVO> chain(@PathVariable("id") Long id) {
        // 前提：环节没有上链
        VideoPhase phaseDB = valid(id);
        // 可信上链
        String txId = evidenceFacade.addVideoSubData(phaseDB.getVideoId(), phaseDB.getName(), phaseDB.getContent());
        // 记录存证ID
        phaseDB.setTxId(txId);
        phaseDB.setUpdateTime(new Date());
        videoPhaseService.updateById(phaseDB);
        return Result.success(Convert.convert(PhaseVO.class, phaseDB));
    }

    // 验证环节
    private VideoPhase valid(Long id) {
        // 环节不存在
        VideoPhase phaseDB = videoPhaseService.getById(id);
        if (phaseDB == null) {
            throw new GlobalException(Status.TRACE_PHASE_NOT_FOUND);
        }
        // 环节已经上链
        if (StringUtils.isNotEmpty(phaseDB.getTxId())) {
            throw new GlobalException(Status.TRACE_PHASE_ON_CHAIN);
        }
        return phaseDB;
    }
}
