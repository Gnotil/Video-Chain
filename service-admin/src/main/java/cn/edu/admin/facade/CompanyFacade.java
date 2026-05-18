package cn.edu.admin.facade;

import cn.edu.admin.entity.SysCompany;
import cn.edu.admin.entity.SysUser;
import cn.edu.admin.pojo.dto.CompanyDTO;
import cn.edu.admin.service.SysCompanyService;
import cn.edu.admin.service.SysUserService;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.dto.PageQuery;
import cn.edu.core.utils.Constants;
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

@Service
@Transactional
@AllArgsConstructor
public class CompanyFacade {

    private final SysCompanyService sysCompanyService;
    private final SysUserService sysUserService;

    @Cacheable(value = Constants.CACHE_COMPANY, key = "'id:' + #id")
    public SysCompany getById(Long id) {
        return sysCompanyService.getById(id);
    }

    @SuppressWarnings("unchecked")
    @Cacheable(value = Constants.CACHE_COMPANY, key = "'hash:' + #query.hashCode()")
    public Page<SysCompany> list(PageQuery query) {
        Page<SysCompany> page = new Page<>(query.getPage(), query.getLimit());
        LambdaQueryWrapper<SysCompany> wrapper = new LambdaQueryWrapper<SysCompany>()
                .like(StringUtils.isNotEmpty(query.getKeyword()), SysCompany::getName, query.getKeyword())
                .orderByDesc(query.isSort(), SysCompany::getId);
        return sysCompanyService.page(page, wrapper);
    }

    @CacheEvict(value = Constants.CACHE_COMPANY, allEntries = true)
    public Long save(CompanyDTO DTO) {
        SysCompany company = Convert.convert(SysCompany.class, DTO);
        sysCompanyService.save(company);
        return company.getId();
    }

    @CacheEvict(value = Constants.CACHE_COMPANY, allEntries = true)
    public void update(Long id, CompanyDTO DTO) {
        SysCompany company = Convert.convert(SysCompany.class, DTO).setId(id);
        sysCompanyService.updateById(company);
    }

    @CacheEvict(value = Constants.CACHE_COMPANY, allEntries = true)
    public void delete(Long id) {
        if (sysUserService.count(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getCompanyId, id)) != 0) {
            throw new GlobalException(Status.COMPANY_USE_EXCEPTION);
        }
        sysCompanyService.removeById(id);
    }

    @CacheEvict(value = Constants.CACHE_COMPANY, allEntries = true)
    public void setCompanyAdmin(Long id, Long adminId) {
        SysCompany company = new SysCompany().setId(id).setAdminId(adminId);
        sysCompanyService.updateById(company);
    }
}
