package org.demo.server.impl;

import lombok.extern.slf4j.Slf4j;
import org.demo.model.User;
import org.demo.server.UserService;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class UserServiceImpl implements UserService {
    
    // 模拟数据库存储
    private static final Map<String, User> USER_DB = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        // 初始化测试用户数据
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("admin123");
        admin.setNickname("管理员");
        admin.setEmail("admin@example.com");
        admin.setAge(30);
        USER_DB.put("admin", admin);

        User user1 = new User();
        user1.setUsername("zhangsan");
        user1.setPassword("123456");
        user1.setNickname("张三");
        user1.setEmail("zhangsan@example.com");
        user1.setAge(25);
        USER_DB.put("zhangsan", user1);

        User user2 = new User();
        user2.setUsername("lisi");
        user2.setPassword("123456");
        user2.setNickname("李四");
        user2.setEmail("lisi@example.com");
        user2.setAge(28);
        USER_DB.put("lisi", user2);

        log.info("初始化测试用户数据完成: admin/admin123, zhangsan/123456, lisi/123456");
    }

    @Override
    public User login(String username, String password) {
        User user = USER_DB.get(username);
        if (user != null && user.getPassword().equals(password)) {
            log.info("用户登录成功: {}", username);
            // 返回用户信息但不包含密码
            User result = new User();
            result.setUsername(user.getUsername());
            result.setNickname(user.getNickname());
            result.setEmail(user.getEmail());
            result.setAge(user.getAge());
            return result;
        }
        log.warn("用户登录失败: {}", username);
        return null;
    }

    @Override
    public User findByUsername(String username) {
        User user = USER_DB.get(username);
        if (user != null) {
            User result = new User();
            result.setUsername(user.getUsername());
            result.setNickname(user.getNickname());
            result.setEmail(user.getEmail());
            result.setAge(user.getAge());
            return result;
        }
        return null;
    }

}