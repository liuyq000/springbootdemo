package org.demo.controller;

import org.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.*;
import java.util.concurrent.TimeUnit;

@RestController
public class RedisController {


    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private RedisTemplate redisTemplate;


    @GetMapping("/getUser")
    @Cacheable(value = "user-key")
    public User getUser() {
//        User user=new User("aa@126.com", "aa", "aa123456");
        User user = new User();
        System.out.println("若下面没出现“无缓存的时候调用”字样且能打印出数据表示测试成功");
        return user;
    }


    @GetMapping("/uid")
    String uid(HttpSession session) {
        UUID uid = (UUID) session.getAttribute("uid");
        if (uid == null) {
            uid = UUID.randomUUID();
        }
        session.setAttribute("uid", uid);
        return session.getId();
    }

    @PostMapping("/addRedis")
    String addRedis(@RequestParam("key") String key) {
        User user = new User();
        ValueOperations<String, User> operations = redisTemplate.opsForValue();
        operations.set(key, user);
        return "ok";
    }

    @GetMapping("/getRedis")
    String getRedis(@RequestParam("key") String key) {
        ValueOperations<String, User> operations = redisTemplate.opsForValue();
        User user = operations.get(key);
        return user.toString();
    }


    String gettest() {

        // 存储
        redisTemplate.opsForValue().set("key", "value");
        redisTemplate.opsForValue().set("key", "value", 30, TimeUnit.MINUTES);

        // 获取
        String value = (String) redisTemplate.opsForValue().get("key");

        // 删除
        redisTemplate.delete("key");

        // 判断是否存在
        boolean exists = redisTemplate.hasKey("key");

        // 设置过期时间
        redisTemplate.expire("key", 30, TimeUnit.MINUTES);

        // 获取过期时间
        Long expireTime = redisTemplate.getExpire("key", TimeUnit.SECONDS);

        // 递增
        redisTemplate.opsForValue().increment("counter", 1);

        // 批量操作
        Map<String, String> map = new HashMap<>();
        map.put("key1", "value1");
        map.put("key2", "value2");
        redisTemplate.opsForValue().multiSet(map);

        // 批量获取
        List<String> keys = Arrays.asList("key1", "key2");
        List<Object> values = redisTemplate.opsForValue().multiGet(keys);
        return "";
    }


}