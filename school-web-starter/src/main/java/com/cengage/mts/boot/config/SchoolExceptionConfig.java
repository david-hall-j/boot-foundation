package com.cengage.mts.boot.config;

import com.cengage.mts.boot.exception.web.SchoolExceptionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.function.Supplier;

@Configuration
public class SchoolExceptionConfig {

    // This will get Auto-registered by Spring Boot
    @RestControllerAdvice
    public static class SchoolExceptionHandlerAdvice extends SchoolExceptionHandler {

        public SchoolExceptionHandlerAdvice(Supplier<String> traceIdSupplier) {
            super(traceIdSupplier, true);
        }

    }

}
