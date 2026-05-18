package cn.edu.gateway.model;

import com.alibaba.fastjson.JSONObject;
import lombok.Data;
import org.springframework.util.MultiValueMap;

import java.util.Date;

@Data
public class GatewayLog {

    /**
     * IP
     */
    private String ip;

    /**
     * URI
     */
    private String uri;

    /**
     * 请求类型
     */
    private String method;

    /**
     * 操作企业ID
     */
    private Long companyId;

    /**
     * 操作用户ID
     */
    private Long userId;

    /**
     * 操作用户名
     */
    private String username;

    /**
     * 请求参数
     */
    private String requestParam;

    /**
     * 请求体
     */
    private String requestBody;

    /**
     * 响应体
     */
    private String responseData;

    /**
     * 请求时间
     */
    private Date requestTime;

    /**
     * 响应时间
     */
    private Date responseTime;

    /**
     * 执行时间
     */
    private String executeTime;

    public String getExecuteTime() {
        if (requestTime != null && responseTime != null) {
            return (responseTime.getTime() - requestTime.getTime()) + "ms";
        }
        return null;
    }
}
