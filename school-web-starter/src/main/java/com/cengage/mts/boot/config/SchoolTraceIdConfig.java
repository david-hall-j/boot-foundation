package com.cengage.mts.boot.config;

import com.cengage.iam.spring.boot.logging.filter.Constants;
import com.cengage.mts.boot.web.TraceIdResponseInterceptor;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.function.Supplier;

@Configuration
public class SchoolTraceIdConfig {

    @Bean
    public Supplier<String> traceIdSupplier() {
        // Relies on MDC from IAM Logging lib
        return () -> MDC.get(Constants.X_B3_TRACE_ID);
    }

    @RestControllerAdvice
    public static class TraceIdAdvice extends TraceIdResponseInterceptor {

    }
}
