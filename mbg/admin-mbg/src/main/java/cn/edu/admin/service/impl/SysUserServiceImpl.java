package cn.edu.admin.service.impl;

import cn.edu.admin.entity.SysUser;
import cn.edu.admin.mapper.SysUserMapper;
import cn.edu.admin.service.SysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

}
