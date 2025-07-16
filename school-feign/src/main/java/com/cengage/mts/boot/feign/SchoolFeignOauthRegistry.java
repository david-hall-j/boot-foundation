package com.cengage.mts.boot.feign;

import com.cengage.mts.boot.feign.config.SchoolFeignClientProperties;
import com.cengage.mts.boot.feign.oauth2.SchoolOauth2RequestInterceptor;
import feign.RequestInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class SchoolFeignOauthRegistry {

    private final Map<String, RequestInterceptor> managedRequestInterceptors;

    public SchoolFeignOauthRegistry(SchoolFeignClientProperties clientProperties, OAuth2AuthorizedClientManager authorizedClientManager) {
        this.managedRequestInterceptors = clientProperties.getConfig().entrySet().stream()
                .filter(mapEntry -> mapEntry.getValue().getOauth2() != null && mapEntry.getValue().getOauth2().isEnabled())
                .filter(mapEntry -> {
                    String id = mapEntry.getValue().getOauth2().getClientRegistrationId();
                    // Could fail hard here if empty; deciding to filter instead
                    return id != null && !id.isEmpty();
                })
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        e -> new SchoolOauth2RequestInterceptor(
                                e.getValue().getOauth2().getClientRegistrationId(),
                                authorizedClientManager
                        )
                ));
    }

    public RequestInterceptor getManagedRequestInterceptor(String clientRegistrationId) {
        return managedRequestInterceptors.get(clientRegistrationId);
    }

}
