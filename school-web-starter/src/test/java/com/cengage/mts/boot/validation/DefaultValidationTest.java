package com.cengage.mts.boot.validation;

import lombok.val;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import static java.time.format.DateTimeFormatter.ofPattern;
import static java.util.stream.Collectors.joining;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.containsInAnyOrder;

@ExtendWith(OutputCaptureExtension.class)
class DefaultValidationTest extends BaseValidationTest {

    @Test
    void shouldValidateController() {
        // given + when
        complexInvalidRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['query.size']").value(
                containsInAnyOrder(
                    "must be greater than 0",
                    "must be greater than or equal to -1"
                )
            )
            .jsonPath("violations.['header.X-Email']").value(
                containsInAnyOrder(
                    "Email value is too long",
                    "must be a well-formed email address"
                )
            )
            .jsonPath("violations.['path.date']").isEqualTo(List.of("Should be in the past"))
            .jsonPath("violations.['cookie.JSESSIONID']").isEqualTo(List.of("Should not be empty"))
            .jsonPath("violations.['body.email']").value(
                containsInAnyOrder(
                    "size must be between 0 and 8",
                    "must be a well-formed email address"
                )
            )
            .jsonPath("violations.['body.nested']").value(contains("must not be null"))
            .jsonPath("violations.['body.nested1.name']").value(contains("must not be blank"));
    }

    @Test
    void shouldValidateOnlyBody() {
        // given
        val validEmail = "me@m.com";

        // when
        client.post()
            .uri(uri -> uri.path("/validate/complex/{date}").queryParam("size", 10).build("2025-06-16"))
            .header("X-Email", validEmail)
            .cookie("JSESSIONID", "session-cookie")
            .bodyValue(Map.of("email", validEmail, "nested1", Map.of()))
            .exchange()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['body.nested1.name']").value(contains("must not be blank"));
    }

    @Test
    void shouldReturnBadRequestForMissingRequiredBody() {
        // given + when
        missingRequiredBodyRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.body").value(contains("Not readable"));
    }

    @Test
    void shouldValidateNullBody() {
        // when
        client.post()
            .uri("/validate/optional-body")
            .exchange()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.body").value(contains("must not be null"));
    }

    @Test
    void shouldValidateBodyOnly() {
        // given + when
        bodyOnlyRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['body.email']").value(
                containsInAnyOrder(
                    "size must be between 0 and 8",
                    "must be a well-formed email address"
                )
            )
            .jsonPath("violations.['body.nested']").value(contains("must not be null"))
            .jsonPath("violations.['body.nested1.name']").value(contains("must not be blank"));
    }

    @Test
    void shouldReturnBadRequestForMissingRequestHeader() {
        // when
        missingRequestHeaderRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['header.X-Email']").value(contains("Is required"));
    }

    @Test
    void shouldReturnBadRequestForMissingRequestParameter() {
        // given + when
        missingRequestParameterRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['query.size']").value(contains("Is required"));
    }

    @Test
    void shouldReturnBadRequestForMissingCookie() {
        // when
        missingCookieRequest()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['cookie.JSESSIONID']").value(contains("Is required"));
    }

    @Test
    void shouldValidateCollections() {
        // given
        val invalidEmail = "invalid-email-value";
        val futureDate = LocalDate.now().plusDays(1).format(ofPattern("yyyy-MM-dd"));
        val validEmail = "me@m.com";
        val validName = Map.of("name", "John");

        // when
        client.post()
            .uri(
                uri -> uri
                    .path("/validate/collections")
                    .queryParam("size", 10)
                    .queryParam("size", -2)
                    .build(futureDate)
            )
            .header("X-Emails", Stream.of(invalidEmail, validEmail).collect(joining(",")))
            .bodyValue(
                List.of(
                    Map.of("email", validEmail, "nested", validName, "nested1", validName),
                    Map.of("email", invalidEmail, "nested1", Map.of())
                )
            )
            .exchange()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['query.size']").value(contains("size must be between 3 and " + Integer.MAX_VALUE))
            .jsonPath("violations.['query.size[1]']").value(
                containsInAnyOrder(
                    "must be greater than 0",
                    "must be greater than or equal to -1"
                )
            )
            .jsonPath("violations.['header.X-Emails']").value(contains("size must be between 0 and 1"))
            .jsonPath("violations.['header.X-Emails[0]']").value(
                containsInAnyOrder(
                    "Email value is too long",
                    "must be a well-formed email address"
                )
            )
            .jsonPath("violations.body").value(contains("size must be between 0 and 1"))
            .jsonPath("violations.['body[1].email']").value(
                containsInAnyOrder(
                    "size must be between 0 and 8",
                    "must be a well-formed email address"
                )
            )
            .jsonPath("violations.['body[1].nested']").value(contains("must not be null"))
            .jsonPath("violations.['body[1].nested1.name']").value(contains("must not be blank"));
    }

    @Test
    void shouldValidateNestedCollections() {
        // when
        client.post()
            .uri("/validate/nested-collections")
            .bodyValue(Map.of("list", List.of(""), "nested", Map.of("list", List.of(""))))
            .exchange()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.['body.list']").value(contains("size must be between 2 and " + Integer.MAX_VALUE))
            .jsonPath("violations.['body.list[0]']").value(contains("Should not be empty"))
            .jsonPath("violations.['body.nested.list']").value(
                contains("size must be between 2 and " + Integer.MAX_VALUE)
            )
            .jsonPath("violations.['body.nested.list[0]']").value(contains("Should not be empty"));
    }

    @Test
    void shouldValidateQueryAsMap() {
        // when
        client.post()
            .uri(uri -> uri.path("/validate/query-as-map").queryParam("size", 10).build())
            .exchange()
            // then
            .expectStatus().isBadRequest()
            .expectBody()
            .jsonPath("error").isEqualTo("Bad Request")
            .jsonPath("violations.query").value(contains("size must be between 2 and " + Integer.MAX_VALUE));
    }

    @Test
    void shouldValidateComponent(CapturedOutput capturedOutput) {
        // given
        val validEmail = "me@m.com";
        val validName = Map.of("name", "John");

        // when
        client.post()
            .uri(uri -> uri.path("/validate/complex/{date}").queryParam("size", 15).build("2025-06-16"))
            .header("X-Email", validEmail)
            .cookie("JSESSIONID", "session-cookie")
            .bodyValue(Map.of("email", validEmail, "nested", validName, "nested1", validName))
            .exchange()
            // then
            .expectStatus().is5xxServerError();

        // assert that stacktrace is printed for RCA
        assertThat(capturedOutput).contains(
            "ConstraintViolationException",
            "must be less than or equal to 12",
            "at org.springframework.validation.beanvalidation.MethodValidationInterceptor"
        );
    }
}
