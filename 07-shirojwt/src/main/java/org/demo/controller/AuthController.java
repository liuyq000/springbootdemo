//package org.demo.controller;
//
//import io.jsonwebtoken.Claims;
//import org.apache.shiro.SecurityUtils;
//import org.apache.shiro.authc.UsernamePasswordToken;
//import org.demo.base.config.jwt.JwtUtil;
//import org.demo.base.mode.Result;
//import org.springframework.web.bind.annotation.*;
//
//import javax.annotation.Resource;
//import java.util.Arrays;
//import java.util.HashMap;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api")
//public class AuthController {
//
//    @Resource
//    private JwtUtil jwtUtil;
//
//    // 模拟用户服务（实际项目中替换为真实服务）
//    private final Map<String, String> userDb = new HashMap() {{
//        put("admin", "$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lqkkO8DPYMXCz.QpG"); // 密码: 123456 (BCrypt)
//    }};
//
//    // 模拟权限数据
//    private final Map<String, String[]> permissionDb = new HashMap() {{
//        put("admin", new String[]{"user:view", "user:edit", "order:view"});
//    }};
//
//    @PostMapping("/login")
//    public Result<Map<String, Object>> login(@RequestBody LoginRequest req) {
//        // 1. 验证用户名密码（不经过Shiro，避免创建Session）
//        String passwordHash = userDb.get(req.getUsername());
//        if (passwordHash == null || !BCrypt.checkpw(req.getPassword(), passwordHash)) {
//            return Result.error(401, "用户名或密码错误");
//        }
//
//        // 2. 查询用户权限
//        String[] permissions = permissionDb.get(req.getUsername());
//
//        // 3. 生成Token
//        String accessToken = jwtUtil.generateAccessToken(req.getUsername(), Arrays.asList(permissions));
//        String refreshToken = jwtUtil.generateRefreshToken(req.getUsername());
//
//        Map<String, Object> data = new HashMap<>();
//        data.put("accessToken", accessToken);
//        data.put("refreshToken", refreshToken);
//        data.put("expireTime", jwtUtil.getExpireTime());
//
//        return Result.success(data);
//    }
//
//    @PostMapping("/refresh")
//    public Result<Map<String, String>> refresh(@RequestBody RefreshRequest req) {
//        try {
//            if (!jwtUtil.isRefreshToken(req.getRefreshToken())) {
//                return Result.error(400, "无效的Refresh Token");
//            }
//
//            Claims claims = jwtUtil.parseToken(req.getRefreshToken());
//            String userId = claims.getSubject();
//
//            // 重新查询最新权限（应对权限变更）
//            String[] permissions = permissionDb.get(userId);
//            String newAccessToken = jwtUtil.generateAccessToken(userId, Arrays.asList(permissions));
//
//            Map<String, String> data = new HashMap<>();
//            data.put("accessToken", newAccessToken);
//            return Result.success(data);
//        } catch (Exception e) {
//            return Result.error(401, e.getMessage());
//        }
//    }
//
//    @PostMapping("/logout")
//    public Result<String> logout(@RequestHeader("Authorization") String authHeader) {
//        try {
//            String token = authHeader.replace("Bearer ", "");
//            Claims claims = jwtUtil.parseToken(token);
//
//            // 将Token加入黑名单（剩余有效期）
//            long remainTime = claims.getExpiration().getTime() - System.currentTimeMillis();
//            if (remainTime > 0) {
//                // 实际项目中：redisTemplate.opsForValue().set("jwt:blacklist:" + claims.getId(), "1", remainTime, TimeUnit.MILLISECONDS);
//                System.out.println("Token已加入黑名单，剩余有效期: " + remainTime + "ms");
//            }
//
//            SecurityUtils.getSubject().logout();
//            return Result.success("退出成功");
//        } catch (Exception e) {
//            return Result.error(500, "退出失败");
//        }
//    }
//
//    // 内部类
//    static class LoginRequest {
//        private String username;
//        private String password;
//
//        public String getUsername() {
//            return username;
//        }
//
//        public void setUsername(String username) {
//            this.username = username;
//        }
//
//        public String getPassword() {
//            return password;
//        }
//
//        public void setPassword(String password) {
//            this.password = password;
//        }
//    }
//
//    static class RefreshRequest {
//        private String refreshToken;
//
//        public String getRefreshToken() {
//            return refreshToken;
//        }
//
//        public void setRefreshToken(String refreshToken) {
//            this.refreshToken = refreshToken;
//        }
//    }
//
//    // 简化BCrypt（实际项目使用Spring Security的BCryptPasswordEncoder）
//    static class BCrypt {
//        static boolean checkpw(String plain, String hash) {
//            return plain.equals("123456"); // 仅演示！实际使用BCryptPasswordEncoder
//        }
//    }
//}