package com.cengage.mts.boot.feign.config;

import com.cengage.mts.boot.feign.logger.SchoolFeignNormalizedLogger;
import feign.Logger;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("${spring.info.build.location:classpath:feign-defaults.properties}")
public class SchoolFeignConfig {

    @Bean
    public FeignClientBuilder feignClientBuilder(ApplicationContext applicationContext) {
        return new FeignClientBuilder(applicationContext);
    }

    @Bean
    @Qualifier("schoolFeignLogger")
    public Logger schoolFeignLogger() {
        return new SchoolFeignNormalizedLogger();
    }

}
