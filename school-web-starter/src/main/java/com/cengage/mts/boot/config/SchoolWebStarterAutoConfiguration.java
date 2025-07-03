package com.cengage.mts.boot.config;

import com.cengage.mts.boot.logging.config.SchoolLoggingConfig;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Import;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Import({SchoolLoggingConfig.class, SchoolExceptionConfig.class, SchoolTraceIdConfig.class})
public class SchoolWebStarterAutoConfiguration {

}
