package com.cengage.mts.boot.validation;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SchoolValidationProperties.class)
public class SchoolValidationConfig {
    @Bean
    ValidationExceptionHandler validationExceptionHandler(SchoolValidationProperties properties) {
        return new ValidationExceptionHandler(properties);
    }
}
