package com.cengage.mts.boot.validation;

import lombok.val;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.AutoConfigureWebClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient.ResponseSpec;

import java.time.LocalDate;
import java.util.Map;

import static java.time.format.DateTimeFormatter.ofPattern;

@AutoConfigureWebClient
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
abstract class BaseValidationTest {
    @Autowired
    WebTestClient client;

    @Test
    void shouldWorkForValidInput() {
        // given
        val validEmail = "me@m.com";
        val validName = Map.of("name", "John");

        // when
        client.post()
            .uri(uri -> uri.path("/validate/complex/{date}").queryParam("size", 10).build("2025-06-16"))
            .header("X-Email", validEmail)
            .cookie("JSESSIONID", "session-cookie")
            .bodyValue(Map.of("email", validEmail, "nested", validName, "nested1", validName))
            .exchange()
            // then
            .expectStatus().is2xxSuccessful();
    }

    protected ResponseSpec complexInvalidRequest() {
        // given
        val invalidEmail = "invalid-email-value";
        val futureDate = LocalDate.now().plusDays(1).format(ofPattern("yyyy-MM-dd"));

        // when
        return client.post()
            .uri(uri -> uri.path("/validate/complex/{date}").queryParam("size", -2).build(futureDate))
            .header("X-Email", invalidEmail)
            .bodyValue(Map.of("email", invalidEmail, "nested1", Map.of()))
            .exchange();
    }

    protected ResponseSpec bodyOnlyRequest() {
        // given
        val invalidEmail = "invalid-email-value";

        // when
        return client.post()
            .uri("/validate/body-only")
            .bodyValue(Map.of("email", invalidEmail, "nested1", Map.of()))
            .exchange();
    }

    protected ResponseSpec missingRequiredBodyRequest() {
        // given
        val validEmail = "me@m.com";

        // when
        return client.post()
            .uri(uri -> uri.path("/validate/complex/{date}").queryParam("size", 10).build("2025-06-16"))
            .header("X-Email", validEmail)
            .cookie("JSESSIONID", "session-cookie")
            .exchange();
    }

    protected ResponseSpec missingRequestHeaderRequest() {
        return client.post()
            .uri("/validate/complex/2025-06-16")
            .exchange();
    }

    protected ResponseSpec missingRequestParameterRequest() {
        // given
        val validEmail = "me@m.com";

        // when
        return client.post()
            .uri("/validate/complex/2025-06-16")
            .header("X-Email", validEmail)
            .exchange();
    }

    protected ResponseSpec missingCookieRequest() {
        return client.post()
            .uri("/validate/required-cookie")
            .exchange();
    }
}
