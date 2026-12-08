# APIs, configuration and health

**Priority:** P0 · **Goal:** define stable service interfaces and safe runtime behavior.

## HTTP APIs

An API contract defines routes, methods, request/response schemas, authentication, authorization, errors and compatibility expectations. REST commonly models resources with HTTP semantics, but “REST” is not simply JSON over HTTP. Use appropriate status codes, validate input at the boundary, bound request size and time, and make retries safe only where semantics permit. API gateways can centralize routing, auth, quotas or telemetry, but add a policy and availability dependency.

Authentication establishes identity; authorization decides whether that identity may perform an action. Apply least privilege and do not trust a client-provided user or role claim without validating its source and signature.

## Configuration and secrets

Separate configuration from code and distinguish deployment configuration from secret material. Validate required settings at startup, provide safe defaults, document precedence, and avoid logging values. Prefer managed secret stores or workload identity over long-lived embedded credentials. Rotate credentials and scope them to the smallest task.

## Health checks

- **Liveness:** whether the process should be restarted; do not make it fail merely because a downstream dependency is briefly unavailable.
- **Readiness:** whether it should receive new traffic, considering initialization and critical dependencies.
- **Startup:** protects slow initialization from premature liveness failures where supported.

Health probes need bounded timeouts and should not create load spikes. A process responding to a health route is not proof of end-to-end user success.

## Practical work

1. Define a versioned API contract with success and error examples and input validation.
2. Add startup configuration validation and prove secrets never appear in logs.
3. Implement distinct readiness and liveness semantics; simulate a slow dependency.

## References

HTTP semantics, RFC 9110: <https://www.rfc-editor.org/rfc/rfc9110> · OWASP API Security: <https://owasp.org/www-project-api-security/>

See [HTTP API contracts and service behavior](chapters/01-http-api-contracts.md) for request, error and compatibility design.

See [health checks and runtime configuration](chapters/02-health-checks-and-runtime-configuration.md) for readiness and safe config rollout.
