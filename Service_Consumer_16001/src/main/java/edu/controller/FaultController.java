package edu.controller;

import edu.service.ProviderFaultService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ynu.edu.entity.User;

@RestController
@RequestMapping("/fault")
public class FaultController {
    @Resource
    private ProviderFaultService providerFaultService;

    @GetMapping("/circuitA/{userId}")
    public User circuitA(@PathVariable("userId") Integer userId) {
        return providerFaultService.callFailure(userId);
    }

    @GetMapping("/circuitB/{userId}")
    public User circuitB(@PathVariable("userId") Integer userId) {
        return providerFaultService.callSlow(userId);
    }

    @GetMapping("/bulkhead/{userId}")
    public User bulkhead(@PathVariable("userId") Integer userId) {
        return providerFaultService.callIsolation(userId);
    }

    @GetMapping("/rateLimiter/{userId}")
    public User rateLimiter(@PathVariable("userId") Integer userId) {
        return providerFaultService.callRateLimit(userId);
    }
}
