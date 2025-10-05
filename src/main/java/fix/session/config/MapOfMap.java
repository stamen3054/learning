package fix.session.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "map.of.map")
@Data
public class MapOfMap {
    Map<String, Map<String, String>> offsetAccount = new HashMap<>();
}
