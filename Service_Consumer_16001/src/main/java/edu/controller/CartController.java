package edu.controller;

import jakarta.annotation.Resource;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import edu.config.ExperimentConfig;
import ynu.edu.entity.Cart;
import ynu.edu.entity.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Resource
    private RestTemplate restTemplate;
    @Resource // 表示通过配置文件直接获取信息
    private DiscoveryClient discoveryClient;
    @Resource
    private ExperimentConfig experimentConfig;

    @GetMapping("getCartByUserId/{userId}")
    public Cart getCartByUserId(@PathVariable("userId") Integer userId) {

        Cart cart = new Cart();
        User user = restTemplate.getForObject("http://provider-service/user/getUserById/" + userId, User.class);

        cart.setUser(user);
        List<String> goodList = new ArrayList<>();
        goodList.add("张鑫宇xyz");
        goodList.add("王志濠abc");
        cart.setGoodList(goodList);
        return cart;
    }

    @GetMapping("/config")
    public Map<String, Object> config() {
        return experimentConfig.currentConfig();
    }
}
