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

Register a concrete instance of `SchoolExceptionHandler` as a Spring bean in a Spring configuration class:

```java
@RestControllerAdvice
public static class SchoolExceptionHandlerAdvice extends SchoolExceptionHandler {

    public SchoolExceptionHandlerAdvice(Supplier<String> traceIdSupplier) {
        super(traceIdSupplier);
    }

}
```

Throw instances of School Boot exceptions as needed in your application code

```java
throw new BadRequestException("Invalid request parameters");
```