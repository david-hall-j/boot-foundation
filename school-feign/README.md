# School Boot Feign

This module provides a set of reasonable but opinionated defaults for building [Feign clients](https://github.com/OpenFeign/feign).

It leverages the full [Spring Cloud OpenFeign framework](https://spring.io/projects/spring-cloud-openfeign) for building Feign clients, so that you can take full advantage
of all the rich configuration options provided by that library.

The dependency tree is the following:

`School Feign` -> `Spring Cloud OpenFeign` -> `OpenFeign`

The School Feign library exposes a `FeignClientBuilder` bean from the Spring Cloud OpenFeign library, which allows
consumers to utilize a full Java based approach for instantiating Feign clients that still leverages the Spring Cloud OpenFeign
configuration framework.

### Features

1) Normalized request and response logging
2) Standardized error handling for upstream requests
3) GSON encoding and decoding of request and response payloads

## Usage

Add the maven dependency to your project:

```xml
<dependency>
    <groupId>com.github.school-boot</groupId>
    <artifactId>school-feign</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```

### Configuring OAuth2 Client Support

If your Feign clients need to call OAuth2-protected APIs using the client credentials flow, you should add OAuth2 support to your configuration.

To enable this, define a bean like this:

```java
@Bean
public DefaultOAuth2AuthorizedClientManager defaultOAuth2AuthorizedClientManager(
    InMemoryClientRegistrationRepository clientRegistrationRepository,
    OAuth2AuthorizedClientRepository oauth2AuthorizedClientRepository) {

  OAuth2AuthorizedClientProvider authorizedClientProvider = OAuth2AuthorizedClientProviderBuilder
      .builder()
      .clientCredentials()
      .build();

  DefaultOAuth2AuthorizedClientManager clientManager = new DefaultOAuth2AuthorizedClientManager(
      clientRegistrationRepository, oauth2AuthorizedClientRepository);

  clientManager.setAuthorizedClientProvider(authorizedClientProvider);

  return clientManager;
}
```

### Method 1: Explicit bean declaration using `FeignClientBuilder` (recommended)

Inject and utilize the provided `FeignClientBuilder` bean in your own `@Configuration` class to create Feign clients
with the standardized Java configuration:

```java
    @Bean
    public CcsJakartaClient ccsClientJakarta(FeignClientBuilder feignClientBuilder) {
        return feignClientBuilder.forType(CcsJakartaClient.class, "ccsJakartaClient")
                .customize(builder -> {
                    builder.contract(new JAXRS3Contract());
                })
                .build();
    }
```

### Method 2: Meta programming approach using `@FeignClient` 

This is straight from the [Spring Cloud OpenFeign documentation](https://spring.io/projects/spring-cloud-openfeign#overview).

Add `@EnableFeignClients` to your Spring Boot application class, and then utilize the `@FeignClient` annotation to define your Feign clients.

Use the `name` attribute to link your client with a set of configuration properties in your `application.yml` or `application.properties` file if needed.

Similar to the above approach, the `name` attribute links your FeignClient bean with any external configuration properties you may have defined in your `application.yml` or `application.properties` file.

### Default School Feign Configuration

```properties
spring.cloud.openfeign.client.config.default.logger-level=full
spring.cloud.openfeign.client.config.default.error-decoder=com.cengage.mts.boot.feign.error.SchoolFeignErrorDecoder
spring.cloud.openfeign.client.config.default.encoder=feign.gson.GsonEncoder
spring.cloud.openfeign.client.config.default.decoder=feign.gson.GsonDecoder
```

#### Opinions For School Feign

- Prefer the Java based Feign approach to build your Feign clients
- Assumes GSON is the serialization library of choice
- Errors from Feign clients should be handled as 502


### Documentation References

- https://docs.spring.io/spring-cloud-openfeign/reference/spring-cloud-openfeign.html
