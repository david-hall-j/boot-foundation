package com.cengage.mts.boot.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Import({LoggingConfig.class, ExceptionConfig.class, TraceIdConfig.class})
public class SchoolWebStarterAutoConfiguration {

}
