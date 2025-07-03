package com.cengage.mts.boot.config;

import com.cengage.iam.spring.boot.logging.filter.RequestResponseLoggingFilter;
import com.cengage.mts.boot.props.SchoolLoggingProps;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

/**
 * Registration of the IAM Request/Response logging filter.
 */
@Configuration
public class LoggingConfig {

    @Bean
    public RequestResponseLoggingFilter.RequestResponseLoggingFilterBuilder defaultSchoolLogFilterBuilder(@Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping requestMappingHandlerMapping) {
        return RequestResponseLoggingFilter.builder()
                .handlerMapping(requestMappingHandlerMapping)
                .excludedPath("/actuator/**");
    }

    @Bean
    public RequestResponseLoggingFilter requestResponseLoggingFilter(
            @Qualifier("defaultSchoolLogFilterBuilder") RequestResponseLoggingFilter.RequestResponseLoggingFilterBuilder baseBuilder) {
        return baseBuilder.build();
    }

    @Bean
    public SchoolLoggingProps schoolLoggingProps() {
        return new SchoolLoggingProps();
    }

}
