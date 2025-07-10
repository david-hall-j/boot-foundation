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

1. API should throw 401 for unauthorized access, and 403 for forbidden access. 
2. UI should handle the 401/403 login redirect flows
3. Avoid using a custom context path (such as /api) for our Spring Boot backends
4. Trace IDs should be included in all web responses as a header (success or error)
5. Trace IDs should be included in all web exception responses
6. Runtime container REST API code should throw School Boot exceptions for standard Web-related errors
   - 400 BadRequestException
   - 401 UnauthorizedException
   - 403 ForbiddenException
   - 404 NotFoundException
   - 500 InternalErrorException
   - 502 BadGatewayException
7. Normal Java runtime errors, such as NullPointerExceptions or IllegalArgumentExceptions can/should get thrown where appropriate; will be handled as 500s
8. Feign should be used when building integrations with third party services
9. If there is an error during a Feign client integration with an upstream server, that should be captured and wrapped in a 502 BadGatewayException
   - Handled automatically by the FeignErrorDecoder