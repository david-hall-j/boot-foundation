package com.cengage.mts.boot.logging.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.logging")
public class SchoolLoggingProps {

    private boolean enabled = true;
    private String preset = "compact"; // TODO enum?

}
