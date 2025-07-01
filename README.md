# School Boot
This project is a set of simple opinionated Spring Boot modules to help with basic web server
development.

It assumes the consuming application is using Spring Boot 3.x

**Features:**
- Logging with trace IDs
- Standardized web exception handling (with trace IDs)
- Feign client building 
- OIDC session and User Role utilities 

### On Dependencies

All Spring dependencies in this project are [scoped as provided](https://maven.apache.org/guides/introduction/introduction-to-dependency-mechanism.html).
This means that it is expected that the consuming project provides its own Spring 3.x Dependencies.

Otherwise, this library attempts to introduce as few dependencies as possible.

## Opinions

1. API should throw 401 for unauthorized access, and 403 for forbidden access. 
2. UI should handle the 401/403 login redirect flows
3. Trace IDs should be included in all web responses as a header (success or error)
4. Trace IDs should be included in all web exception responses
5. For web application code should throw School Boot exceptions provide
6. Normal Java runtime errors, such as Null Pointer Exceptions or IllegalArgumentExceptions should get handled as 500s and wrapped in a InternalErrorException 500
7. Feign should be used when building integrations with third party services
8. If there is an error during a Feign client integration with an upstream server, that should be captured and wrapped in a 502 BadGatewayException