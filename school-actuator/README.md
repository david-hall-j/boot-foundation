# School Boot Actuator

This module provides endpoints to be added to the Spring Boot Actuator.

It exposes the option to enable the following endpoints:

1) `/actuator/version` - Returns the version of the application
2) `/actuator/commithash` - Returns the latt commit hash the application was built from

## Usage

The configuration and setup for these actuator endpoints is more involved than simple
autoconfiguration and config properties. The following steps are required

### 1. Add the `school-actuator` dependency to your application runtime
```xml
<dependency>
    <groupId>org.school.boot</groupId>
    <artifactId>school-actuator</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```
### 2. Configure the School Boot actuator properties
This step builds and registers the proper Spring configs and endpoint beans into the container
```yaml
school:
  boot:
    actuator:
      endpoints:
        version: on
        commithash: on
```

### 3. Configure the Spring Boot actuator properties 
This step ensures the custom School Boot endpoints are included in the Spring Actuator (or not excluded)
```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,version,commithash
```

Note: you could also enable all endpoints by using `include: *` (not recommended for production).

### 4. Enable the proper maven plugins

This step ensures proper build metadata to support the version endpoint and the commithash endpoint

**This should be enabled in the pom file where your application runtime jar is built**

#### Version Endpoint - Build Info

For the version endpoint, you need to ensure that the [Spring Boot Maven Plugin](http://docs.spring.io/spring-boot/maven-plugin/getting-started.html) is configured.

It is specifically important to set the `build-info` goal.

This will generate a `build-info.properties` file in the build output directory, which contains the version information of the application.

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

#### Commit Hash Endpoint - Git Commit ID
For the commit hash endpoint, you need to ensure that the [Git Commit ID Maven Plugin](https://github.com/git-commit-id/git-commit-id-maven-plugin) is configured.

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
