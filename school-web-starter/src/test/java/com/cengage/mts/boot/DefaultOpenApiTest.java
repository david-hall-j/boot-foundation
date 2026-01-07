package com.cengage.mts.boot;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.hamcrest.Matchers.containsString;

class DefaultOpenApiTest extends BaseOpenApiTest {

    @Test
    void shouldReturnSwaggerHtml() {
        // when
        fetchSwaggerHtml()
                // then
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.TEXT_HTML)
                .expectBody(String.class).value(containsString("<title>Swagger UI</title>"));
    }

    @Test
    void shouldReturnOpenApiJson() {
        // when
        fetchOpenApiJson()
                // then
                .expectStatus().isOk()
                .expectHeader().contentType(MediaType.APPLICATION_JSON)
                .expectBody().jsonPath("info.title").isEqualTo("Boot Test App");
    }
}
