package edu.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import ynu.edu.entity.User;

@FeignClient(name = "provider-service")
public interface UserFeignClient {
    @GetMapping("/user/getUserById/{userId}")
    User getUserById(@PathVariable("userId") Integer userId);

    @PostMapping("/user/addUser")
    User addUser(@RequestBody User user);

    @PutMapping("/user/updateUser")
    User updateUser(@RequestBody User user);

    @DeleteMapping("/user/deleteUser/{userId}")
    User deleteUser(@PathVariable("userId") Integer userId);
}
