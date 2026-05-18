package cn.edu.video.controller.admin;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.evidence.api.EvidenceClient;
import cn.edu.video.entity.Video;
import cn.edu.video.entity.VideoPhase;
import cn.edu.video.entity.VideoProp;
import cn.edu.video.pojo.dto.OnlyFirstDTO;
import cn.edu.video.pojo.dto.StatusDTO;
import cn.edu.video.pojo.dto.VideoSaveDTO;
import cn.edu.video.pojo.dto.VideoUpdateDTO;
import cn.edu.video.pojo.dto.page.VideoPageQuery;
import cn.edu.video.service.VideoPhaseService;
import cn.edu.video.service.VideoPropService;
import cn.edu.video.service.VideoService;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Api(tags = "视频管理")
@RestController
@RequestMapping(Constants.API + "/video")
@AllArgsConstructor
@Transactional
public class VideoController {

    private final EvidenceClient evidenceClient;
    private final VideoPhaseService videoPhaseService;
    private final VideoPropService videoPropService;
    private final VideoService videoService;

    @ApiOperation("根据ID获取视频")
    @GetMapping("/{id}")
    public Result<Video> getById(@PathVariable("id") Long id) {
        return Result.success(videoService.getById(id));
    }

    @SuppressWarnings("unchecked")
    @ApiOperation("获取视频列表")
    @GetMapping("/list")
    public Result<List<Video>> list(@Valid VideoPageQuery query) {
        Page<Video> page = new Page<>(query.getPage(), query.getLimit());
        LambdaQueryWrapper<Video> wrapper = new LambdaQueryWrapper<Video>()
                .eq(Video::getCompanyId, JwtUtils.getCompanyId()) // 限制企业
                .eq(query.getVideoId() != null, Video::getId, query.getVideoId())
                .and(StringUtils.isNotEmpty(query.getKeyword()), wr -> wr
                        .like(Video::getName, query.getKeyword())
                        .or().like(Video::getDescription, query.getKeyword()))
                .ge(query.getStart()!=null, Video::getCreateTime, query.getStart())
                .le(query.getEnd()!=null, Video::getCreateTime, query.getEnd())
                .orderByDesc(query.isSort(), Video::getId);
        videoService.page(page, wrapper);
        return Result.success(page.getRecords(), page.getTotal());
    }

    @ApiOperation("创建视频")
    @PostMapping("")
    public Result<String> save(@RequestBody @Valid VideoSaveDTO DTO) {
        // 添加视频
        Video video = new Video();
        video.setCompanyId(JwtUtils.getCompanyId());
        video.setCid(DTO.getCid());
        video.setName(DTO.getName());
        video.setDescription(DTO.getDescription());
        video.setOnlyFirst(false);
        video.setStatus(true);
        videoService.save(video);
        // 可信上链
        String txId = evidenceClient.createVideo(video.getId(), video.getCid()).getData();
        return Result.success(txId);
    }

    @ApiOperation("修改视频")
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable("id") Long id, @RequestBody @Valid VideoUpdateDTO DTO) {
        // 转换类型
        Video video = Convert.convert(Video.class, DTO);
        video.setId(id);
        return Result.judge(videoService.updateById(video));
    }

    @ApiOperation("修改视频Only First")
    @PostMapping("/onlyFirst")
    public Result<String> onlyFirst(@RequestBody @Valid OnlyFirstDTO DTO) {
        List<Video> videoList = new ArrayList<>();
        Boolean onlyFirst = DTO.getOnlyFirst();
        for (Long id : DTO.getIds()) {
            Video video = new Video().setId(id).setOnlyFirst(onlyFirst);
            videoList.add(video);
        }
        return Result.judge(videoService.updateBatchById(videoList, Constants.BATCH_SIZE));
    }

    @ApiOperation("修改视频Status")
    @PostMapping("/status")
    public Result<String> status(@RequestBody @Valid StatusDTO DTO) {
        List<Video> videoList = new ArrayList<>();
        Boolean status = DTO.getStatus();
        for (Long id : DTO.getIds()) {
            Video video = new Video().setId(id).setStatus(status);
            videoList.add(video);
        }
        return Result.judge(videoService.updateBatchById(videoList, Constants.BATCH_SIZE));
    }

    @ApiOperation("删除视频")
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable("id") Long id) {
        // 前提：属性、环节还没上链
        valid(id);
        videoPropService.remove(Wrappers.<VideoProp>lambdaQuery().eq(VideoProp::getVideoId, id));
        videoPhaseService.remove(Wrappers.<VideoPhase>lambdaQuery().eq(VideoPhase::getVideoId, id));
        return Result.judge(videoService.removeById(id));
    }

    // 验证视频
    private void valid(Long id) {
        // 属性已经上链
        int dataCount = videoPropService.count(Wrappers.<VideoProp>lambdaQuery()
                .eq(VideoProp::getVideoId, id)
                .isNotNull(VideoProp::getTxId));
        if (dataCount != 0) {
            throw new GlobalException(Status.TRACE_PROP_ON_CHAIN);
        }
        // 环节已经上链
        int phaseCount = videoPhaseService.count(Wrappers.<VideoPhase>lambdaQuery()
                .eq(VideoPhase::getVideoId, id)
                .isNotNull(VideoPhase::getTxId));
        if (phaseCount != 0) {
            throw new GlobalException(Status.TRACE_PHASE_ON_CHAIN);
        }
    }
}
