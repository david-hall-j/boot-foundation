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

## Custom HTTP Exception Handling

This library exposes a custom exception handler `SchoolExceptionHandler` that can be used to 
handle the SchoolWebExceptions thrown by your application runtime.

This custom exception handler is centered around extending the `ProblemDetails` base class from the Spring framework.

Using this approach has several advantages:

1) It is able to heavily leverage the existing Spring MVC exception handling infrastructure, which means you can
   use it with minimal configuration.
2) It abides by the [IETF RFC 9457](https://datatracker.ietf.org/doc/html/rfc9457) 
3) It prevents us from redefining similar structures for Error Handling in many different applications

Read more about [Spring Error Handling](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html)

### Manual Configuration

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

## Notes

Perhaps a slightly more 'Spring native' way of handling exceptions is to use the `ErrorResponseException` class
as a base class for your custom exceptions.

The ErrorResponseException implements the ErrorResponse interface, which the Spring framework
will use to build the HTTP response when the exception is thrown.

To utilize this, you must turn on the `spring.mvc.problemdetails.enabled` property in your application properties or YAML configuration

Some notes/observations on this approach:

- You must encapsulate all data for building the response inside the exception itself - which could be a good thing, or it could be a bad thing, depending on your use case.

- If all the data needed to construct the response cannot be encapsulated inside the
Exception, you will need to implement a custom ExceptionHandler to augment the data,
which kind of defeats the purpose of going with the encapsulation approach

- No constructors on ErrorResponseException easily expose the RuntimeException message, so
if you want to propagate a message from the Exception to the HTTP response, you need to declare a custom string field in your concrete exception class, and then
handle it in a custom `ErrorResponseExceptionHandler` implementation.

- In general, I found this appraoch too low level to be good for any more nuanced customizations