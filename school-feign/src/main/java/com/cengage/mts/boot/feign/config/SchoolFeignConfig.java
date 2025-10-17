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
import feign.okhttp.OkHttpClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

@Configuration
@Import({
        // Optional Oauth2 support
        SchoolFeignOauth2Config.class
})
@EnableConfigurationProperties({SchoolFeignClientProperties.class})
@PropertySource("${spring.info.build.location:classpath:feign-defaults.properties}")
public class SchoolFeignConfig {

    @Bean
    public OkHttpClient client() {
        return new OkHttpClient();
    }

    @Bean
    @ConditionalOnMissingBean(OAuth2AuthorizedClientManager.class)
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
    @Primary
    @Qualifier("schoolFeignLogger")
    public Logger schoolFeignLogger() {
        return new SchoolFeignNormalizedLogger();
    }

}
