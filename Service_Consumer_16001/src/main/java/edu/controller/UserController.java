package edu.controller;

import edu.feign.UserFeignClient;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.User;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/feign")
public class UserController {
    @Resource
    private UserFeignClient userFeignClient;

    @GetMapping("/get/{userId}")
    public User getUserById(@PathVariable("userId") Integer userId) {
        return userFeignClient.getUserById(userId);
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return userFeignClient.addUser(user);
    }

    @PutMapping("/update")
    public User updateUser(@RequestBody User user) {
        return userFeignClient.updateUser(user);
    }

    @DeleteMapping("/delete/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        return userFeignClient.deleteUser(userId);
    }

    @GetMapping("/lbRandom")
    public List<Map<String, Object>> lbRandom() {
        List<Map<String, Object>> results = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            User user = userFeignClient.getUserById(1);
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("requestNo", i);
            item.put("userName", user.getUserName());
            item.put("providerPort", user.getUserName().split(":")[0]);
            item.put("status", "200");
            results.add(item);
        }
        return results;
    }
}
