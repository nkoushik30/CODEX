# Servlets and JSP scenario solutions

## Scenario 1

Move identity to request-scoped immutable context; never store request-specific state in shared servlet instance fields.
## Scenario 2

Use output-context escaping, such as c:out for HTML text; avoid raw expressions and validate CSP/security headers separately.
## Scenario 3

Rotate session ID on authentication, set secure cookie flags and invalidate prior unauthenticated state.
## Scenario 4

Add authorization near the protected use case, including object-level access checks; a valid identity is not permission.
## Scenario 5

Return a generic safe response with correlation ID; log restricted diagnostics server-side and test no internal details leak.
