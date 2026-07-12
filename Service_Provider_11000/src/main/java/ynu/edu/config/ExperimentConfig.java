package ynu.edu.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

@Component
@RefreshScope
public class ExperimentConfig {
    @Value("${server.port}")
    private String serverPort;

    @Value("${experiment.message:未配置}")
    private String experimentMessage;

    public Map<String, Object> currentConfig() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("port", serverPort);
        result.put("experimentMessage", experimentMessage);
        return result;
    }
}
