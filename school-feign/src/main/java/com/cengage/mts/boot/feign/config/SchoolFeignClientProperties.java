package com.cengage.mts.boot.feign.config;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.openfeign.FeignClientProperties;

import java.util.HashMap;
import java.util.Map;

@Data
@ConfigurationProperties("spring.cloud.openfeign.client")
public class SchoolFeignClientProperties {

    private Map<String, SchoolFeignClientConfiguration> config = new HashMap<>();

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SchoolFeignClientConfiguration extends FeignClientProperties.FeignClientConfiguration {
        /**
         * Configuration properties for the auto creation and management of an OAuth2 RequestInterceptor
         */
        private SchoolFeignOauth2ClientProps oauth2;
    }

    @Data
    public static class SchoolFeignOauth2ClientProps {
        /**
         * Controls whether the OAuth2 RequestInterceptor is enabled for this client.
         */
        private final boolean enabled = true;
        /**
         * The client registration ID used by the OAuth2 RequestInterceptor.
         */
        private String clientRegistrationId;
    }


}
