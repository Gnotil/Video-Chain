package cn.edu.gateway.filter;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.ArrayList;
import java.util.List;

@Data
@PropertySource({"classpath:filter-urls.properties"})
@ConfigurationProperties(prefix = "filter")
@Configuration
public class FilterUrlsConfig {

    private List<String> urls = new ArrayList<>();
}
