# School Boot
This project is a set of simple opinionated spring boot modules to help with basic web server
development

**Features:**
- Logging
- Web Exception Handling (with trace IDs)
- Custom Response Header Interceptor
- OIDC Session Utilities

### On Dependencies

All Spring dependencies in this project are scoped as 'provided''

## Opinions

1. API should throw 401 for unauthorized access, and 403 for forbidden access. 
2. UI should handle the 401/403 login redirect flows