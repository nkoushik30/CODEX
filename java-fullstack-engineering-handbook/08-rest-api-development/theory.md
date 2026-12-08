# REST API Development

A production API is a contract for resources, state transitions, errors, security and compatibility. REST-style HTTP uses resource identifiers, standard methods/status codes and representations; it does not mean every endpoint must be CRUD. This chapter covers resource modeling, idempotency, validation, pagination, versioning, caching, authentication, authorization, error formats, OpenAPI and observability.

## Resource and method semantics

Use nouns for resource paths and HTTP methods for operation intent. GET should be safe; PUT and DELETE are idempotent in effect by contract; POST is not automatically idempotent. For retries of a non-idempotent operation, accept an idempotency key and persist the outcome. Use ETags/conditional requests to prevent lost updates where appropriate. Define status codes and Location/ETag headers consistently.

## Contracts and reliability

Validate request size, content type, syntax and domain constraints. Return stable machine-readable errors without internal stack details. Pagination must be bounded and stable under concurrent inserts; cursor pagination often needs a unique sort key. Version API behavior deliberately and maintain compatibility during rollout. OpenAPI should describe schemas, auth, errors and examples, then be checked against implementation. Set timeouts and retry policy for downstream calls; expose request ID, latency and outcome.

## Security and operations

Authenticate identity, authorize every resource/action and prevent object-level access bugs. Use TLS, rate limits and request limits; redact sensitive data from logs. CORS controls browser access only. Cache policy must match privacy and consistency requirements. The local Java fixture checks identifier validation, idempotency-key shape and bounded pagination values; it is not an HTTP server. References: [RFC 9110 HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110), [RFC 9457 Problem Details](https://www.rfc-editor.org/rfc/rfc9457), [OWASP API Security](https://owasp.org/www-project-api-security/).
