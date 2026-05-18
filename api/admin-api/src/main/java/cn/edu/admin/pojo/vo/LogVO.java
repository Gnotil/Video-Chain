package cn.edu.admin.pojo.vo;

import cn.edu.core.vo.BaseVO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class LogVO extends BaseVO {
    private String id;
    private String ip;
    private String uri;
    private String method;
    private Long companyId;
    private Long userId;
    private String username;
    private String requestParam;
    private String requestBody;
    private String responseData;
    private Date requestTime;
    private Date responseTime;

    private String executeTime;

    public String getExecuteTime() {
        if (requestTime != null && responseTime != null) {
            return (responseTime.getTime() - requestTime.getTime()) + "ms";
        }
        return null;
    }
}
