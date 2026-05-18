package cn.edu.video.controller.admin;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.VideoProp;
import cn.edu.video.facade.EvidenceFacade;
import cn.edu.video.pojo.dto.PropDTO;
import cn.edu.video.pojo.vo.PhaseVO;
import cn.edu.video.pojo.vo.PropVO;
import cn.edu.video.service.VideoPropService;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Date;

@Api(tags = "视频管理：属性")
@RestController
@RequestMapping(Constants.API + "/video/prop")
@AllArgsConstructor
public class VideoPropController {

    private final EvidenceFacade evidenceFacade;
    private final VideoPropService videoPropService;

    @ApiOperation("根据视频ID获取属性")
    @GetMapping("/{videoId}")
    public Result<PropVO> getByVideoId(@PathVariable("videoId") Long videoId) {
        VideoProp prop = videoPropService.getOne(Wrappers.<VideoProp>lambdaQuery().eq(VideoProp::getVideoId, videoId));
        PropVO propVO = Convert.convert(PropVO.class, prop);
        return Result.success(propVO);
    }

    @ApiOperation("设置")
    @PostMapping("")
    public Result<Long> set(@RequestBody @Valid PropDTO DTO) {
        // 条件：videoId
        LambdaQueryWrapper<VideoProp> condition = Wrappers.<VideoProp>lambdaQuery()
                .eq(VideoProp::getVideoId, DTO.getVideoId());
        // 属性已经上链，不允许删除
        VideoProp prop = videoPropService.getOne(condition);
        if (prop != null && StringUtils.isNotEmpty(prop.getTxId())) {
            throw new GlobalException(Status.TRACE_PROP_ON_CHAIN);
        }
        // saveOrUpdate 视频属性信息（一个视频一份属性）
        if (prop == null) {
            prop = Convert.convert(VideoProp.class, DTO);
            videoPropService.save(prop);
            return Result.success(prop.getId());
        } else {
            prop.setName(DTO.getName());
            prop.setContent(DTO.getContent());
            videoPropService.updateById(prop);
            return Result.success(prop.getId());
        }
    }

    @ApiOperation("上链")
    @PostMapping("/chain/{id}")
    public Result<PropVO> chain(@PathVariable("id") Long id) {
        // 前提：属性还没上链
        VideoProp propDB = valid(id);
        // 可信上链
        String txId = evidenceFacade.setVideoData(propDB.getVideoId(), propDB.getContent());
        // 记录存证ID
        propDB.setTxId(txId);
        propDB.setUpdateTime(new Date());
        videoPropService.updateById(propDB);
        return Result.success(Convert.convert(PropVO.class, propDB));
    }

    // 验证属性
    private VideoProp valid(Long id) {
        // 属性不存在
        VideoProp propDB = videoPropService.getById(id);
        if (propDB == null) {
            throw new GlobalException(Status.TRACE_PROP_NOT_FOUND);
        }
        // 属性已经上链
        if (StringUtils.isNotEmpty(propDB.getTxId())) {
            throw new GlobalException(Status.TRACE_PROP_ON_CHAIN);
        }
        return propDB;
    }
}
