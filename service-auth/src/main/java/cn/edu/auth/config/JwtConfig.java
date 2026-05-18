package cn.edu.auth.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Data
@PropertySource({"classpath:jwt.properties"})
@ConfigurationProperties(prefix = "jwt")
@Configuration
public class JwtConfig {

    private String privateKey;

    private String password;
}
