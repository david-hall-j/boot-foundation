package com.cengage.mts.boot;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.application")
public class SchoolApplicationProperties {
    /**
     * Human-readable name of the application. Used when publishing API docs
     */
    private String name;
}
