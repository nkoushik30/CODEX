# Spring MVC task solutions

1. **Expected approach:** Use a purpose-built DTO with an allowlist of mutable fields and map explicitly to the application operation.
2. **Expected approach:** Validate boundary syntax, translate domain and validation failures into explicit status/body and avoid leaking internals.
3. **Expected approach:** Exercise produces/consumes variants and assert successful and 406/415 error contracts.
4. **Expected approach:** Resolve resource ownership in the use case and reject unauthorized IDs; controller authentication alone is not sufficient.
5. **Expected approach:** Return a versioned response DTO, prevent sensitive/lazy fields leaking and add serialization tests.
6. **Expected approach:** Enable CSRF defenses for cookie-authenticated mutations; restrict CORS origins/methods independently.
7. **Expected approach:** Assert exact status, stable error representation and no stack trace/internal data.
8. **Expected approach:** Use ingress/container size limits and client deadlines with an end-to-end budget and observability.
9. **Expected approach:** Delegate business decisions to an application service and keep transport binding/mapping in controller.
10. **Expected approach:** Return safe error ID/message and log sanitized details with correlation context.
11. **Expected approach:** Use explicit fetch/query projection and assert bounded query count in integration tests.
12. **Expected approach:** The local Java model validates DTO allowlisting only; it does not run Spring MVC, security filters or a container.
