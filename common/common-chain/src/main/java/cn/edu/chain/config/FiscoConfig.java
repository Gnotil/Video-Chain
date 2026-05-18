package cn.edu.chain.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Data
@ConfigurationProperties(prefix = "fisco")
@Configuration
public class FiscoConfig {

    private List<String> peers;

    private int groupId = 1;

    private String certPath = "conf";

    private String privateKey;
}
