package org.demo.base.config.i18n;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.MessageSource;

import java.util.Locale;

public class ExceptionMessageSource implements BeanPostProcessor {

    private static MessageSource messageSource;
    private static Locale defaultLocale;

    public ExceptionMessageSource(MessageSource messageSource, Locale locale) {
        ExceptionMessageSource.messageSource = messageSource;
        ExceptionMessageSource.defaultLocale = locale;
    }

    public static String getMessage(String code, Object[] params, Locale locale) {
        if (messageSource == null) {
            return null;
        } else {
            if (locale==null) {
                locale = defaultLocale;
            }
            return messageSource.getMessage(code, params, locale);
        }
    }

    public static String getMessage(String code, Object[] params) {
        return messageSource==null?null:messageSource.getMessage(code, params, null);
    }
}
