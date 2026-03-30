# School Web Starter

This module provides the autoconfiguration to run the entire suite of School Boot modules in a Spring web container.

It will seamlessly register logging, tracing and exception handling into the Spring Boot application context.

It also makes building Feign clients available through the `SchoolFeign` bean,
and provides dependencies for session utilities

## Usage

Add the following to the `<dependency>` section of your `pom.xml`:

```xml
<dependency>
    <groupId>com.cengage.mindtapschool.boot</groupId>
    <artifactId>school-web-starter</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```

Set Spring properties in `application.yaml`:

```yaml
school:
  boot:
    application:
      name: My Cool Service
```

For preview (auto-deployed) environments activate `cloud` profile: `SPRING_PROFILES_ACTIVE=cloud`. Cloud setup includes all common cloud features.

For release environments activate `cloud` and `release` profiles: `SPRING_PROFILES_ACTIVE=cloud,release`. Release setup disables security-sensitive features to emulate proper production environment.

## Extra

Customize your application runtime by adding a file named `banner.txt` to the `src/main/resources` directory of your project.

Use an [ASCII art generator](https://patorjk.com/software/taag/#p=display&f=Big&t=) to generate a banner to your liking

## Bundled Features

Whenever School Web Starter is added as a dependency it bootstraps a set of features, generally required for all School services.

### Defaults

Features enabled for all profiles.

* Enabled Actuator endpoints:
  * `/actuator/health/liveness`
  * `/actuator/health/readiness`
  * `/actuator/version`
  * `/actuator/commithash`
* Enabled virtual threads.
* Gson as JSON mapper.

#### Swagger UI

Swagger UI is served from `/swagger-ui.html` and OpenApi JSON is retrievable from `/v3/api-docs` endpoint.

Used properties:
* API title from `school.boot.application.name`.
* API version from `spring.application.version`.
    * When run in local mode (not from JAR) version will not be present on Swagger UI, because it requires `Implementation-Version` value, which is not present without `MANIFEST.MF` in resources. To see version locally run application from JAR file: `java -jar target/my-cool-service.jar`.

This feature is disabled for `release` profile.

#### Validation Messages in Response

To simplify working with HTTP API, request validation errors are supplied with 400 responses in the following format:

```json
{
    "error": "Bad Request",
    "violations": {
        "body.<field>": [
            "<violation>"
        ],
        "header.<name>": [
            "<violation>"
        ],
        "query.<name>": [
            "<violation>"
        ],
        "cookie.<name>": [
            "<violation>"
        ],
    }
}
```

Known limitations (contributions are welcome):
* No [`@MatrixVariable`](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/matrix-variables.html) support
* No [`@RequestPart`](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/multipart-forms.html) support

This feature is disabled for `release` profile.

### Cloud Features

Features enabled with `cloud` Spring profile.

* JSON logs format.

## CORS

An optional feature of this starter is a CORS-related configuration for the scenarios when API should be called from different UI applications.

To integrate this feature with Spring Security, make sure to enable CORS via:
```java
@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    return http.cors(withDefaults());
}
```

Sample configuration:

```yaml
school:
  boot:
    cors:
      enabled: true
      paths:
        - path: /teachers/**
          allowed-origins: https://ui-app-0.cengage.com,https://ui-app-1.cengage.com
        - path: /students/**
          allowed-origins: http://ui-app-2.cengage.com
          allowed-methods:
            - GET
            - POST
            - PUT
          allow-credentials: true
```

For all supported properties and their defaults, check [CorsProperties](src/main/java/com/cengage/mts/boot/cors/CorsProperties.java) class.

