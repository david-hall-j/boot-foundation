package com.cengage.mts.boot.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

//@AutoConfiguration(before = {SecurityAutoConfiguration.class})
@AutoConfiguration
//@ConditionalOnClass({TokenUtils.class})
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
@Import({LoggingConfig.class, ExceptionConfig.class, TraceIdConfig.class})
public class SchoolWebStarterAutoConfiguration {

    @Bean
    public String myBean() {
        // This is just a placeholder bean to demonstrate the configuration
        return "This is a placeholder bean for SchoolWebStarterAutoConfiguration";
    }

}
