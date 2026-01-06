package com.cengage.mts.boot.cors;

import lombok.val;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableConfigurationProperties(CorsProperties.class)
@ConditionalOnProperty("school.boot.cors.enabled")
public class SchoolCorsConfig {
    @Bean
    WebMvcConfigurer corsConfigurer(CorsProperties props) {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                for (val mapping : props.getPaths()) {
                    registry
                            .addMapping(mapping.getPath())
                            .allowedOrigins(mapping.getAllowedOrigins().toArray(new String[0]))
                            .allowedMethods(
                                    mapping.getAllowedMethods().stream()
                                            .map(HttpMethod::name)
                                            .toArray(String[]::new)
                            )
                            .allowCredentials(mapping.isAllowCredentials());
                }
            }
        };
    }
}
