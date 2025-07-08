package com.cengage.mts.boot.logging.config;

import com.cengage.iam.spring.boot.logging.filter.RequestResponseLoggingFilter;
import com.cengage.mts.boot.logging.spi.SchoolRequestMdcValueProvider;
import com.cengage.mts.boot.logging.spi.SchoolResponseMdcValueProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.List;

@Configuration
@EnableConfigurationProperties(SchoolLoggingProps.class)
public class SchoolLoggingConfig {

    /**
     * For further customization by the consuming context
     */
    @Bean
    public RequestResponseLoggingFilter.RequestResponseLoggingFilterBuilder defaultSchoolLogFilterBuilder(
            @Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping requestMappingHandlerMapping,
            SchoolRequestMdcValueProvider schoolRequestMdcValueProvider,
            SchoolResponseMdcValueProvider schoolResponseMdcValueProvider) {
        return RequestResponseLoggingFilter.builder()
                .handlerMapping(requestMappingHandlerMapping)
                .requestMdcProviders(List.of(schoolRequestMdcValueProvider))
                .responseMdcProviders(List.of(schoolResponseMdcValueProvider))
                .excludedPath("/actuator/**");
    }

    @Bean
    public SchoolRequestMdcValueProvider schoolRequestMdcValueProvider() {
        return new SchoolRequestMdcValueProvider();
    }

    @Bean
    public SchoolResponseMdcValueProvider schoolResponseMdcValueProvider() {
        return new SchoolResponseMdcValueProvider();
    }

    @Bean
    public RequestResponseLoggingFilter requestResponseLoggingFilter(
            @Qualifier("defaultSchoolLogFilterBuilder") RequestResponseLoggingFilter.RequestResponseLoggingFilterBuilder baseBuilder) {
        return baseBuilder.build();
    }

}
