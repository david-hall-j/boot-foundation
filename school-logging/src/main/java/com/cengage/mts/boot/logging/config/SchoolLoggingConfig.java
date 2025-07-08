package com.cengage.mts.boot.logging.config;

import com.cengage.iam.spring.boot.logging.filter.RequestResponseLoggingFilter;
import com.cengage.mts.boot.logging.props.SchoolLoggingProps;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Configuration
@EnableConfigurationProperties(SchoolLoggingProps.class)
public class SchoolLoggingConfig {

    /**
     * For further customization by the consuming context
     */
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

}
