package com.cengage.mts.boot;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;


@AutoConfigureWebTestClient
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class ActuatorTest {
    private static final String VERSION = "0.0.3-SNAPSHOT";
    private static final String COMMIT = "61ea99f44e918067d29ffa8d4a86fc0dbe737273";

    @LocalServerPort
    int port;

    @Autowired
    WebTestClient client;

    @ParameterizedTest
    @ValueSource(strings = {"liveness", "readiness"})
    void shouldAddReadinessProbe(String probe) {
        // when
        client.get()
                .uri("/actuator/health/" + probe)
                .exchange()
                // then
                .expectStatus().isOk()
                .expectBody().jsonPath("status.code").isEqualTo("UP");
    }

    @Test
    void shouldAddVersionEndpoint() {
        // when
        client.get()
                .uri("/actuator/version")
                .exchange()
                // then
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo(VERSION);
    }

    @Test
    void shouldAddCommitHashEndpoint() {
        // when
        client.get()
                .uri("/actuator/commithash")
                .exchange()
                // then
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo(COMMIT);
    }
}
