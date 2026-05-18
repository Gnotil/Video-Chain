package cn.edu.video.components;

import cn.edu.core.base.GlobalException;
import cn.edu.core.base.Status;
import cn.edu.video.components.model.Location;
import cn.edu.video.config.MapConfig;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Component
@AllArgsConstructor
public class MapService {

    private static final String LOCALHOST = "127.0.0.1";

    private final MapConfig mapConfig;
    private final RestTemplate restTemplate;

    public Location getLocationByIp(String ip) {
        if (LOCALHOST.equals(ip)) return Location.localhost();
        UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(mapConfig.getApi())
                .queryParam("ak", mapConfig.getAk())
                .queryParam("coor", mapConfig.getCoor())
                .queryParam("ip", ip);
        Location location = restTemplate.getForObject(builder.toUriString(), Location.class);
        if (location == null)
            throw new GlobalException(Status.MAP_LOCATION_ERROR.getCode(), ip);
        if (location.getStatus() != 0)
            throw new GlobalException(Status.MAP_LOCATION_ERROR.getCode(), location.getMessage());
        return location;
    }
}
