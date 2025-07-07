package com.cengage.mts.boot.config;

import com.cengage.iam.spring.boot.logging.filter.Constants;
import com.cengage.mts.boot.actuator.config.SchoolActuatorAutoConfig;
import com.cengage.mts.boot.exception.config.SchoolExceptionConfig;
import com.cengage.mts.boot.feign.config.SchoolFeignConfig;
import com.cengage.mts.boot.logging.config.SchoolLoggingConfig;
import com.cengage.mts.boot.web.TraceIdResponseInterceptor;
import org.slf4j.MDC;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.DispatcherServlet;

import java.util.function.Supplier;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@ConditionalOnClass(DispatcherServlet.class) // Key component of Spring MVC
// This is specifically needed for the ErrorConfiguration
//@AutoConfigureBefore(ErrorMvcAutoConfiguration.class)
@Import({SchoolExceptionConfig.class, SchoolLoggingConfig.class, SchoolFeignConfig.class, SchoolActuatorAutoConfig.class})
public class SchoolWebStarterAutoConfiguration {

    @Bean
    public Supplier<String> traceIdSupplier() {
        // Relies on MDC from IAM Logging lib
        return () -> MDC.get(Constants.X_B3_TRACE_ID);
    }

    //@RestControllerAdvice
    //public static class SchoolExceptionHandlerAdvice extends SchoolExceptionHandler {
    //
    //    public SchoolExceptionHandlerAdvice(Supplier<String> traceIdSupplier) {
    //        super(traceIdSupplier, true);
    //    }
    //
    //}

    @RestControllerAdvice
    public static class TraceIdAdvice extends TraceIdResponseInterceptor {

    }

}
