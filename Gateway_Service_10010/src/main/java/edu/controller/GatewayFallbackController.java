package edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class GatewayFallbackController {
    @GetMapping("/gateway/fallback/consumer")
    public Mono<Map<String, Object>> consumerFallback() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "fallback");
        result.put("source", "gateway fallback");
        result.put("message", "下游consumer-service暂不可用，请求已由Gateway降级处理");
        return Mono.just(result);
    }

    @GetMapping("/gateway/fallback/provider")
    public Mono<Map<String, Object>> providerFallback() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "fallback");
        result.put("source", "gateway fallback");
        result.put("message", "下游provider-service暂不可用，请求已由Gateway降级处理");
        return Mono.just(result);
    }
}
