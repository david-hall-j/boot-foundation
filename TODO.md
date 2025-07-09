# School Boot TODO

- ~~Rename ciam-session-utils to school-session-utils~~
- ~~Support a BOM approach for school-boot~~
- ~Analyze dependency try to ensure only 1 version of spring is supported~
- ~~README for each module~~
- ~~Feign support + (optional) autoconfiguration framework~~
- ~~Configuration options for starter exposed in yml?~~
- Snyk issues
- Support for Integration tests
- ~~Add words about manually adding a logback.xml to the resources folder~~
- ~~Configurable developer message on the SchoolErrorResponse (i.e. be able to turn it off)~~
- ~~Standardize default error messages for SchoolExceptions when no message is provided~~
- Tests!
- ~~Configurable logback.xml JSON vs text~~
- ~~Split logging into its own module?~~
- Common config prop approach for all modules
- ~~Add optional ascii art support for startup banner~~
- ~~Logging - more focused MDC / optional MDC~~
- Feign configuration options
- Logging request / response bodies in the main message (not just the MDC). This can be solved with custom pattern formatting with %X logback function
- Include screenshots of each log type in the logging README
- Web starter -> include version endpoint (configurable location, with sensible default)
- Web starter -> commit hash endpoint (configurable on/off)
- ~~SchoolLoggingConfig -> Analyze why we exclude /actuator~~
- Configuration of actuator that will meet our security requirements 
- Swagger
- !!!GSON Customization in web-starter and/or gson module !!!
- School Boot actuator - optional config to autoconfigure the Spring Actuator? 
- Investigate building a parent pom to have greater inheritance from parent to child (plugins)
- School Boot actuator - make the entire module/configuration conditional on if Spring Actuator is present and enabled
- ~~Look at streamlining the way that the RestControllerAdvice components are registered for Exception and tracing in web (similar to actuator)~~
- Rename all Configs to 'Auto' config, and add metadata support for the auto config. Do I want each module to have its own standalone autoconfig approach, or is the autoconfigure specifically supplied by the web-starter?
- ~~Configuration metadata properties~~
- Move all Spring configs into the web-starter, or make each one an auto config by itself
- Analyze Logback and Janino versions and ensure they are updated to latest versions


## Options to make configurable
1. `school.boot.error.includeDeveloperMessage` - default is `true`
2. ~~`school.boot.error.includeStackTrace` - default is `true~~
3. ~~`school.boot.logging.enabled` - default is `true` - set to false if you want to provide your own logging config in logback.xml~~
4. ~~`school.boot.logging.preset` - default is `text`~~
5. ~~Logging - colors on/off~~
6. ~~Logging - include MDC~~
7. ~~Logging - include Logger~~
8. ~~Logging - fully custom configurable/pluggable pattern~~