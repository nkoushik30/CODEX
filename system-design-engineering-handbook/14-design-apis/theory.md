# System Design Step 3: Design APIs

APIs define capabilities and contracts between clients and services. Design around use cases/resources, state transitions, authorization, idempotency, errors, pagination, versioning and operational limits. An API is a compatibility surface whose semantics matter more than transport alone.

## HTTP and resource modeling

Use resource-oriented URIs and HTTP methods consistently: GET safe/idempotent, PUT replace/idempotent, PATCH partial update semantics, POST create/action (not automatically idempotent), DELETE semantics. Status codes reflect outcome, with stable machine-readable error schema, correlation ID and retryability guidance. Validate input, size limits, content type and field constraints. Distinguish authentication (identity) from authorization (allowed action on resource). Avoid exposing internal database models or trusting client-supplied tenant ownership.

## Idempotency and concurrency

For retryable creation/payment operations, accept idempotency key scoped to principal/operation and persist request hash/result/expiry atomically with side effect. Reuse key with different payload should reject. Optimistic concurrency uses ETag/version and conditional update (If-Match); define conflict response and merge behavior. Rate limit by tenant/user/resource and return retry-after. Pagination should be stable under concurrent changes: cursor/keyset generally avoids offset cost/duplication but requires deterministic sort and opaque integrity-checked cursor. Bound page size and fields/filter complexity.

## Versioning and evolution

Prefer compatible additive changes; define required/optional/default fields and unknown-field behavior. Version URL/header/schema only when compatibility cannot be maintained. Deprecate with usage metrics, notice and removal date. For async APIs define schema registry/compatibility, delivery, ordering, error/replay and correlation. OpenAPI/protobuf contracts should be reviewed and tested. Contract tests cover provider/consumer assumptions.

## References

- [RFC 9110 HTTP Semantics](https://www.rfc-editor.org/rfc/rfc9110)
- [OpenAPI Specification](https://spec.openapis.org/oas/latest.html)
- [Google API design guide](https://cloud.google.com/apis/design)
