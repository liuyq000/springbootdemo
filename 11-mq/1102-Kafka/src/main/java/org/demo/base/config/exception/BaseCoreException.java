package org.demo.base.config.exception;

import org.demo.base.config.i18n.ExceptionMessageSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 自定义异常
 */
public class BaseCoreException extends RuntimeException {

    private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
    private static final long serialVersionUID = -4444333221058047285L;

    private final String code;
    private final Object[] params;

    public BaseCoreException(String code, Object... params) {
        this.code = code;
        this.params = params;
    }

    public BaseCoreException(String code, Throwable cause , Object... params) {
        super(cause);
        this.code = code;
        this.params = params;
    }

    public String getMessage() {
        try {
            String message = ExceptionMessageSource.getMessage(this.code, this.params);
            if (message == null) {
                message = this.getDefaultMessage();
            }
            return message;
        } catch (Exception ex) {
            String err = "查询编码为" + this.code + "对应信息失败";
            return err;
        }
    }

    protected String getDefaultMessage() {
        return super.getMessage();
    }

    public Throwable getRootCase() {
        Throwable rootCause = null;
        for (Throwable cause = this.getCause(); cause != null && cause != rootCause; cause = cause.getCause()) {
            rootCause = cause;
        }

        return rootCause;
    }



    public String getCode() {
        return code;
    }


    public Object[] getParams() {
        return params;
    }
}
