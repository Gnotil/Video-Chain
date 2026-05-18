package cn.edu.admin.pojo.dto.page;

import cn.edu.core.dto.PageQuery;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class LogPageQuery extends PageQuery {

    @ApiModelProperty(value = "IP")
    private String ip;

    @ApiModelProperty(value = "路径")
    private String uri;

    @ApiModelProperty(value = "方法")
    private String method;

    @ApiModelProperty(value = "用户名")
    private String username;

    @ApiModelProperty(value = "开始时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date start;

    @ApiModelProperty(value = "结束时间")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date end;
}
