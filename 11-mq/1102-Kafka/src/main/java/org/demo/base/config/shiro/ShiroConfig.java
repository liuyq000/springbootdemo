package org.demo.base.config.shiro;

import org.apache.shiro.mgt.DefaultSessionStorageEvaluator;
import org.apache.shiro.mgt.DefaultSubjectDAO;
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.aop.framework.autoproxy.DefaultAdvisorAutoProxyCreator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class ShiroConfig {
    
    @Resource
    private JwtUtil jwtUtil;
    
    @Resource
    private JwtRealm jwtRealm;
    
    // 1. 配置 SecurityManager（关键：禁用Session）
    @Bean
    public DefaultWebSecurityManager securityManager() {
        DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
        securityManager.setRealm(jwtRealm);
        
        // 🔑 核心：禁用Shiro Session（实现无状态）
        DefaultSubjectDAO subjectDAO = new DefaultSubjectDAO();
        DefaultSessionStorageEvaluator evaluator = new DefaultSessionStorageEvaluator();
        evaluator.setSessionStorageEnabled(false); // 禁用Session存储
        subjectDAO.setSessionStorageEvaluator(evaluator);
        securityManager.setSubjectDAO(subjectDAO);
        
        return securityManager;
    }


    // 2. 配置 Shiro Filter
    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean() {
        ShiroFilterFactoryBean factoryBean = new ShiroFilterFactoryBean();
        factoryBean.setSecurityManager(securityManager());
        
        // 注册自定义JwtFilter
        Map<String, javax.servlet.Filter> filters = new LinkedHashMap<>();
        filters.put("jwt", new JwtFilter(jwtUtil));
        factoryBean.setFilters(filters);
        
        // 配置过滤器链（顺序至关重要！）
        Map<String, String> chainDefinition = new LinkedHashMap<>();
        // 1公开路径（最先配置） 设置不认证可以访问的资源
        chainDefinition.put("/login", "anon");          // 登录接口匿名
        chainDefinition.put("/sublogin", "anon");          // 登录接口匿名
        chainDefinition.put("/refresh", "anon");        // 刷新Token接口
        // 配置登出过滤器
        chainDefinition.put("/logout", "anon");         // 退出接口
        chainDefinition.put("/static/**", "anon");      // 静态资源
        chainDefinition.put("/swagger-ui/**", "anon");  // Swagger文档
        chainDefinition.put("/v3/**", "anon");  // Swagger文档
        // 设置需要进行登录认证的拦截范围
//        chainDefinition.put("/**", "jwt");              // 其他所有请求需JWT认证
        chainDefinition.put("/**", "anon");              // 其他所有请求需JWT认证

        factoryBean.setFilterChainDefinitionMap(chainDefinition);
        return factoryBean;
    }

    // 3. 启用Shiro注解（@RequiresPermissions等）
    @Bean
    public AuthorizationAttributeSourceAdvisor authorizationAttributeSourceAdvisor() {
        AuthorizationAttributeSourceAdvisor advisor = new AuthorizationAttributeSourceAdvisor();
        advisor.setSecurityManager(securityManager());
        return advisor;
    }

    // 4. 解决Shiro注解与AOP冲突
    @Bean
    public static DefaultAdvisorAutoProxyCreator getDefaultAdvisorAutoProxyCreator() {
        DefaultAdvisorAutoProxyCreator creator = new DefaultAdvisorAutoProxyCreator();
        creator.setProxyTargetClass(true);
        return creator;
    }


}