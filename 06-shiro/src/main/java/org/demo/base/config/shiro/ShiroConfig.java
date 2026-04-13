package org.demo.base.config.shiro;

import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.spring.web.config.DefaultShiroFilterChainDefinition;
import org.apache.shiro.web.mgt.CookieRememberMeManager;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.apache.shiro.web.servlet.SimpleCookie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ShiroConfig {

    @Autowired
    private MyRealm myRealm;

    @Bean("securityManager")
    public DefaultWebSecurityManager defaultWebSecurityManager() {
        DefaultWebSecurityManager defaultWebSecurityManager = new DefaultWebSecurityManager();

        HashedCredentialsMatcher matcher = getHashedCredentialsMatcher();
        myRealm.setCredentialsMatcher(matcher);
        // 使用自己的realm
        defaultWebSecurityManager.setRealm(myRealm);
        // 4.5 设置 rememberMe
        defaultWebSecurityManager.setRememberMeManager(rememberMeManager());
        return defaultWebSecurityManager;
    }



    @Bean
    public DefaultShiroFilterChainDefinition shiroFilterChainDefinition() {
        DefaultShiroFilterChainDefinition shiroFilterChainDefinition = new DefaultShiroFilterChainDefinition();
        // 1公开路径（最先配置） 设置不认证可以访问的资源
        shiroFilterChainDefinition.addPathDefinition("/static/**", "anon");
        shiroFilterChainDefinition.addPathDefinition("/login", "anon");
        shiroFilterChainDefinition.addPathDefinition("/sublogin", "anon");
        // 配置登出过滤器
        shiroFilterChainDefinition.addPathDefinition("/logout", "logout");

        // 2【核心】需要 RememberMe 的业务路径（用 user

        // 3真正需要主动登录的敏感路径（用 authc）


        // 设置需要进行登录认证的拦截范围
        shiroFilterChainDefinition.addPathDefinition("/**", "authc");
        /**
         * 添加存在用户的过滤器（rememberMe）
         * // 当需要必须登录状态才可以执行的操作时 添加代码 如果是 RememberMe 状态，要求重新认证
         *     if (subject.isRemembered()) {
         *         throw new AuthenticationException("支付需重新验证身份，请输入密码");
         *     }
         */
        shiroFilterChainDefinition.addPathDefinition("/**", "user");

        return shiroFilterChainDefinition;
    }


    private HashedCredentialsMatcher getHashedCredentialsMatcher() {
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        matcher.setHashAlgorithmName("MD5");
        matcher.setHashIterations(3);
        return matcher;
    }


    /**
     * 创建 Shiro 的 cookie 管理对象
     *
     * @return {@link CookieRememberMeManager}
     */
    public CookieRememberMeManager rememberMeManager() {
        CookieRememberMeManager cookieRememberMeManager = new
                CookieRememberMeManager();
        cookieRememberMeManager.setCookie(rememberMeCookie());

        //该秘钥需要放在配置文件中 并且最好隔段时间更换
        cookieRememberMeManager.setCipherKey("1234567890987654".getBytes());
        return cookieRememberMeManager;
    }

    /**
     * cookie 属性设置
     *
     * @return {@link SimpleCookie}
     */
    public SimpleCookie rememberMeCookie() {
        SimpleCookie cookie = new SimpleCookie("rememberMe");
        // 设置跨域
        // cookie.setDomain(domain);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(30 * 24 * 60 * 60);
        return cookie;
    }
}
