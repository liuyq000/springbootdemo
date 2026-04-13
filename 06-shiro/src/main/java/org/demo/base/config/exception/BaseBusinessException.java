package org.demo.base.config.exception;

/**
 *扩展其他业务模块 可以继承该类
 */
public class BaseBusinessException extends BaseCoreException {

    private static final long serialVersionUID = -4444333221058047285L;

    public BaseBusinessException(String code, Object... params) {
        super(code, params);
    }

    public BaseBusinessException(String code, Throwable cause, Object... params) {
        super(code, cause, params);
    }
}
