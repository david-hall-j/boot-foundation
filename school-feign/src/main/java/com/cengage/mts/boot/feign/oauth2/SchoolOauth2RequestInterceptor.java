package com.cengage.mts.boot.feign.oauth2;

import org.springframework.cloud.openfeign.security.OAuth2AccessTokenInterceptor;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientManager;

/**
 * OAuth2 request interceptor that will handle injecting an access token in the
 * request's bearer token, along with any access token refresh logic.
 *
 * For now this does not add any additional functionality beyond the base OAuth2AccessTokenInterceptor
 * but the idea here is that if we wanted to add any additional logic specific to School Boot
 * (such as logging) we could do it here
 *
 */
public class SchoolOauth2RequestInterceptor extends OAuth2AccessTokenInterceptor {

    public SchoolOauth2RequestInterceptor(String clientRegistrationId, OAuth2AuthorizedClientManager oAuth2AuthorizedClientManager) {
        super(clientRegistrationId, oAuth2AuthorizedClientManager);
    }
}
