package cn.edu.admin.controller;

import cn.edu.admin.facade.UserFacade;
import cn.edu.admin.pojo.dto.page.UserPageQuery;
import cn.edu.admin.pojo.dto.user.UpdatePasswordDTO;
import cn.edu.admin.pojo.dto.user.UserAddDTO;
import cn.edu.admin.pojo.dto.user.UserEnabledDTO;
import cn.edu.admin.pojo.dto.user.UserInfoDTO;
import cn.edu.admin.pojo.vo.UserRecordVO;
import cn.edu.core.base.Result;
import cn.edu.core.dto.IdsRequest;
import cn.edu.core.utils.Constants;
import cn.edu.web.util.JwtUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Api(tags = "【超管操作】")
@RestController
@RequestMapping(Constants.API + "/gm")
@AllArgsConstructor
public class GMController {

    private final UserFacade userFacade;

    @ApiOperation("获取用户列表")
    @GetMapping("/listAllUser")
    public Result<List<UserRecordVO>> list(@Valid UserPageQuery query) {
        Page<UserRecordVO> page = userFacade.allList(query);
        return Result.success(page.getRecords(), page.getTotal());
    }

    @ApiOperation("添加用户")
    @PostMapping("addUser")
    public Result<Long> save(@RequestBody @Valid UserAddDTO DTO) {
        Long userId = userFacade.save(DTO);
        return Result.success(userId);
    }
}
