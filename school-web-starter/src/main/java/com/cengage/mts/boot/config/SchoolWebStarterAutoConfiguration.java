package com.cengage.mts.boot.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;

@AutoConfiguration
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
//@Import({SchoolLoggingConfig.class, SchoolExceptionConfig.class, SchoolTraceIdConfig.class})
//@Import({SchoolExceptionConfig.class, SchoolTraceIdConfig.class})
public class SchoolWebStarterAutoConfiguration {

}
