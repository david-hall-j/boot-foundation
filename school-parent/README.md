# Parent POM for School Boot Jars

This parent pom provides common build configuration and dependency management to its consumers.
It is intended to be inherited by any module within a School Boot web container.
## Usage

```xml
<parent>
    <groupId>com.cengage.mindtapschool.boot</groupId>
    <artifactId>school-parent</artifactId>
    <version>${school.boot.version}</version>
</parent>
```

### Further Configuration

#### Properties
| Property | Description                                                                                                            | Default Value                                             |
|----------|------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| `java.version` | Java language level for source and target                                                                              | `21`                                                      |
| `maven.compiler.release` | Sets the Java release version for both compilation and runtime compatibility                                           | `${java.version}`                                         |
| `start-class` | Main class for Spring Boot application - **recommended for submodules to declare this explicitly to avoid ambiguitiy** | _Not set by default - Spring will attempt to auto detect_ |

#### Build Plugins

The following Maven plugin configuration(s) should be enabled in the pom file where your executable application runtime jar is built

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



## FAQ:

**Why not just BOM**

BOM pattern only provides dependency management, not build configuration.

**Why split a parent pom from the reactor (aggregation) pom?**

This decouples the responsibility of build configuration from the responsibility of module aggregation.

**Why not split the parent pom out into its own separate project?**

So that the versions for all modules for all School Boot ecosystem components is held constant and we don't have to manage another version of something.

**Why reference the parent pom using relativePath?**

So that we could have a flat multi-module project structure and still provide, and more importantly _use_ (as in eat our own dog food) the parent pom for all modules.

This also allows the parent pom to be referenced without installing it into the local maven repository making local development easier and more seamless.

