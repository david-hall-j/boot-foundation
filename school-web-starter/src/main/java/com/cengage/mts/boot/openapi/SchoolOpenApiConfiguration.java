package com.cengage.mts.boot.openapi;

import com.cengage.mts.boot.SchoolApplicationProperties;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                version = "${spring.application.version}", title = "${school.boot.application.name}"
        )
)
@EnableConfigurationProperties(SchoolApplicationProperties.class)
public class SchoolOpenApiConfiguration {

}
