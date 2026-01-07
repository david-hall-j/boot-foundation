package com.cengage.mts.boot;

import org.junit.jupiter.api.Test;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles({"cloud", "release"})
class ReleaseOpenApiTest extends BaseOpenApiTest {

    @Test
    void shouldReturnSwaggerHtml() {
        // when
        fetchSwaggerHtml()
                // then
                .expectStatus().isNotFound();
    }

    @Test
    void shouldReturnOpenApiJson() {
        // when
        fetchOpenApiJson()
                // then
                .expectStatus().isNotFound();
    }
}
