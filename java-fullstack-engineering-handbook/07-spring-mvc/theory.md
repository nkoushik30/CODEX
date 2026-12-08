# Spring MVC

Spring MVC maps HTTP requests to controller methods through the DispatcherServlet and handler mappings. Controllers coordinate request binding, validation, application services and response rendering. Keep transport concerns at the web boundary and business invariants in the application/domain layer. This chapter covers routing, request mapping, DTOs, validation, exception handling, content negotiation, interceptors, model binding, sessions and testing.

## Request flow and controller design

The DispatcherServlet resolves a handler, binds and converts request data, invokes controller logic, then writes a response or renders a view. Use explicit HTTP method/path/consumes/produces mappings. Keep controller methods thin: validate shape, call an application service and map results/errors. Avoid binding persistence entities directly from untrusted requests. Use request/response DTOs and allowlist writable fields.

## Validation, errors and security

Apply bean validation at the boundary and translate validation/domain failures into stable status and error representations. Central exception handling should avoid leaking implementation details while preserving correlation IDs and actionable client errors. Authentication and authorization belong in a well-defined security chain; object-level permission checks still need resource context. For cookie-based sessions, address CSRF and secure cookie policy. Configure CORS narrowly; it is not an authorization mechanism.

## Testing and operations

Test request mapping, validation, serialization, status codes and security behavior through MVC slice tests, then exercise service/repository integration separately. Watch for hidden lazy-loading queries during serialization and unbounded request bodies. Set timeouts/limits at ingress and downstream clients. The local fixture is a framework-independent routing contract model; Spring itself is not executed here. References: [Spring MVC reference](https://docs.spring.io/spring-framework/reference/web/webmvc.html), [Spring validation](https://docs.spring.io/spring-framework/reference/core/validation/beanvalidation.html), [Spring Security CSRF](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html).
