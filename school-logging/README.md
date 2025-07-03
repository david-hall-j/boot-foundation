# School Boot Logging

This module provides an out-of-the-box configuration for logging.

It wraps the [IAM Logging module](https://stash.cengage.com/projects/IAM/repos/iam-spring-boot/browse/request-logging), exposes a base configuration for it, 
and also provides support for several preset logging formats on top.

## Usage

Add the following to the `<dependency>` section of your `pom.xml`:

```xml
<dependency>
    <groupId>com.cengage.mindtapschool.boot</groupId>
    <artifactId>school-logging</artifactId>
    <version>${school.boot.version}</version>
</dependency>
```

## Configuration + Presets

The logging module provides a set of presets that can be used to configure the logging format and behavior.

These presets are opinionated and not intended to be highly configurable. If you need to update them, you can 
either override the provided logback.xml configuration file entirely by providing your own in your own web container, or
submit a pull request ot this repository adding a new preset.

To configure the presets, you can use the `school.boot.logging.preset` property in your `application.properties` or `application.yml` file.

The available presets are:
- `compact`: A simple one-line text based logging format.
- `expand`: A more readable multi-line text based logging format; recommended for local development.
- `json`:  All logs are printed as single-line JSON objects; recommended for server environments.

The default preset is `compact` if not specified.

Example configuration in `application.yml`:

```yaml
school:
  boot:
    logging:
      preset: expand
```

## Adding New Presets

To add a new preset, you can create a new XML file in the `src/main/resources/presets` directory of your project. The file should be named `logback-{preset-name}.xml`, where `{preset-name}` is the name of your new preset.
