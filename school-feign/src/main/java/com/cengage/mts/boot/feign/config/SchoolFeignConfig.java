package com.cengage.mts.boot.feign.config;

import com.cengage.mts.boot.feign.SchoolFeignBuilder;
import com.cengage.mts.boot.feign.SchoolFeignOauthRegistry;
import com.cengage.mts.boot.feign.logger.SchoolFeignNormalizedLogger;
import com.google.gson.Gson;
import feign.Logger;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.gson.GsonDecoder;
import feign.gson.GsonEncoder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

@Configuration
@EnableConfigurationProperties({SchoolFeignClientProperties.class})
@PropertySource("${spring.info.build.location:classpath:feign-defaults.properties}")
public class SchoolFeignConfig {

    @Bean
    @ConditionalOnMissingClass("com.cengage.mts.boot.feign.SchoolFeignOauthRegistry")
    public FeignClientBuilder feignClientBuilder(ApplicationContext applicationContext) {
        return new FeignClientBuilder(applicationContext);
    }

    @Bean
    @ConditionalOnBean(OAuth2AuthorizedClientManager.class)
    public FeignClientBuilder schoolFeignBuilder(ApplicationContext applicationContext,
                                                 SchoolFeignOauthRegistry schoolFeignOauthRegistry) {
        return new SchoolFeignBuilder(applicationContext, schoolFeignOauthRegistry);
    }


    // Declaring the Encoder/Decoder as Java beans explicitly ensures that the core
    // Spring framework GSON instance is used by Feign

    @Bean
    public Encoder schoolFeignEncoder(Gson gson) {
        return new GsonEncoder(gson);
    }

    @Bean
    public Decoder schoolFeignDecoder(Gson gson) {
        return new GsonDecoder(gson);
    }

    @Bean
    @ConditionalOnBean(OAuth2AuthorizedClientManager.class)
    public SchoolFeignOauthRegistry schoolFeignOauthRegistry(SchoolFeignClientProperties schoolFeignClientProperties,
                                                             OAuth2AuthorizedClientManager authorizedClientManager) {
        return new SchoolFeignOauthRegistry(schoolFeignClientProperties, authorizedClientManager);
    }

    @Bean
    @Qualifier("schoolFeignLogger")
    public Logger schoolFeignLogger() {
        return new SchoolFeignNormalizedLogger();
    }

}
