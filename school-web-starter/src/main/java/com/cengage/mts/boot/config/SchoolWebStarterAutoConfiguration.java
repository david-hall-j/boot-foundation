package com.cengage.mts.boot.config;

import com.cengage.iam.spring.boot.logging.filter.Constants;
import com.cengage.mts.boot.actuator.config.SchoolActuatorConfig;
import com.cengage.mts.boot.exception.web.SchoolExceptionHandler;
import com.cengage.mts.boot.feign.config.SchoolFeignConfig;
import com.cengage.mts.boot.logging.config.SchoolLoggingConfig;
import com.cengage.mts.boot.web.TraceIdResponseInterceptor;
import org.slf4j.MDC;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.function.Supplier;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Import({SchoolLoggingConfig.class, SchoolFeignConfig.class, SchoolActuatorConfig.class})
public class SchoolWebStarterAutoConfiguration {

    @Bean
    public Supplier<String> traceIdSupplier() {
        // Relies on MDC from IAM Logging lib
        return () -> MDC.get(Constants.X_B3_TRACE_ID);
    }

    @RestControllerAdvice
    public static class SchoolExceptionHandlerAdvice extends SchoolExceptionHandler {

        public SchoolExceptionHandlerAdvice(Supplier<String> traceIdSupplier) {
            super(traceIdSupplier, true);
        }

    }

    @RestControllerAdvice
    public static class TraceIdAdvice extends TraceIdResponseInterceptor {

    }

}
