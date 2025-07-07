package com.cengage.mts.boot.exception.config;

import lombok.Data;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ToString
@ConfigurationProperties("school.boot.exception")
public class SchoolExceptionProps {

    private Handler handler = new Handler();

    @Data
    @ToString
    public static class Handler {
        private boolean enabled = true;
        private boolean includeStackTrace = false;
    }

}
