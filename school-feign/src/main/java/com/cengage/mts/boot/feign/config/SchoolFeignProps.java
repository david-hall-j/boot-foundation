package com.cengage.mts.boot.feign.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.feign")
public class SchoolFeignProps {

    // Rename this
    private boolean useCustomLogging;

}
