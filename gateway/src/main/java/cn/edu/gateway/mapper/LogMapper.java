package cn.edu.gateway.mapper;

import cn.edu.gateway.model.GatewayLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

@Service
public interface LogMapper {

    @Insert("INSERT INTO sys_log(ip, uri, method, company_id, user_id, username," +
            " request_param, request_body, response_data, request_time, response_time)" +
            " VALUES(#{log.ip}, #{log.uri}, #{log.method}, #{log.companyId}, #{log.userId}, #{log.username}," +
            " #{log.requestParam}, #{log.requestBody}, #{log.responseData}," +
            " #{log.requestTime, jdbcType=TIMESTAMP}, #{log.responseTime, jdbcType=TIMESTAMP})")
    void add(@Param("log") GatewayLog log);
}
