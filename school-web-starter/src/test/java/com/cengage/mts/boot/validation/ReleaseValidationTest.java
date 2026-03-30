package com.cengage.mts.boot.validation;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient.ResponseSpec;

import java.util.Map;

@ActiveProfiles({"cloud", "release"})
class ReleaseValidationTest extends BaseValidationTest {
    @Test
    void shouldNotReturnValidationErrors() {
        assertNoErrorMessagesInResponse(complexInvalidRequest());
    }

    @Test
    void shouldValidateBodyOnly() {
        assertNoErrorMessagesInResponse(bodyOnlyRequest());
    }

    @Test
    void shouldReturnBadRequestForMissingRequiredBody() {
        assertNoErrorMessagesInResponse(missingRequiredBodyRequest());
    }

    @Test
    void shouldReturnBadRequestForMissingRequestHeader() {
        assertNoErrorMessagesInResponse(missingRequestHeaderRequest());
    }

    @Test
    void shouldReturnBadRequestForMissingRequestParameter() {
        assertNoErrorMessagesInResponse(missingRequestParameterRequest());
    }

    @Test
    void shouldReturnBadRequestForMissingCookie() {
        assertNoErrorMessagesInResponse(missingCookieRequest());
    }

    private void assertNoErrorMessagesInResponse(ResponseSpec spec) {
        spec.expectStatus().isBadRequest()
            .expectBody(Map.class).isEqualTo(Map.of("error", "Bad Request"));
    }
}
