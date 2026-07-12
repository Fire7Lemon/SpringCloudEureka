package edu.service;

import edu.feign.UserFeignClient;
import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import ynu.edu.entity.User;

@Service
public class ProviderFaultService {
    @Resource
    private UserFeignClient userFeignClient;

    @CircuitBreaker(name = "circuitBreakerA", fallbackMethod = "failureFallback")
    public User callFailure(Integer userId) {
        return userFeignClient.failure(userId);
    }

    public User failureFallback(Integer userId, Throwable throwable) {
        User user = new User();
        user.setUserId(userId);
        user.setUserName("FALLBACK:circuitBreakerA");
        user.setUserPassword("circuitBreakerA降级:" + throwable.getClass().getSimpleName());
        return user;
    }

    @CircuitBreaker(name = "circuitBreakerB", fallbackMethod = "slowFallback")
    public User callSlow(Integer userId) {
        return userFeignClient.slow(userId);
    }

    public User slowFallback(Integer userId, Throwable throwable) {
        User user = new User();
        user.setUserId(userId);
        user.setUserName("FALLBACK:circuitBreakerB");
        user.setUserPassword("circuitBreakerB慢调用降级:" + throwable.getClass().getSimpleName());
        return user;
    }

    @Bulkhead(name = "bulkheadA", fallbackMethod = "isolationFallback")
    public User callIsolation(Integer userId) {
        return userFeignClient.isolation(userId);
    }

    public User isolationFallback(Integer userId, Throwable throwable) {
        User user = new User();
        user.setUserId(userId);
        user.setUserName("FALLBACK:bulkheadA");
        user.setUserPassword("bulkheadA并发隔离降级:" + throwable.getClass().getSimpleName());
        return user;
    }

    @RateLimiter(name = "rateLimiterA", fallbackMethod = "rateLimitFallback")
    public User callRateLimit(Integer userId) {
        return userFeignClient.getUserById(userId);
    }

    public User rateLimitFallback(Integer userId, Throwable throwable) {
        User user = new User();
        user.setUserId(userId);
        user.setUserName("FALLBACK:rateLimiterA");
        user.setUserPassword("rateLimiterA限流降级:" + throwable.getClass().getSimpleName());
        return user;
    }
}
