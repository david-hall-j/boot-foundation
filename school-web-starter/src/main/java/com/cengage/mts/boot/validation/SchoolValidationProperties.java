package com.cengage.mts.boot.validation;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties("school.boot.validation.messages")
class SchoolValidationProperties {
    /**
     * Should violations be returned in HTTP response.
     */
    private boolean enabled;
}
