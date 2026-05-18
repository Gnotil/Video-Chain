package cn.edu.auth.model;

import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.core.utils.SecurityConstants;
import cn.hutool.core.collection.CollectionUtil;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;

@Data
public class OAuthUserDetails implements UserDetails {

    // 默认字段
    private String username;
    private String password;
    private Boolean enabled;
    private Collection<SimpleGrantedAuthority> authorities;

    // 扩展字段
    private Long userId; // 用户ID
    private Long companyId; // 企业ID
    private String authenticationMethod; // 认证方式

    public OAuthUserDetails(AuthUser user) {
        // 默认字段
        this.setUsername(user.getUsername());
        this.setPassword(SecurityConstants.ENCODER_BCRYPT + user.getPassword()); // BCRYPT算法
        this.setEnabled(user.getEnabled());
        if (CollectionUtil.isNotEmpty(user.getRoles())) {
            authorities = new ArrayList<>();
            // user.getRoles().forEach(role -> authorities.add(new SimpleGrantedAuthority(role)));
            authorities.add(new SimpleGrantedAuthority(user.getRoles().get(0))); // 单一角色
        }
        // 扩展字段
        this.setUserId(user.getId());
        this.setCompanyId(user.getCompanyId());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return this.authorities;
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }
}
