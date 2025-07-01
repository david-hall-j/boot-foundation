# School Boot Feign

This module provides a set of reasonable but opinionated defaults for building [Feign clients](https://github.com/OpenFeign/feign).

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

Inject and utilize the provided `SchoolFeign` bean to create Feign clients with the standardized Java configuration:

```java
    @Bean
    public CcsContract ccsContract(SchoolFeign schoolFeign) {
        return schoolFeign.builder()
                .target(CcsContract.class, "https://courseservices-v2-int.cengage.info");
}
```

Note: the builder provided by `SchoolFeign` is simply a customized `Feign.Builder` instance, so you can use it to further configure the Feign client as needed.

You can read more about Feign in the [Feign documentation](https://github.com/OpenFeign/feign)

### Opinions

- Use Java based Feign approach to build your Feign clients
- Assumes GSON is the serialization library of choice
- Errors from Feign clients should be handled as 502