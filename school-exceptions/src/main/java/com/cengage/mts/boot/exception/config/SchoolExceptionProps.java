package com.cengage.mts.boot.exception.config;

import lombok.Data;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * School Boot Exception properties.
 */
@Data
@ConfigurationProperties("school.boot.exception")
public class SchoolExceptionProps {

    private Handler handler = new Handler();

    @Data
    @ToString
    public static class Handler {
        /**
         * Controls registration of the custom School Boot exception handler.
         */
        private boolean enabled = true;
        /**
         * Controls whether the exception handler should include the stack trace in the response.
         */
        private boolean includeStackTrace = false;
    }

}
