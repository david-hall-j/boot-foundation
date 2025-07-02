# School Boot TODO

- ~~Rename ciam-session-utils to school-session-utils~~
- ~~Support a BOM approach for school-boot~~
- ~Analyze dependency try to ensure only 1 version of spring is supported~
- ~~README for each module~~
- ~~Feign support + (optional) autoconfiguration framework~~
- ~~Configuration options for starter exposed in yml?~~
- Snyk issues
- Support for Integration tests
- Add words about manually adding a logback.xml to the resources folder
- ~~Configurable developer message on the SchoolErrorResponse (i.e. be able to turn it off)~~
- ~~Standardize default error messages for SchoolExceptions when no message is provided~~

## Options to make configurable
1. `school.boot.error.includeDeveloperMessage` - default is `true`
2. `school.boot.error.includeStackTrace` - default is `true`