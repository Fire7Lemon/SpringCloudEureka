package edu.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class GatewayRateLimitFilter implements GlobalFilter, Ordered {
    private static final int LIMIT_PER_WINDOW = 5;
    private static final long WINDOW_MILLIS = 2000L;
    private final ConcurrentHashMap<String, RateWindow> windows = new ConcurrentHashMap<>();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String path = exchange.getRequest().getURI().getPath();
        if (path.startsWith("/actuator") || path.startsWith("/gateway/fallback")) {
            return chain.filter(exchange);
        }
        String clientKey = exchange.getRequest().getRemoteAddress() == null
                ? "unknown"
                : exchange.getRequest().getRemoteAddress().getAddress().getHostAddress();
        long now = System.currentTimeMillis();
        RateWindow window = windows.compute(clientKey, (key, current) -> {
            if (current == null || now - current.windowStart >= WINDOW_MILLIS) {
                return new RateWindow(now);
            }
            return current;
        });
        int currentCount = window.counter.incrementAndGet();
        if (currentCount > LIMIT_PER_WINDOW) {
            exchange.getResponse().setStatusCode(HttpStatus.TOO_MANY_REQUESTS);
            exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
            String body = "{\"status\":429,\"message\":\"gateway入口限流:2秒内最多5次请求\"}";
            DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(body.getBytes(StandardCharsets.UTF_8));
            return exchange.getResponse().writeWith(Mono.just(buffer));
        }
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -150;
    }

    private static class RateWindow {
        private final long windowStart;
        private final AtomicInteger counter = new AtomicInteger(0);

        private RateWindow(long windowStart) {
            this.windowStart = windowStart;
        }
    }
}
