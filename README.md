# School Boot

[![Build Status](https://jenkins-source.cengage.info/buildStatus/icon?job=MTSBOOT%2Fschool-boot%2Fmaster)](https://jenkins-source.cengage.info/job/MTSBOOT/job/school-boot/job/master/)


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

1. REST APIs should be built using Spring MVC web framework (not JaxRS)
2. API should throw 401 for unauthorized access, and 403 for forbidden access. 
3. UI should handle the 401/403 login redirect flows
4. Avoid using a custom context path (such as /api) for our Spring Boot backends
5. Trace IDs should be included in all web responses as a header (success or error)
6. Trace IDs should be included in all web exception responses
7. Runtime container REST API code should throw School Boot exceptions for standard Web-related errors
   - 400 BadRequestException
   - 401 UnauthorizedException
   - 403 ForbiddenException
   - 404 NotFoundException
   - 500 InternalErrorException
   - 502 BadGatewayException
8. Normal Java runtime errors, such as NullPointerExceptions or IllegalArgumentExceptions can/should get thrown where appropriate; should be handled as 500s with reasonable messaging
9. Feign should be used when building integrations with third party services
10. If there is an error during a Feign client integration with an upstream server, it should be captured and wrapped in a 502 BadGatewayException
    - Handled automatically by the FeignErrorDecoder
11. When configuring Feign clients, only configure the baseUrl of the service you are integrating with; the service 'path' should be considered part of the source code
    - This will prevent duplicating the same base URL if there are multiple services mounted there
    - This creates a common standard for how we configure Feign clients, rather than have some arbitrary amount of service the path params in config and then some in code
    - If the 'path' needs to be updated, a source code change is required (for example, upgrading from /v2 to /v3)