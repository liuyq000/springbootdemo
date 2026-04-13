package org.demo.base.config.shiro;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.*;
import org.apache.shiro.web.util.WebUtils;
import org.demo.base.config.exception.BaseCoreException;
import org.demo.base.mode.ResponseBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.annotation.PostConstruct;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtUtil {


    @PostConstruct
    public void test() {
        System.out.println("secret = " + secret);
        System.out.println("expireTime = " + expireTime);
        System.out.println("refreshExpireTime = " + refreshExpireTime);
    }

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expire-time}")
    private long expireTime;

    @Value("${jwt.refresh-expire-time}")
    private long refreshExpireTime;

    private static final String TOKEN_PREFIX = "Bearer ";

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public long getExpireTime() {
        return expireTime;
    }

    public void setExpireTime(long expireTime) {
        this.expireTime = expireTime;
    }

    public long getRefreshExpireTime() {
        return refreshExpireTime;
    }

    public void setRefreshExpireTime(long refreshExpireTime) {
        this.refreshExpireTime = refreshExpireTime;
    }

    // 生成Access Token
    public String generateAccessToken(String userId) {
        return Jwts.builder()
                .setSubject(userId)
                .claim("type", "access")
                .claim("jti", UUID.randomUUID().toString()) // 唯一ID，用于黑名单
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expireTime))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 生成Refresh Token
    public String generateRefreshToken(String userId) {
        return Jwts.builder()
                .setSubject(userId)
                .claim("type", "refresh")
                .claim("jti", UUID.randomUUID().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + refreshExpireTime))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // 验证并解析Token
    public Claims parseToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(getKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (ExpiredJwtException e) {
            throw new BaseCoreException("Token已过期");
        } catch (UnsupportedJwtException | MalformedJwtException | IllegalArgumentException e) {
            throw new BaseCoreException("无效的Token");
        } catch (Exception ex) {
            throw new BaseCoreException("无效的Token");
        }
    }

    // 判断是否为Refresh Token
    public boolean isRefreshToken(String token) {
        Claims claims = parseToken(token);
        return "refresh".equals(claims.get("type"));
    }

    // 获取密钥（避免每次创建）
    private SecretKey getKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        return new SecretKeySpec(keyBytes, 0, keyBytes.length, "HmacSHA256");
    }

    // 从Header提取Token
    protected String getTokenFromrequest(ServletRequest request) {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        String authHeader = httpRequest.getHeader("Authorization");
        if (StringUtils.hasText(authHeader) && authHeader.startsWith(TOKEN_PREFIX)) {
            return authHeader.substring(TOKEN_PREFIX.length());
        }
        return null;
    }


    private final ObjectMapper objectMapper = new ObjectMapper();
    // 返回JSON响应
    protected void sendResponse(ServletResponse response, int status, String msg) throws IOException {
        HttpServletResponse httpResponse = WebUtils.toHttp(response);
        httpResponse.setStatus(status);
        httpResponse.setContentType("application/json;charset=utf-8");
        ResponseBean result = new ResponseBean(status, msg, null);
        httpResponse.getWriter().write(objectMapper.writeValueAsString(result));
    }



}


