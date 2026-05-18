package cn.edu.video.facade;

import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.TemplatePhase;
import cn.edu.video.pojo.dto.PhaseDTO;
import cn.edu.video.service.TemplatePhaseService;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class TemplatePhaseFacade {

    private final TemplatePhaseService service;

    @Cacheable(value = Constants.CACHE_PHASE, key = "'companyId:' + #companyId")
    public List<TemplatePhase> all(Long companyId) {
        return service.list(Wrappers.<TemplatePhase>lambdaQuery().eq(TemplatePhase::getCompanyId, companyId));
    }

    @SuppressWarnings("unchecked")
    @Cacheable(value = Constants.CACHE_PHASE, key = "'companyId:' + #companyId + ':hash:' + #query.hashCode()")
    public Page<TemplatePhase> list(Long companyId, PageQuery query) {
        Page<TemplatePhase> page = new Page<>(query.getPage(), query.getLimit());
        LambdaQueryWrapper<TemplatePhase> wrapper = new LambdaQueryWrapper<TemplatePhase>()
                .eq(TemplatePhase::getCompanyId, companyId) // 限制企业
                .like(StringUtils.isNotEmpty(query.getKeyword()), TemplatePhase::getName, query.getKeyword())
                .orderByDesc(query.isSort(), TemplatePhase::getId);
        return service.page(page, wrapper);
    }

    @CacheEvict(value = Constants.CACHE_PHASE, allEntries = true)
    public boolean save(PhaseDTO DTO) {
        TemplatePhase item = Convert.convert(TemplatePhase.class, DTO);
        item.setCompanyId(JwtUtils.getCompanyId());
        return service.save(item);
    }

    @CacheEvict(value = Constants.CACHE_PHASE, allEntries = true)
    public boolean update(Long id, PhaseDTO DTO) {
        TemplatePhase item = Convert.convert(TemplatePhase.class, DTO).setId(id);
        return service.updateById(item);
    }

    @CacheEvict(value = Constants.CACHE_PHASE, allEntries = true)
    public boolean delete(Long id) {
        return service.removeById(id);
    }
}
