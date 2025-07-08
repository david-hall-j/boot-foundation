package com.cengage.mts.boot.exception.config;

import com.cengage.mts.boot.exception.web.SchoolExceptionHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Supplier;

@Slf4j
@Configuration
@EnableConfigurationProperties({SchoolExceptionProps.class})
public class SchoolExceptionConfig {

    @Bean
    @ConditionalOnProperty(value = "school.boot.exception.handler.enabled", matchIfMissing = true)
    public SchoolExceptionHandler schoolExceptionHandler(Supplier<String> traceIdSupplier, SchoolExceptionProps schoolExceptionProps) {
        return new SchoolExceptionHandler(traceIdSupplier, schoolExceptionProps);
    }

}

