# School Boot Exceptions

Provides a set of standard web exceptions and a common exception handling bean.

## Usage

Add the maven dependency to your project:

```xml
<dependency>
    <groupId>com.github.school-boot</groupId>
    <artifactId>school-exceptions</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```

Now you can throw instances of SchoolWebExceptions as needed in your application code

```java
throw new BadRequestException("Invalid request parameters");
```

## Configuration - Custom Error Handling

This library exposes a custom exception handler `SchoolExceptionHandler` that can be used to 
handle the SchoolWebExceptions thrown by your application runtime.

### Manual

Register an instance of `SchoolExceptionHandler` as a Spring bean in a Spring configuration class:

```java
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyWebConfig {

    @Bean
    public SchoolExceptionHandler schoolExceptionHandler() {
        return new SchoolExceptionHandler();
    }
}
```

### Autoconfiguration

If you add the `school-web-starter` to the classpath, this will get autoconfigured with sensible defaults.

#### YAML Configuration (if using autoconfiguration)

```yaml
school:
  boot:
    exception:
      handler:
        enabled: true
        include-stack-trace: true
```