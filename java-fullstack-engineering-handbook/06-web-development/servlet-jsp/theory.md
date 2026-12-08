# Java Servlets and JSP

Servlets and JavaServer Pages are server-side web technologies built on the Jakarta Servlet API. A servlet container manages lifecycle, routing, request/response objects, sessions, filters and listeners. JSP is translated into a servlet and is best kept as a view template; business rules belong in application/service code. This chapter covers lifecycle, request scope, sessions, filters, dispatch, JSP Expression Language, escaping, errors, deployment and migration concerns.

## Container lifecycle and concurrency

The container creates and initializes servlet instances, dispatches concurrent requests, then destroys instances during shutdown. A servlet is usually shared across requests, so request-specific mutable fields are unsafe. Keep request state local or in a scoped abstraction. Configure thread pools and request limits at the container boundary. Close application-owned resources in lifecycle hooks, but let the container manage request/response objects.

## Routing, filters and sessions

Use filters for cross-cutting concerns such as authentication, correlation IDs, compression and security headers. Keep authorization checks close to the protected operation as well. Use explicit HTTP methods, status codes, content types and cache headers. Session identifiers are bearer credentials: require secure cookies, HttpOnly, SameSite policy, rotation after authentication and bounded inactivity. Do not store secrets or large objects in session state. CSRF defenses are needed for cookie-authenticated state changes.

## JSP and safe rendering

JSP pages should render already prepared view models; avoid Java scriptlets and persistence calls in templates. Escape untrusted text for the output context, and do not mistake HTML escaping for JavaScript or URL escaping. Validate input on the server and enforce authorization independently of UI state. Error pages should not expose stack traces or internal paths. For modern applications, compare Servlets/JSP with template engines and REST plus a client frontend based on team/runtime constraints.

References: [Jakarta Servlet specification](https://jakarta.ee/specifications/servlet/), [Jakarta Server Pages](https://jakarta.ee/specifications/pages/), [OWASP XSS prevention](https://cheatsheetseries.owasp.org/cheatsheets/Cross_Site_Scripting_Prevention_Cheat_Sheet.html), [OWASP Session Management](https://cheatsheetseries.owasp.org/cheatsheets/Session_Management_Cheat_Sheet.html). No servlet container is installed, so the examples are source/configuration review only.
