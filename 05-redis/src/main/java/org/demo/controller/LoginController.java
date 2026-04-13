package org.demo.controller;

import lombok.extern.slf4j.Slf4j;
import org.demo.model.User;
import org.demo.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api")
public class LoginController {
    
    @Autowired
    private UserService userService;
    
    /**
     * 登录接口
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username, 
                                      @RequestParam String password,
                                      HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        // 验证用户名密码
        User user = userService.login(username, password);
        
        if (user != null) {
            // 登录成功，将用户信息存入 Session
            session.setAttribute("user", user);
            session.setAttribute("username", username);
            session.setAttribute("loginTime", System.currentTimeMillis());
            
            result.put("code", 200);
            result.put("message", "登录成功");
            result.put("username", username);
            result.put("nickname", user.getNickname());
            result.put("sessionId", session.getId());
            
            log.info("用户 {} 登录成功，Session ID: {}", username, session.getId());
        } else {
            result.put("code", 401);
            result.put("message", "用户名或密码错误");
            log.warn("用户 {} 登录失败", username);
        }
        
        return result;
    }
    
    /**
     * 登出接口
     */
    @PostMapping("/logout")
    public Map<String, Object> logout(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        String username = (String) session.getAttribute("username");
        if (username != null) {
            log.info("用户 {} 退出登录", username);
        }
        
        // 清除 Session
        session.invalidate();
        
        result.put("code", 200);
        result.put("message", "退出成功");
        return result;
    }
    
    /**
     * 获取当前登录用户信息
     */
    @GetMapping("/user/info")
    public Map<String, Object> getUserInfo(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        User user = (User) session.getAttribute("user");
        
        if (user != null) {
            result.put("code", 200);
            result.put("loggedIn", true);
            result.put("username", user.getUsername());
            result.put("nickname", user.getNickname());
            result.put("email", user.getEmail());
            result.put("age", user.getAge());
            result.put("sessionId", session.getId());
            result.put("loginTime", session.getAttribute("loginTime"));
            
            log.debug("获取用户信息成功: {}", user.getUsername());
        } else {
            result.put("code", 401);
            result.put("loggedIn", false);
            result.put("message", "未登录或会话已过期");
        }
        
        return result;
    }
    
    /**
     * 检查登录状态
     */
    @GetMapping("/check")
    public Map<String, Object> checkLogin(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        User user = (User) session.getAttribute("user");
        boolean isLoggedIn = user != null;
        
        result.put("code", 200);
        result.put("loggedIn", isLoggedIn);
        result.put("sessionId", session.getId());
        result.put("sessionCreateTime", session.getCreationTime());
        result.put("sessionLastAccessTime", session.getLastAccessedTime());
        
        if (isLoggedIn) {
            result.put("username", user.getUsername());
            result.put("nickname", user.getNickname());
        }
        
        return result;
    }
    
    /**
     * 测试接口 - 需要登录才能访问
     */
    @GetMapping("/user/dashboard")
    public Map<String, Object> dashboard(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            result.put("code", 401);
            result.put("message", "请先登录");
            return result;
        }
        
        result.put("code", 200);
        result.put("message", "欢迎访问用户面板");
        result.put("username", user.getUsername());
        result.put("nickname", user.getNickname());
        result.put("welcome", "您好，" + user.getNickname() + "！欢迎回来。");
        result.put("timestamp", System.currentTimeMillis());
        
        return result;
    }
    
    /**
     * 获取 Session 信息（用于调试）
     */
    @GetMapping("/session/info")
    public Map<String, Object> getSessionInfo(HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        
        result.put("sessionId", session.getId());
        result.put("creationTime", session.getCreationTime());
        result.put("lastAccessedTime", session.getLastAccessedTime());
        result.put("maxInactiveInterval", session.getMaxInactiveInterval());
        result.put("isNew", session.isNew());
        
        // 获取所有 Session 属性
        Map<String, Object> attributes = new HashMap<>();
        java.util.Enumeration<String> attributeNames = session.getAttributeNames();
        while (attributeNames.hasMoreElements()) {
            String name = attributeNames.nextElement();
            attributes.put(name, session.getAttribute(name));
        }
        result.put("attributes", attributes);
        
        return result;
    }
}