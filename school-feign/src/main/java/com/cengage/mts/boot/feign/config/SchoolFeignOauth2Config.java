package com.cengage.mts.boot.feign.config;

import com.cengage.mts.boot.feign.SchoolFeignOauthRegistry;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

@Configuration
@ConditionalOnClass(OAuth2AuthorizedClientManager.class)
public class SchoolFeignOauth2Config {

    @Bean
    @ConditionalOnBean(OAuth2AuthorizedClientManager.class)
    public SchoolFeignOauthRegistry schoolFeignOauthRegistry(SchoolFeignClientProperties schoolFeignClientProperties,
                                                             OAuth2AuthorizedClientManager authorizedClientManager) {
        return new SchoolFeignOauthRegistry(schoolFeignClientProperties, authorizedClientManager);
    }

}
