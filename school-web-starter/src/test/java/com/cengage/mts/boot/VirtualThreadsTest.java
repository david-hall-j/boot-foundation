package com.cengage.mts.boot;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.client.AutoConfigureWebClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@AutoConfigureWebClient
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class VirtualThreadsTest {
    @Autowired
    WebTestClient client;

    @Test
    void shouldProcessRequestOnVirtualThread() {
        // when
        client.get()
                .uri("/thread")
                .exchange()
                // then
                .expectStatus().isOk()
                .expectBody(Map.class).isEqualTo(Map.of("isVirtual", true));
    }

    @TestConfiguration
    static class BasePathTestConfiguration {
        @RestController
        static final class BasePathTestController {
            @GetMapping("thread")
            public Map<String, Boolean> threadInfo() {
                return Map.of("isVirtual", Thread.currentThread().isVirtual());
            }
        }
    }
}
