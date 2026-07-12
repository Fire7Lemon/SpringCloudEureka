package ynu.edu.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import ynu.edu.config.ExperimentConfig;
import ynu.edu.entity.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/user")
public class UserController {
    private static final Map<Integer, User> userStore = new ConcurrentHashMap<>();

    @Value("${server.port}")
    private String serverPort;

    private final ExperimentConfig experimentConfig;

    public UserController(ExperimentConfig experimentConfig) {
        this.experimentConfig = experimentConfig;
    }

    static {
        User defaultUser = new User();
        defaultUser.setUserId(1);
        defaultUser.setUserName("11000:User1");
        defaultUser.setUserPassword("11000:password1");
        userStore.put(1, defaultUser);
    }

    @GetMapping("/getUserById/{userId}")
    public User getUserById(@PathVariable("userId") Integer userId) {
        User user = userStore.get(userId);
        if (user != null) {
            return user;
        }
        user = new User();
        user.setUserId(userId);
        user.setUserName(serverPort + ":User" + userId);
        user.setUserPassword(serverPort + ":password" + userId);
        return user;
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        user.setUserName(serverPort + ":" + user.getUserName());
        user.setUserPassword(serverPort + ":" + user.getUserPassword());
        userStore.put(user.getUserId(), user);
        return user;
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestBody User user) {
        if (userStore.containsKey(user.getUserId())) {
            user.setUserName(serverPort + ":" + user.getUserName());
            user.setUserPassword(serverPort + ":" + user.getUserPassword());
            userStore.put(user.getUserId(), user);
            return user;
        }
        user.setUserName(serverPort + ":notFound");
        return user;
    }

    @DeleteMapping("/deleteUser/{userId}")
    public User deleteUser(@PathVariable("userId") Integer userId) {
        User removed = userStore.remove(userId);
        if (removed != null) {
            return removed;
        }
        User user = new User();
        user.setUserId(userId);
        user.setUserName(serverPort + ":notFound");
        user.setUserPassword(serverPort + ":notFound");
        return user;
    }

    @GetMapping("/failure/{userId}")
    public User failure(@PathVariable("userId") Integer userId) {
        throw new RuntimeException(serverPort + ":failure");
    }

    @GetMapping("/slow/{userId}")
    public User slow(@PathVariable("userId") Integer userId) throws InterruptedException {
        Thread.sleep(2800);
        User user = new User();
        user.setUserId(userId);
        user.setUserName(serverPort + ":slow" + userId);
        user.setUserPassword(serverPort + ":slowPassword" + userId);
        return user;
    }

    @GetMapping("/isolation/{userId}")
    public User isolation(@PathVariable("userId") Integer userId) throws InterruptedException {
        Thread.sleep(800);
        User user = new User();
        user.setUserId(userId);
        user.setUserName(serverPort + ":isolation" + userId);
        user.setUserPassword(serverPort + ":isolationPassword" + userId);
        return user;
    }

    @GetMapping("/config")
    public Map<String, Object> config() {
        return experimentConfig.currentConfig();
    }
}
