package cn.edu.admin.api;

import cn.edu.admin.api.fallback.AuthClientFallbackFactory;
import cn.edu.admin.pojo.model.AuthClient;
import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "service-admin", fallbackFactory = AuthClientFallbackFactory.class)
public interface AdminClient {

    String API = Constants.API + "/auth";

    @GetMapping(API + "/user/{username}")
    Result<AuthUser> getUserByUsername(@PathVariable("username") String username);

    @GetMapping(API + "/client/{clientId}")
    Result<AuthClient> getClientById(@PathVariable("clientId") String clientId);

    @GetMapping(API + "/companyAdmin/{companyId}")
    Result<AuthUser> getCompanyAdmin(@PathVariable("companyId") Long companyId);

    @GetMapping(API + "/secret/{userId}")
    Result<String> getSecretById(@PathVariable("userId") Long userId);
}
