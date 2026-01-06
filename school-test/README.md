# School Boot Test 

Common test dependencies for School Boot framework

Custom Java utilities to come

ex)
- JSON File Loading
- More

## Redis Testcontainer Configuration

The test library provides a shared `RedisHolder` utility that starts a Docker Redis container for integration testing.

This helps projects test Redis-backed functionality in isolation during integration tests, using a reusable container setup.

### Usage

To configure Redis properties dynamically in your integration tests, use `RedisHolder.configureProperties` inside a method annotated with `@DynamicPropertySource`;

```java
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import com.cengage.mts.boot.test.RedisHolder;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class RandomServiceTest {

    @DynamicPropertySource
    static void redisProperties(DynamicPropertyRegistry registry) {
        RedisHolder.configureProperties(registry);
    }
}
```

* Refer to the [RedisHolderTest](./src/test/java/com/cengage/mts/boot/test/RedisHolderTest.java) for the working example.

