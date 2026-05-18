package cn.edu.admin.controller;

import cn.edu.admin.facade.RegisterFacade;
import cn.edu.admin.pojo.dto.RegisterDTO;
import cn.edu.core.base.Result;
import cn.edu.core.utils.Constants;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Api(tags = "管理：注册")
@RestController
@RequestMapping(Constants.API + "/register")
@AllArgsConstructor
public class RegisterController {

    private final RegisterFacade registerFacade;

    @ApiOperation("注册企业")
    @PostMapping("")
    public Result<String> register(@RequestBody @Valid RegisterDTO DTO) {
        registerFacade.register(DTO);
        return Result.success();
    }

    // 审核 TODO
}
