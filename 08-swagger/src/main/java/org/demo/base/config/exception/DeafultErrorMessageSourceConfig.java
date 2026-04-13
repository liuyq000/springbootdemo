package org.demo.base.config.exception;

import org.demo.base.config.i18n.ExceptionMessageSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.context.MessageSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.util.StringUtils;

import java.util.Locale;

/**
 * 配置错信息code
 */
@Configuration
public class DeafultErrorMessageSourceConfig {

    @Bean(name="properties")
    @ConfigurationProperties(
            prefix = "spring.messages"
    )
    public MessageSourceProperties messageSourceProperties() {
        return new MessageSourceProperties();
    }

    @Bean(name="messageSource")
    public ResourceBundleMessageSource resourceBundleMessageSource(@Qualifier("properties")MessageSourceProperties properties) {
        ResourceBundleMessageSource errorMessageSource = new ResourceBundleMessageSource();
        if (StringUtils.hasText(properties.getBasename())) {
            errorMessageSource.setBasenames(StringUtils.commaDelimitedListToStringArray(StringUtils.trimAllWhitespace(properties.getBasename())));
        }
        errorMessageSource.setDefaultEncoding("utf-8");
        return errorMessageSource;
    }

    @Bean
    @Autowired
    public ExceptionMessageSource exceptionMessageSource(@Qualifier("messageSource")MessageSource messageSource) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            locale = Locale.CHINESE;
        }
        ExceptionMessageSource exceptionMessageSource = new ExceptionMessageSource(messageSource,locale);
        return exceptionMessageSource;
    }

}
