package cn.edu.video.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@ConfigurationProperties(prefix = "map")
@Configuration
public class MapConfig {

    private String api;
    private String ak;
    private String coor;
}
