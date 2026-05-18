package cn.edu.gateway.facade;

import cn.edu.core.utils.Constants;
import cn.edu.gateway.mapper.RuleMapper;
import cn.edu.gateway.model.Rule;
import cn.edu.redis.component.RedisService;
import com.alibaba.fastjson.JSON;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Transactional
@AllArgsConstructor
public class RuleFacade {

    private final RedisService redisService;
    private final RuleMapper ruleMapper;

    public Map<String, Object> listRule() {
        Map<String, Object> ruleMap = (Map<String, Object>) redisService.get(Constants.RBAC_RULE);
        if (ruleMap == null) {
            ruleMap = new HashMap<>();
            List<Rule> list = ruleMapper.list();
            for (Rule rule : list) {
                log.info(JSON.toJSONString(rule));
                String key = rule.getMethod() + ":" + rule.getUrl();
                Object value = rule.getRoles();
                ruleMap.put(key, value);
            }
            redisService.set(Constants.RBAC_RULE, ruleMap, Constants.RBAC_EXPIRE);
        }
        return ruleMap;
    }
}
