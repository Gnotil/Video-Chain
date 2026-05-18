package cn.edu.video.facade;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.evidence.api.EvidenceClient;
import cn.edu.evidence.pojo.VideoEvidence;
import cn.edu.video.components.MapService;
import cn.edu.video.components.model.Location;
import cn.edu.video.entity.*;
import cn.edu.video.mapper.TraceMapper;
import cn.edu.video.pojo.vo.*;
import cn.edu.video.service.*;
import cn.edu.video.utils.GMUtils;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.lang.TypeReference;
import cn.hutool.extra.servlet.ServletUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@AllArgsConstructor
public class TraceFacade {

    private final EvidenceClient evidenceClient;
    private final MapService mapService;
    private final TagScanService tagScanService;
    private final TraceMapper traceMapper;
    private final VideoPhaseService videoPhaseService;
    private final VideoPropService videoPropService;
    private final VideoService videoService;

    public List<ScanVO> getScanList(String code) {
        // 查询历史
        TraceMapper.RV rv = traceMapper.find(code);
        log.info("RV: {}", JSON.toJSONString(rv));
        if (rv == null) {
            throw new GlobalException(Status.TRACE_NOT_FOUND);
        }
        List<TagScan> scanList = tagScanService.list(Wrappers.<TagScan>lambdaQuery().eq(TagScan::getRecordId, rv.getRecordId()));
        return Convert.convert(new TypeReference<List<ScanVO>>() {
        }, scanList);
    }

    public VideoDetailVO trace(HttpServletRequest request, String code) {
        // 溯源是否存在
        TraceMapper.RV rv = traceMapper.find(code);
        log.info("RV: {}", JSON.toJSONString(rv));
        if (rv == null) {
            throw new GlobalException(Status.TRACE_NOT_FOUND);
        }

        // 如果溯源码不存在，抛出异常
        boolean isEnabled = traceMapper.isEnabled(code);
        log.info("isEnabled: {}", isEnabled);
        if (!isEnabled) {
            throw new GlobalException(Status.TRACE_NOT_OPEN);
        }

        Long recordId = rv.getRecordId();
        Long videoId = rv.getVideoId();

        // 仅首次扫码可见
        boolean isOnlyFirst = traceMapper.isOnlyFirst(code);
        log.info("isOnlyFirst: {}", isOnlyFirst);
        if (isOnlyFirst) {
            int scanCount = tagScanService.count(Wrappers.<TagScan>lambdaQuery().eq(TagScan::getRecordId, recordId));
            if(scanCount!=0) {
                // 如果非首次扫码，抛出异常
                throw new GlobalException(Status.TRACE_NOT_FIRST);
            }
        }

        // 添加历史
        String ip = ServletUtil.getClientIP(request);
        Location location = mapService.getLocationByIp(ip);
        TagScan item = new TagScan();
        item.setRecordId(recordId);
        item.setIp(ip);
        item.setLocation(location.getContent().getAddress());
        item.setLongitude(location.getContent().getPoint().getX());
        item.setLatitude(location.getContent().getPoint().getY());
        tagScanService.save(item);
        return detail(videoId, true);
    }

    public VideoDetailVO detail(Long videoId, boolean isCheck) {
        // 获取视频属性和环节
        Video video = videoService.getById(videoId);
        VideoProp videoProp = videoPropService.getOne(Wrappers.<VideoProp>lambdaQuery()
                .eq(VideoProp::getVideoId, videoId)
                .isNotNull(VideoProp::getTxId));
        List<VideoPhase> videoPhaseList = videoPhaseService.list(Wrappers.<VideoPhase>lambdaQuery()
                .eq(VideoPhase::getVideoId, videoId)
                .isNotNull(VideoPhase::getTxId));
        // 验证信息
        if (isCheck) {
            // 可信查询
            VideoEvidence ve = evidenceClient.getVideo(videoId).getData();
            validCid(video.getCid(), ve.getCid());
            validProp(videoProp, ve.getData());
            validPhase(videoPhaseList, ve.getSubDataList());
        }
        // 解析信息
        VideoVO videoVO = Convert.convert(VideoVO.class, video);
        PropVO propVO = Convert.convert(PropVO.class, videoProp);
        List<PhaseVO> phaseVOList = new ArrayList<>(Convert.convert(new TypeReference<List<PhaseVO>>() {
        }, videoPhaseList));
        // 拼接结果
        VideoDetailVO result = new VideoDetailVO();
        result.setVideo(videoVO);
        result.setProp(propVO);
        result.setPhases(phaseVOList);
        return result;
    }

    public void validCid(String cid, String cid2) {
        if (!cid.equals(cid2)) {
            throw new GlobalException(Status.TRACE_IS_ERROR);
        }
    }

    public void validProp(VideoProp prop, VideoEvidence.VideoData videoData) {
        if (prop == null || videoData == null) {
            throw new GlobalException(Status.TRACE_IS_ERROR);
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("content", prop.getContent());
        String jsonStr = jsonObject.toJSONString();
        String hash = GMUtils.calcHash(jsonStr);
        if (!videoData.getHash().equals(hash)) {
            log.info(JSON.toJSONString(prop));
            throw new GlobalException(Status.TRACE_IS_ERROR);
            // IPFS找回信息，暂未实现 TODO
        }
    }

    public void validPhase(List<VideoPhase> phases, List<VideoEvidence.VideoData> videoDataList) {
        if (phases.size() != videoDataList.size()) {
            throw new GlobalException(Status.TRACE_IS_ERROR);
        }
        Set<String> set = videoDataList.stream().map(VideoEvidence.VideoData::getHash).collect(Collectors.toSet());
        phases.forEach(item -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", item.getName());
            jsonObject.put("content", item.getContent());
            String jsonStr = jsonObject.toJSONString();
            String hash = GMUtils.calcHash(jsonStr);
            if (!set.contains(hash)) {
                log.info(JSON.toJSONString(item));
                throw new GlobalException(Status.TRACE_IS_ERROR);
                // IPFS找回信息，暂未实现 TODO
            }
        });
    }
}
