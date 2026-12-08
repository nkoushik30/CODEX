# HTTP and HTTPS practical tasks

Use RFC 9110 terminology and the helper fixture where appropriate. Compare with [worked answers](solutions/practical-tasks.md).

1. Draw a request and response, labeling start line, fields, body and representation type.
2. Classify GET, PUT, DELETE, POST and PATCH by safe/idempotent semantics.
3. Design a POST idempotency-key contract for payment creation, including key retention and replay response.
4. Map 201, 202, 204, 304, 401, 403, 409, 429, 503 and 504 to distinct client behavior.
5. Define connect, response and overall deadlines for a dependency call.
6. Design bounded exponential backoff with jitter and Retry-After handling.
7. Explain why a timeout after a write may leave the commit outcome unknown.
8. Configure a cache key and validators for language-varying public content.
9. Review whether a response containing user data may enter a shared cache.
10. Trace TLS certificate validation and specify safe certificate rotation evidence.
11. Locate TLS termination hops and decide where backend encryption is needed.
12. Propose an observability record that excludes credentials and sensitive bodies.
