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

## Extra

Customize your application runtime by adding a file named `banner.txt` to the `src/main/resources` directory of your project.

Use an [ASCII art generator](https://patorjk.com/software/taag/#p=display&f=Big&t=) to generate a banner to your liking