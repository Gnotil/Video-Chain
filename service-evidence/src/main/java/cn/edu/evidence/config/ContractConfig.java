package cn.edu.evidence.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@ConfigurationProperties(prefix = "contract")
@Configuration
public class ContractConfig {
    private String evidenceAddress;
}
