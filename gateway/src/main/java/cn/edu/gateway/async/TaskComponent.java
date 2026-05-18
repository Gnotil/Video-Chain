package cn.edu.gateway.async;

import cn.edu.gateway.mapper.LogMapper;
import cn.edu.gateway.model.GatewayLog;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class TaskComponent {

    private final LogMapper logMapper;

    @Async
    public void addLog(GatewayLog log) {
        logMapper.add(log);
    }
}
