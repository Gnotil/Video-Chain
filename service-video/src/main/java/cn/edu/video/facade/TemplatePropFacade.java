package cn.edu.video.facade;

import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
import cn.edu.video.entity.TemplateProp;
import cn.edu.video.pojo.dto.PropDTO;
import cn.edu.video.service.TemplatePropService;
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
public class TemplatePropFacade {

    private final TemplatePropService service;

    @Cacheable(value = Constants.CACHE_PROP, key = "'companyId:' + #companyId")
    public List<TemplateProp> all(Long companyId) {
        return service.list(Wrappers.<TemplateProp>lambdaQuery().eq(TemplateProp::getCompanyId, companyId));
    }

    @SuppressWarnings("unchecked")
    @Cacheable(value = Constants.CACHE_PROP, key = "'companyId:' + #companyId + ':hash:' + #query.hashCode()")
    public Page<TemplateProp> list(Long companyId, PageQuery query) {
        Page<TemplateProp> page = new Page<>(query.getPage(), query.getLimit());
        LambdaQueryWrapper<TemplateProp> wrapper = new LambdaQueryWrapper<TemplateProp>()
                .eq(TemplateProp::getCompanyId, companyId) // 限制企业
                .like(StringUtils.isNotEmpty(query.getKeyword()), TemplateProp::getName, query.getKeyword())
                .orderByDesc(query.isSort(), TemplateProp::getId);
        return service.page(page, wrapper);
    }

    @CacheEvict(value = Constants.CACHE_PROP, allEntries = true)
    public boolean save(PropDTO DTO) {
        TemplateProp item = Convert.convert(TemplateProp.class, DTO);
        item.setCompanyId(JwtUtils.getCompanyId());
        return service.save(item);
    }

    @CacheEvict(value = Constants.CACHE_PROP, allEntries = true)
    public boolean update(Long id, PropDTO DTO) {
        TemplateProp item = Convert.convert(TemplateProp.class, DTO).setId(id);
        return service.updateById(item);
    }

    @CacheEvict(value = Constants.CACHE_PROP, allEntries = true)
    public boolean delete(Long id) {
        return service.removeById(id);
    }
}
