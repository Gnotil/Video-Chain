package cn.edu.admin.api.fallback;

import cn.edu.admin.api.AdminClient;
import cn.edu.admin.pojo.model.AuthClient;
import cn.edu.admin.pojo.model.AuthUser;
import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AuthClientFallbackFactory implements FallbackFactory<AdminClient> {
    @Override
    public AdminClient create(Throwable cause) {
        log.error("AuthFeignFallbackFactory Error: " + cause.getMessage());
        return new AdminClient() {
            @Override
            public Result<AuthUser> getUserByUsername(String username) {
                log.error("【降级】getUserByUsername: " + username);
                return Result.failure(Status.FAILURE);
            }

            @Override
            public Result<AuthClient> getClientById(String clientId) {
                log.error("【降级】getClientById: " + clientId);
                return Result.failure(Status.FAILURE);
            }

            @Override
            public Result<AuthUser> getCompanyAdmin(Long companyId) {
                log.error("【降级】getCompanyAdmin: " + companyId);
                return Result.failure(Status.FAILURE);
            }

            @Override
            public Result<String> getSecretById(Long userId) {
                log.error("【降级】getSecretById: " + userId);
                return Result.failure(Status.FAILURE);
            }
        };
    }
}
