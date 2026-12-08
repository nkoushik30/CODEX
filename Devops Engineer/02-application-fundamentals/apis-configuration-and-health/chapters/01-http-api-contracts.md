# HTTP API contracts and service behavior

**Priority:** P0 · **Prerequisites:** HTTP, JSON and client/server basics. **Goal:** design an API contract clients can use safely across deployments and failures.

## Contract components

An HTTP API contract defines resources/operations, methods, paths, request/response schema, status codes, headers, authentication, authorization, error format, pagination, rate limits, compatibility and versioning. Document idempotency and retry semantics. A JSON body shape is not enough: clients also need timeout behavior, partial failure and deprecation policy.

HTTP methods have semantics: GET retrieves representation and should be safe; PUT typically replaces a resource and is idempotent; POST often creates or triggers processing and may not be idempotent; DELETE requests removal and should define repeated-call behavior. Actual APIs sometimes differ, so document implementation and client expectations. Do not retry non-idempotent operations blindly after a timeout.

## Validation and errors

Validate authentication/authorization and input at the boundary. Limit body size, nesting depth, list length and query complexity. Reject invalid values with stable error schema and correlation ID. Avoid returning stack traces, internal hostnames, tokens or sensitive existence information. Use status codes consistently but don't assume every client interprets them perfectly. Distinguish client error, dependency failure, rate limit and timeout.

## Authentication and authorization

Authentication verifies identity; authorization checks action/resource scope. Use TLS, short-lived credentials/tokens where appropriate, validate issuer/audience/signature/expiry, and enforce authorization on every request. API gateways can centralize concerns, but backend services still need trust-boundary decisions. Never trust user/tenant IDs solely because the client supplied them.

## Compatibility and versioning

Prefer backward-compatible additive changes, tolerant readers and explicit deprecation windows. Removing/renaming fields or changing semantics can break consumers even when schema remains valid. Versioning may use URL/header/media type; choose one and document. Support schema migration and consumer testing. Unknown fields should be handled consistently; silently ignoring a critical field may be unsafe.

## Practical tasks

1. Write an OpenAPI-like contract for a ticket API, including success/errors, auth, pagination, idempotency and limits.
2. Test backward compatibility when adding a field and breaking behavior when changing meaning.
3. Implement request-size and enum validation with sanitized errors and correlation ID.
4. Simulate a POST timeout-after-commit and design idempotency behavior.

## References

[RFC 9110 HTTP semantics](https://www.rfc-editor.org/rfc/rfc9110), [OpenAPI specification](https://spec.openapis.org/oas/latest.html), and [OWASP API Security](https://owasp.org/www-project-api-security/). External pages could not be fetched because of HTTP tunnel 403; current standard revisions were not verified.
