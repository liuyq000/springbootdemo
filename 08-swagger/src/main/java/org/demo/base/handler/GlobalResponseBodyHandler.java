package org.demo.base.handler;

import org.demo.base.mode.ResponseBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.util.TreeMap;


/**
 * 全局响应结果（ResponseBody）处理器
 * 会选择自动将 Controller 返回结果包上 {@link ResponseBean}，
 * 原因是，GlobalResponseBodyHandler 本质上是 AOP，改变 Controller 返回的数据结构 前端解析时会剥去这层包装
 * 目前，GlobalResponseBodyHandler 的主要作用是，记录 Controller 的返回结果，
 * 方便 {@link } 记录访问日志
 */
@ControllerAdvice
public class GlobalResponseBodyHandler implements ResponseBodyAdvice {
    private static final Logger LOGGER = LoggerFactory.getLogger(GlobalResponseBodyHandler.class);

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        String className = returnType.getMethod().getDeclaringClass().getName();
        if (equals2("org.demo.base.config.exception.GlobalExceptionHandler", className)) {
            return false;
        }
        LOGGER.info("GlobalResponseBodyHandler---supports---{}",className);
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType,
                                  ServerHttpRequest request, ServerHttpResponse response) {
        // 记录 Controller 结果  当定义controller返回结果是string时 也要将返回结果包装到结果类 如：ResString
        LOGGER.info("GlobalResponseBodyHandler-----beforeBodyWrite--记录请求与返回参数了返回：{}",body);

        String path = request.getURI().getPath();
        if (path.contains("/v3/api-docs") || path.contains("/swagger-ui")) {
            return body;
        }

        if (body instanceof ResponseBean || body instanceof String) {
            return body;
        }
        ResponseBean success = ResponseBean.success(body);
        return success;
    }



    static boolean equals2(final CharSequence cs1, final CharSequence cs2) {
        if (cs1 == cs2) {
            return true;
        }
        if (cs1 == null || cs2 == null) {
            return false;
        }
        if (cs1.length() != cs2.length()) {
            return false;
        }
        if (cs1 instanceof String && cs2 instanceof String) {
            return cs1.equals(cs2);
        }
        // Step-wise comparison
        final int length = cs1.length();
        for (int i = 0; i < length; i++) {
            if (cs1.charAt(i) != cs2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

}
