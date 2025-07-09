package com.cengage.mts.boot.logging.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * School Boot Logging properties.
 */
@Data
@ConfigurationProperties("school.boot.logging")
public class SchoolLoggingProps {

    /**
     * Preconfigured logging preset that controls which logback file is used by the runtime
     */
    private Preset preset = Preset.COMPACT;

    public enum Preset {
        /**
         *  A simple one-line text based logging format that includes the MDC
         */
        BASIC,
        /**
         * Drops the MDC and other context in favor of clean, aligned log messages.
         */
        COMPACT,
        /**
         * Expanded 2 line format that includes the MDC on a separate line and adds a log message separator.
         */
        EXPAND,
        /**
         * A more readable multi-line text based logging format
         */
        PRETTY,
        /**
         *  All logs are printed as single-line JSON objects
         */
        JSON
    }

}
