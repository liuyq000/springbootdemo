package org.demo.base.config.jwt;

import org.demo.model.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
public class TokenService {
    
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;
    
    private static final String TOKEN_PREFIX = "user:token:";
    private static final String USER_DEVICE_PREFIX = "user:device:";
    private static final long TOKEN_EXPIRE_TIME = 30; // 30分钟
    
    /**
     * 存储用户 Token（支持多设备）
     * @param sysUser 用户信息
     * @param accessToken Token
     * @param deviceId 设备标识（可选）
     */
    public void saveUserToken(SysUser sysUser, String accessToken, String deviceId) {
        // 方式1：使用用户ID作为key（单设备登录）
        String singleKey = TOKEN_PREFIX + sysUser.getUserId();
        redisTemplate.opsForValue().set(singleKey, accessToken, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
        
        // 方式2：使用用户ID+设备ID作为key（多设备登录）
        if (deviceId != null && !deviceId.isEmpty()) {
            String multiKey = TOKEN_PREFIX + sysUser.getUserId() + ":" + deviceId;
            redisTemplate.opsForValue().set(multiKey, accessToken, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
            
            // 记录用户的设备列表
            String deviceListKey = USER_DEVICE_PREFIX + sysUser.getUserId();
            redisTemplate.opsForSet().add(deviceListKey, deviceId);
            redisTemplate.expire(deviceListKey, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
        }
    }
    
    /**
     * 获取用户 Token（单设备）
     */
    public String getUserToken(Long userId) {
        String key = TOKEN_PREFIX + userId;
        return (String) redisTemplate.opsForValue().get(key);
    }
    
    /**
     * 获取用户指定设备的 Token
     */
    public String getUserToken(Long userId, String deviceId) {
        String key = TOKEN_PREFIX + userId + ":" + deviceId;
        return (String) redisTemplate.opsForValue().get(key);
    }
    
    /**
     * 获取用户所有设备的 Token
     */
    public Set<Object> getAllUserTokens(Long userId) {
        String deviceListKey = USER_DEVICE_PREFIX + userId;
        Set<Object> deviceIds = redisTemplate.opsForSet().members(deviceListKey);
        return deviceIds;
    }
    
    /**
     * 删除用户所有 Token（强制下线）
     */
    public void deleteAllUserTokens(Long userId) {
        // 删除单设备 Token
        String singleKey = TOKEN_PREFIX + userId;
        redisTemplate.delete(singleKey);
        
        // 删除多设备 Token
        String deviceListKey = USER_DEVICE_PREFIX + userId;
        Set<Object> deviceIds = redisTemplate.opsForSet().members(deviceListKey);
        
        if (deviceIds != null && !deviceIds.isEmpty()) {
            for (Object deviceId : deviceIds) {
                String multiKey = TOKEN_PREFIX + userId + ":" + deviceId;
                redisTemplate.delete(multiKey);
            }
        }
        
        // 删除设备列表
        redisTemplate.delete(deviceListKey);
    }
    
    /**
     * 删除用户指定设备的 Token
     */
    public void deleteUserToken(Long userId, String deviceId) {
        String key = TOKEN_PREFIX + userId + ":" + deviceId;
        redisTemplate.delete(key);
        
        // 从设备列表中移除
        String deviceListKey = USER_DEVICE_PREFIX + userId;
        redisTemplate.opsForSet().remove(deviceListKey, deviceId);
    }
    
    /**
     * 刷新 Token 过期时间
     */
    public void refreshToken(Long userId) {
        String key = TOKEN_PREFIX + userId;
        redisTemplate.expire(key, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
    }
    
    /**
     * 刷新指定设备 Token 过期时间
     */
    public void refreshToken(Long userId, String deviceId) {
        String key = TOKEN_PREFIX + userId + ":" + deviceId;
        redisTemplate.expire(key, TOKEN_EXPIRE_TIME, TimeUnit.MINUTES);
    }
    
    /**
     * 验证 Token
     */
    public boolean validateToken(Long userId, String token) {
        String storedToken = getUserToken(userId);
        return token != null && token.equals(storedToken);
    }
    
    /**
     * 验证指定设备 Token
     */
    public boolean validateToken(Long userId, String deviceId, String token) {
        String storedToken = getUserToken(userId, deviceId);
        return token != null && token.equals(storedToken);
    }
}