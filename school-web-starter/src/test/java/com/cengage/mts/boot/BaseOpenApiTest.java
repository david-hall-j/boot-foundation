package com.cengage.mts.boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.test.web.reactive.server.WebTestClient.ResponseSpec;

@AutoConfigureWebTestClient
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
abstract class BaseOpenApiTest {
    @Autowired
    private WebTestClient client;

    protected ResponseSpec fetchSwaggerHtml() {
        return client.get().uri("/swagger-ui/index.html").exchange();
    }

    protected ResponseSpec fetchOpenApiJson() {
        return client.get().uri("/v3/api-docs").exchange();
    }
}
