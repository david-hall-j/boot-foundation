package com.cengage.mts.boot.test;

import lombok.val;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.data.redis.connection.RedisConnection;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import com.cengage.mts.boot.test.RedisHolder;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class RedisHolderTest {
    @Autowired
    StringRedisTemplate redis;

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {
        // given
        RedisHolder.configureProperties(registry);
    }

    @Test
    void shouldConnectToRedisContainer() {
        // when
        val result = redis.execute(RedisConnection::ping);

        // then
        assertThat(result).isEqualTo("PONG");
    }
}
