package cn.edu.auth.config;

import cn.edu.core.base.Result;
import cn.edu.core.base.Status;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AccountExpiredException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.common.exceptions.InvalidGrantException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.security.auth.login.CredentialExpiredException;

@Slf4j
@RestControllerAdvice
public class AuthExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public Result<String> handleUsernameNotFoundException(UsernameNotFoundException e) {
        log.error(e.getMessage());
        return Result.failure(Status.USERNAME_NOT_FOUND);
    }

    @ExceptionHandler(InvalidGrantException.class)
    public Result<String> handleInvalidGrantException(InvalidGrantException e) {
        log.error(e.getMessage());
        return Result.failure(Status.INVALID_GRANT);
    }

    @ExceptionHandler(DisabledException.class)
    public Result<String> handleDisabledException(DisabledException e) {
        log.error(e.getMessage());
        return Result.failure(Status.ACCOUNT_DISABLED);
    }

    @ExceptionHandler(AccountExpiredException.class)
    public Result<String> handleAccountExpiredException(AccountExpiredException e) {
        log.error(e.getMessage());
        return Result.failure(Status.ACCOUNT_EXPIRED);
    }

    @ExceptionHandler(LockedException.class)
    public Result<String> handleLockedException(LockedException e) {
        log.error(e.getMessage());
        return Result.failure(Status.ACCOUNT_LOCKED);
    }

    @ExceptionHandler(CredentialExpiredException.class)
    public Result<String> handleCredentialExpiredException(CredentialExpiredException e) {
        log.error(e.getMessage());
        return Result.failure(Status.CREDENTIALS_EXPIRED);
    }

    @ExceptionHandler({InternalAuthenticationServiceException.class})
    public Result<String> handleInternalAuthenticationServiceException(InternalAuthenticationServiceException e) {
        log.error(e.getMessage());
        return Result.failure(e.getMessage());
    }
}
