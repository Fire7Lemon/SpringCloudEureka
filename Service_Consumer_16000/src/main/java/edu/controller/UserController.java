package edu.controller;

import jakarta.annotation.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import ynu.edu.entity.User;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user/rt")
public class UserController {
    private static final String PROVIDER_URL = "http://provider-service/user";

    @Resource
    private RestTemplate restTemplate;

    @GetMapping("/get/{userId}")
    public User getUserById(@PathVariable("userId") Integer userId) {
        return restTemplate.getForObject(PROVIDER_URL + "/getUserById/" + userId, User.class);
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user) {
        return restTemplate.postForObject(PROVIDER_URL + "/addUser", user, User.class);
    }

    @PutMapping("/update")
    public User updateUser(@RequestBody User user) {
        HttpEntity<User> entity = new HttpEntity<>(user);
        ResponseEntity<User> response = restTemplate.exchange(PROVIDER_URL + "/updateUser", HttpMethod.PUT, entity, User.class);
        return response.getBody();
    }

    @DeleteMapping("/delete/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        ResponseEntity<User> response = restTemplate.exchange(PROVIDER_URL + "/deleteUser/" + userId, HttpMethod.DELETE, null, User.class);
        return response.getBody();
    }

    @GetMapping("/lbRoundRobin")
    public List<Map<String, Object>> lbRoundRobin() {
        List<Map<String, Object>> results = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            User user = restTemplate.getForObject(PROVIDER_URL + "/getUserById/1", User.class);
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
