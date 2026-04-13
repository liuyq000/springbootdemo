package org.demo.base.config.shiro;

import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.web.filter.authc.AuthenticatingFilter;
import org.springframework.http.HttpStatus;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;


public class JwtFilter extends AuthenticatingFilter {

    private final JwtUtil jwtUtil;

    public JwtFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }
    
    // 重写createToken，从请求中提取Token
    @Override
    protected AuthenticationToken createToken(ServletRequest request, ServletResponse response) {
        String token = jwtUtil.getTokenFromrequest(request);
        if (StringUtils.hasText(token)) {
            return new JwtToken(token);
        }
        return null;
    }
    
    // 重写onAccessDenied，处理认证失败和Token缺失
    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        
        // OPTIONS请求直接放行（CORS预检）
        if (httpRequest.getMethod().equals(RequestMethod.OPTIONS.name())) {
            return true;
        }
        
        // 创建Token
        AuthenticationToken token = createToken(request, response);
        if (token == null) {
            // 没有Token，返回401
            jwtUtil.sendResponse(response, HttpStatus.UNAUTHORIZED.value(), "Token缺失");
            return false;
        }
        
        try {
            // 执行登录（会调用Realm的doGetAuthenticationInfo）
            Subject subject = getSubject(request, response);
            subject.login(token);
            return onLoginSuccess(token, subject, request, response);
        } catch (AuthenticationException e) {
            return onLoginFailure(token, e, request, response);
        }
    }

    // 重写onLoginFailure，返回401
    @Override
    protected boolean onLoginFailure(AuthenticationToken token, AuthenticationException e
            , ServletRequest request, ServletResponse response) {
        try {
            jwtUtil.sendResponse(response, HttpStatus.UNAUTHORIZED.value(), e.getMessage() != null ? e.getMessage() : "认证失败");
        } catch (Exception e1) {
            return false;
        }
        return false;
    }

    // 重写onLoginSuccess，可选：记录日志等
    @Override
    protected boolean onLoginSuccess(AuthenticationToken token, Subject subject, ServletRequest request, ServletResponse response) throws Exception {
        // 登录成功，可以在这里做些事情，比如记录日志
        return true; // 继续请求
    }
    

    

}