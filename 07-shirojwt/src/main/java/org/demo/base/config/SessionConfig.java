package org.demo.base.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;
import org.springframework.session.web.http.CookieSerializer;
import org.springframework.session.web.http.DefaultCookieSerializer;

@Configuration
@EnableRedisHttpSession(maxInactiveIntervalInSeconds = 86400*30)
public class SessionConfig {


    /**
     * 配置 Spring Session 使用 JSON 序列化
     */
    @Bean
    @Primary
    public RedisSerializer<Object> springSessionDefaultRedisSerializer() {
        return new GenericJackson2JsonRedisSerializer();
    }

//    /**
//     * 配置 Cookie
//     */
//    @Bean
//    public CookieSerializer cookieSerializer() {
//        DefaultCookieSerializer serializer = new DefaultCookieSerializer();
//        serializer.setCookieName("SESSIONID");
//        serializer.setCookiePath("/");
//        serializer.setUseHttpOnlyCookie(true);
//        serializer.setUseSecureCookie(false);
//        serializer.setCookieMaxAge(1800);
//        serializer.setSameSite("Lax");
//        return serializer;
//    }

}