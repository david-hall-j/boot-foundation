# School Boot Actuator

This module provides endpoints to be added to the Spring Boot Actuator.

It adds the option to enable the following endpoints:

1) `/actuator/version` - Returns the version of the application
2) `/actuator/commithash` - Returns the latt commit hash the application was built from

Note that a proper configuration for the /actuator/info endpoint will include the data from the above endpoints.
These endpoints are simply a convenience for applications that do not use the `/actuator/info` endpoint.

##  Maven Dependency
```xml
<dependency>
    <groupId>org.school.boot</groupId>
    <artifactId>school-actuator</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```

## Build Setup

In order for git and project build metadata to be available to your Spring runtime application, your build
must be configured to generate the necessary metadata files in the build output. This is typically done using Maven plugins.

**The following Maven plugin configuration(s) should be enabled in the pom file where your executable application runtime jar is built**

### Executable Application Build Plugins

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
        <plugin>
            <groupId>io.github.git-commit-id</groupId>
            <artifactId>git-commit-id-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

**Both of these plugins are configured in the `<pluginManagement>` section of the `school-parent` pom.**
**If this parent pom is used, no further configuration is necessary. See below for further discussion**

#### Spring Boot Maven Plugin

Enable the [Spring Boot Maven Plugin](http://docs.spring.io/spring-boot/maven-plugin/getting-started.html), and configure the `build-info` goal to generate the build information.

This will generate a `build-info.properties` file in the build output directory

```xml
<plugin>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-maven-plugin</artifactId>
    <configuration>
        <mainClass>com.cengage.mts.boot.runtime.SchoolBootRuntime</mainClass>
        <layout>JAR</layout>
    </configuration>

    <executions>
        <execution>
            <goals>
                <goal>repackage</goal>
                <goal>build-info</goal>
            </goals>
        </execution>
    </executions>
</plugin>
```

#### Git Commit ID Maven Plugin
Enable the [Git Commit ID Maven Plugin](https://github.com/git-commit-id/git-commit-id-maven-plugin) 

This will set the `git.properties` file in the build output directory with the commit hash and other git metadata.

```xml
<plugin>
    <groupId>io.github.git-commit-id</groupId>
    <artifactId>git-commit-id-maven-plugin</artifactId>
    <version>${git.commit.id.plugin.version}</version>
    <configuration>
        <generateGitPropertiesFile>true</generateGitPropertiesFile>
        <failOnNoGitDirectory>false</failOnNoGitDirectory>
    </configuration>
    <executions>
        <execution>
            <id>git-properties</id>
            <goals>
                <goal>revision</goal>
            </goals>
            <phase>initialize</phase>
        </execution>
    </executions>
</plugin>
```

## Application Configuration
This step ensures the custom School Boot endpoints are included in the Spring Actuator (or not excluded)
```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,version,commithash
```

Note: you could also enable all endpoints by using `include: *` (not recommended for production).

### Alternative Configuration

For more fine-grained control over 'info' endpoint, you can use the following configuration:

```yaml
management:
  info:
    git:
      mode: full
      enabled: true
    build:
      enabled: true
    java:
      enabled: true
    os:
      enabled: true
```

### References


Spring Actuator Info Endpoint:

https://docs.spring.io/spring-boot/reference/actuator/endpoints.html#actuator.endpoints.info.git-commit-information
https://docs.spring.io/spring-boot/reference/actuator/endpoints.html#actuator.endpoints.info.build-information
