package cn.edu.admin.facade;

import cn.edu.admin.entity.*;
import cn.edu.admin.mapper.UserPageMapper;
import cn.edu.admin.pojo.dto.page.UserPageQuery;
import cn.edu.admin.pojo.dto.user.UserAddDTO;
import cn.edu.admin.pojo.dto.user.UserInfoDTO;
import cn.edu.admin.pojo.vo.UserRecordVO;
import cn.edu.admin.service.SysCompanyService;
import cn.edu.admin.service.SysUserKeyService;
import cn.edu.admin.service.SysUserRoleService;
import cn.edu.admin.service.SysUserService;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.Constants;
import cn.edu.evidence.api.EvidenceClient;
import cn.edu.evidence.pojo.KeyModel;
import cn.edu.redis.component.RedisService;
import cn.edu.web.util.JwtUtils;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.convert.Convert;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class UserFacade {

    private final EvidenceClient evidenceClient;
    private final PasswordEncoder passwordEncoder;
    private final RedisService redisService;
    private final RoleFacade roleFacade;
    private final SysCompanyService sysCompanyService;
    private final SysUserKeyService sysUserKeyService;
    private final SysUserRoleService sysUserRoleService;
    private final SysUserService sysUserService;
    private final UserPageMapper userPageMapper;

    @Cacheable(value = Constants.CACHE_USER, key = "'username:' + #username")
    public SysUser getByUsername(String username) {
        return sysUserService.getOne(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getUsername, username));
    }

    @Cacheable(value = Constants.CACHE_USER, key = "'id:' + #id")
    public SysUser getById(Long id) {
        return sysUserService.getById(id);
    }

    @Cacheable(value = Constants.CACHE_USER, key = "'hash:' + #query.hashCode()")
    public Page<UserRecordVO> allList(UserPageQuery query) {
        Page<UserRecordVO> page = new Page<>(query.getPage(), query.getLimit());
        return userPageMapper.allPage(page, query); // 联表查询
    }

    @Cacheable(value = Constants.CACHE_USER, key = "'companyId' + #companyId + ':hash:' + #query.hashCode()")
    public Page<UserRecordVO> list(Long companyId, UserPageQuery query) {
        Page<UserRecordVO> page = new Page<>(query.getPage(), query.getLimit());
        return userPageMapper.page(page, companyId, query); // 联表查询
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public Long save(UserAddDTO DTO) {
        SysUser user = Convert.convert(SysUser.class, DTO);
        return saveUser(user, UserRoleEnum.COMPANY_MEMBER);
    }

    public Long saveUser(SysUser user, UserRoleEnum userRoleEnum) {
        // 保存账号密码
        String username = user.getUsername();
        String password = user.getPassword();
        if (getByUsername(username) != null) {
            throw new GlobalException(Status.USERNAME_EXIST);
        }
        user.setPassword(passwordEncoder.encode(password));
        sysUserService.save(user);
        Long userId = user.getId();

        // 设置用户角色
        SysUserRole userRole = new SysUserRole()
                .setUserId(userId)
                .setRoleId(userRoleEnum.getCode());
        sysUserRoleService.save(userRole);

        // 生成区块链密钥
        KeyModel keyModel = evidenceClient.genKey().getData();
        SysUserKey userKey = Convert.convert(SysUserKey.class, keyModel);
        userKey.setUserId(userId);
        sysUserKeyService.save(userKey);

        return userId;
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void updateInfo(Long id, UserInfoDTO DTO) {
        SysUser user = Convert.convert(SysUser.class, DTO).setId(id);
        sysUserService.updateById(user);
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void updatePassword(Long id, String password) {
        SysUser user = new SysUser().setId(id).setPassword(passwordEncoder.encode(password));
        sysUserService.updateById(user);
        redisService.delete(Constants.OAUTH_USER + id); // 删除缓存
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void updateEnabled(Long id, Boolean enabled) {
        SysUser user = new SysUser().setId(id).setEnabled(enabled);
        sysUserService.updateById(user);
        redisService.delete(Constants.OAUTH_USER + id); // 删除缓存
    }

    // 内部使用
    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void updateCompanyId(Long id, Long companyId) {
        SysUser user = new SysUser().setId(id).setCompanyId(companyId);
        sysUserService.updateById(user);
        redisService.delete(Constants.OAUTH_USER + id); // 删除缓存
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void delete(Long id) {
        // 删除管理员
        SysCompany company = sysCompanyService.getOne(Wrappers.<SysCompany>lambdaQuery().eq(SysCompany::getAdminId, id));
        if (company != null) {
            // 是否还有其他成员
            if (sysUserService.count(Wrappers.<SysUser>lambdaQuery().eq(SysUser::getCompanyId, company.getId())) > 1) {
                throw new GlobalException(Status.COMPANY_USE_EXCEPTION);
            }
            throw new GlobalException(Status.FORBIDDEN); // 还是不要删了吧哈哈...
        }
        sysUserService.removeById(id);
        sysUserRoleService.remove(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getUserId, id));
        redisService.delete(Constants.OAUTH_USER + id); // 删除缓存
    }

    // 用户-角色
    @Cacheable(value = Constants.CACHE_USER, key = "'role:userId:' + #userId")
    public List<Long> getUserRoleId(Long userId) {
        return sysUserRoleService
                .list(Wrappers.<SysUserRole>lambdaQuery().eq(SysUserRole::getUserId, userId))
                .stream()
                .map(SysUserRole::getRoleId)
                .collect(Collectors.toList());
    }

    public List<SysRole> getUserRole(Long userId) {
        Map<Long, SysRole> roleMap = roleFacade.list().stream().collect(Collectors.toMap(SysRole::getId, Function.identity()));
        return getUserRoleId(userId)
                .stream()
                .map(roleMap::get)
                .collect(Collectors.toList());
    }

    @CacheEvict(value = Constants.CACHE_USER, allEntries = true)
    public void setUserRole(Long userId, List<Long> roleIds) {
        List<Long> dbRoleIds = getUserRoleId(userId);
        // 先删除
        if (CollectionUtil.isNotEmpty(dbRoleIds)) {
            List<Long> removeRoleIds = dbRoleIds.stream().filter(item -> !roleIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(removeRoleIds)) {
                sysUserRoleService.remove(Wrappers.<SysUserRole>lambdaQuery()
                        .eq(SysUserRole::getUserId, userId)
                        .in(SysUserRole::getRoleId, removeRoleIds));
            }
        }
        // 再添加
        if (CollectionUtil.isNotEmpty(roleIds)) {
            List<Long> saveRoleIds = roleIds.stream().filter(item -> !dbRoleIds.contains(item)).collect(Collectors.toList());
            if (CollectionUtil.isNotEmpty(saveRoleIds)) {
                List<SysUserRole> list = saveRoleIds.stream()
                        .map(roleId -> new SysUserRole().setUserId(userId).setRoleId(roleId))
                        .collect(Collectors.toList());
                sysUserRoleService.saveBatch(list);
            }
        }
        redisService.delete(Constants.OAUTH_USER + userId); // 删除缓存
    }
}
