package com.cengage.mts.boot;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.hamcrest.Matchers.is;

@AutoConfigureWebTestClient
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class CorsTest {
    private static final String BASE_URI = "/test/cors";
    private static final String ALLOWED_ORIGIN = "http://localhost:3000";
    private static final String OTHER_ORIGIN = "http://localhost:3001";

    @Autowired
    WebTestClient client;

    @Test
    void shouldReturnDefaultCorsConfiguration() {
        // when
        client.options()
                .uri(BASE_URI + "/default-cors")
                .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, HttpMethod.GET.name())
                .exchange()
                // then
                .expectStatus().isOk()
                .expectHeader().value(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, is(ALLOWED_ORIGIN))
                .expectHeader().value(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, is("GET,POST"))
                .expectHeader().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS);
    }

    @Test
    void shouldRejectWrongOriginRequest() {
        // when
        client.options()
                .uri(BASE_URI + "/default-cors")
                .header(HttpHeaders.ORIGIN, OTHER_ORIGIN)
                .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, HttpMethod.GET.name())
                .exchange()
                // then
                .expectStatus().isForbidden()
                .expectHeader().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN)
                .expectHeader().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS)
                .expectHeader().doesNotExist(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS);
    }

    @Test
    void shouldReturnCustomCorsConfiguration() {
        // when
        client.options()
                .uri(BASE_URI + "/custom-cors")
                .header(HttpHeaders.ORIGIN, ALLOWED_ORIGIN)
                .header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, HttpMethod.GET.name())
                .exchange()
                // then
                .expectStatus().isOk()
                .expectHeader().value(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, is(ALLOWED_ORIGIN))
                .expectHeader().value(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, is("GET,POST,PUT"))
                .expectHeader().value(HttpHeaders.ACCESS_CONTROL_ALLOW_CREDENTIALS, is("true"));
    }

    @Slf4j
    @TestConfiguration
    static class CorsTestConfiguration {
        @RestController
        @RequestMapping(BASE_URI)
        static class TestController {
            @GetMapping("/default-cors")
            public void defaultCors() {
                log.info("Success!");
            }

            @GetMapping("/custom-cors")
            public void customCors() {
                log.info("Success!");
            }
        }
    }
}
