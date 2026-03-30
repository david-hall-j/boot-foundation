package com.cengage.mts.boot.feign.config;

import com.cengage.mts.boot.feign.SchoolFeignBuilder;
import com.cengage.mts.boot.feign.SchoolFeignOauthRegistry;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

@Configuration
@ConditionalOnClass(OAuth2AuthorizedClientManager.class)
public class SchoolFeignOauth2Config {

    @Bean
    @ConditionalOnBean(OAuth2AuthorizedClientManager.class)
    SchoolFeignOauthRegistry schoolFeignOauthRegistry(SchoolFeignClientProperties schoolFeignClientProperties,
                                                      OAuth2AuthorizedClientManager authorizedClientManager) {
        return new SchoolFeignOauthRegistry(schoolFeignClientProperties, authorizedClientManager);
    }

    @Bean
    @ConditionalOnBean(OAuth2AuthorizedClientManager.class)
    FeignClientBuilder schoolFeignBuilder(ApplicationContext applicationContext,
                                          SchoolFeignOauthRegistry schoolFeignOauthRegistry) {
        return new SchoolFeignBuilder(applicationContext, schoolFeignOauthRegistry);
    }

}
