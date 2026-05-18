package cn.edu.auth.controller;

import cn.edu.admin.api.AdminClient;
import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.auth.enums.AuthenticationMethodEnum;
import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import cn.edu.core.enums.UserRoleEnum;
import cn.edu.core.utils.Constants;
import cn.edu.core.utils.SecurityConstants;
import cn.edu.redis.component.RedisService;
import cn.edu.web.util.JwtUtils;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.oauth2.provider.endpoint.TokenEndpoint;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.constraints.NotEmpty;
import java.security.Principal;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Api(tags = "【认证中心】")
@RestController
@RequestMapping("/oauth")
@AllArgsConstructor
public class AuthController {

    private final AdminClient adminClient;
    private final RedisService redisService;
    private final TokenEndpoint tokenEndpoint;

    @ApiOperation(value = "Oauth2认证")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "grant_type", defaultValue = "password", value = "授权模式"),
            @ApiImplicitParam(name = "client_id", defaultValue = "client", value = "Oauth2客户端ID"),
            @ApiImplicitParam(name = "client_secret", defaultValue = "123456", value = "Oauth2客户端密钥"),
            @ApiImplicitParam(name = "refresh_token", value = "刷新token"),
            @ApiImplicitParam(name = "key", value = "Token换取Key"),
            @ApiImplicitParam(name = "username", defaultValue = "admin", value = "账号"),
            @ApiImplicitParam(name = "password", defaultValue = "admin", value = "密码")
    })
    @PostMapping("/token")
    public Result<Object> token(
            @ApiIgnore Principal principal,
            @ApiIgnore @RequestParam Map<String, String> parameters
    ) throws HttpRequestMethodNotSupportedException {
        Object accessToken = tokenEndpoint.postAccessToken(principal, parameters).getBody();
        return Result.success(accessToken);
    }

    @ApiOperation(value = "登录")
    @PostMapping("/login")
    public Result<Object> login(@RequestBody LoginReq req) throws HttpRequestMethodNotSupportedException {
        User clientUser = new User(req.getClientId(), req.getClientSecret(), new ArrayList<>());
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(clientUser, null, new ArrayList<>());
        Map<String, String> map = new HashMap<>();
        map.put("username", req.getUsername());
        map.put("password", req.getPassword());
        map.put("grant_type", req.getGrantType());
        Object accessToken = tokenEndpoint.postAccessToken(token, map).getBody();
        return Result.success(accessToken);
    }

    @ApiOperation(value = "注销")
    @PostMapping("/logout")
    public Result<String> logout() {
        try {
            JSONObject payload = JwtUtils.getJwtPayload();
            String jti = payload.getString(SecurityConstants.JWT_JTI_KEY); // 唯一标识
            Long expireTime = payload.getLong(SecurityConstants.JWT_EXP_KEY); // 过期时间（单位：秒）
            if (expireTime != null) {
                long currentTime = System.currentTimeMillis() / 1000; // 当前时间（单位：秒）
                if (expireTime > currentTime) {
                    // 缓存时间：token过期剩余时间
                    redisService.set(SecurityConstants.TOKEN_BLACKLIST_PREFIX + jti, "", (expireTime - currentTime), TimeUnit.SECONDS);
                }
            } else {
                // 缓存时间：永久
                redisService.set(SecurityConstants.TOKEN_BLACKLIST_PREFIX + jti, "");
            }
            return Result.success("注销成功！！！");
        } catch (Exception e) {
            return Result.success("ok!!!");
        }
    }

    @ApiOperation(value = "Token换取Key：超管进入企业后台")
    @PostMapping("/gm")
    public Result<String> gm(@RequestParam("companyId") Long companyId) {
        if (JwtUtils.isNotGM()) {
            throw new GlobalException(Status.AUTHENTICATION_ENTRY_POINT);
        }
        AuthUser user = adminClient.getCompanyAdmin(companyId).getData();
        // 设置角色
        user.setRoles(Collections.singletonList(UserRoleEnum.COMPANY_ADMIN.getName()));
        // 认证方式：GM
        user.setAuthenticationMethod(AuthenticationMethodEnum.GM.getName());
        // grant_type: exchange
        // key: xxx
        String key = UUID.randomUUID().toString().replace("-", "");
        redisService.set(Constants.OAUTH_EXCHANGE + key, user, Constants.OAUTH_EXPIRE);
        return Result.success(key);
    }

    @ApiOperation(value = "Token换取Key：切换角色")
    @PostMapping("/change")
    public Result<String> change(@RequestParam("role") String role) {
        String username = JwtUtils.getUsername();
        AuthUser user = adminClient.getUserByUsername(username).getData();
        if (!user.getRoles().contains(role)) {
            throw new GlobalException(Status.AUTHENTICATION_ENTRY_POINT);
        }
        // 设置角色
        user.setRoles(Collections.singletonList(role));
        // 认证方式：USERNAME
        user.setAuthenticationMethod(AuthenticationMethodEnum.USERNAME.getName());
        // grant_type: exchange
        // key: xxx
        String key = UUID.randomUUID().toString().replace("-", "");
        redisService.set(Constants.OAUTH_EXCHANGE + key, user, Constants.OAUTH_EXPIRE);
        return Result.success(key);
    }

    @Data
    public static class LoginReq {
        @ApiModelProperty(value = "账号")
        @NotEmpty(message = "账号不能为空")
        @Length(min = 3, max = 12, message = "账号长度为3-12")
        private String username;

        @ApiModelProperty(value = "密码")
        @NotEmpty(message = "密码不能为空")
        @Length(min = 3, max = 12, message = "密码长度为3-12")
        private String password;

        // ↓ hidden

        @ApiModelProperty(value = "授权模式", example = "password", hidden = true)
        private String grantType = "password";

        @ApiModelProperty(value = "Oauth2客户端ID", example = "client", hidden = true)
        private String clientId = "client";

        @ApiModelProperty(value = "Oauth2客户端密钥", example = "123456", hidden = true)
        private String clientSecret = "123456";
    }
}
