package com.cengage.mts.boot.cors;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.http.HttpMethod;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Data
@Validated
@ConfigurationProperties("school.boot.cors")
public class CorsProperties {
    /**
     * If CORS configuration should be enabled.
     */
    private boolean enabled;

    /**
     * Path-specific CORS configurations.
     */
    private List<@Valid CorsPathProperties> paths = List.of();

    @Data
    static class CorsPathProperties {
        /**
         * Ant-style path pattern.
         */
        @NotBlank
        private String path;

        /**
         * List of allowed origins for cross-origin requests.
         */
        @NotEmpty
        private List<String> allowedOrigins;

        /**
         * HTTP methods allowed for cross-origin requests.
         */
        private List<HttpMethod> allowedMethods = List.of(HttpMethod.GET, HttpMethod.POST);

        /**
         * Whether credentials are allowed for cross-origin requests.
         */
        private boolean allowCredentials;
    }
}
