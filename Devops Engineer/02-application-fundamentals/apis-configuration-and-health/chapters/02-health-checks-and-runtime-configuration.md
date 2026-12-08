# Health checks and runtime configuration

**Priority:** P0 · **Prerequisites:** HTTP APIs and service process lifecycle. **Goal:** report service readiness accurately and change configuration safely across environments.

## Health semantics

A liveness check asks whether a process is irrecoverably stuck and should be restarted. A readiness check asks whether it should receive new traffic. A startup check can give slow initialization more time before liveness checks begin. These semantics differ; combining them into one endpoint can cause unnecessary restart loops. A process that is alive but temporarily disconnected from an optional dependency may still be healthy enough to serve degraded functionality.

Checks should be bounded, low-cost and avoid amplifying outages. A dependency-heavy liveness check can cause every instance to restart when a database is briefly unavailable. Readiness may include critical dependencies, but distinguish the service's ability to serve useful traffic from complete dependency health. Load balancer health and application user success are not identical.

## Configuration lifecycle

Configuration defines environment-dependent behavior; secrets are a protected subset. Validate required config at startup and fail with clear, nonsecret diagnostics. Document precedence, defaults, schema/version and reload behavior. Some config can hot-reload safely; other values require restart. Apply changes gradually and keep rollback state. Never log full configuration if it can contain credentials.

Use environment-specific config references and secrets managers/identity for sensitive values. Avoid baking secrets into container images or source. Protect configuration from untrusted modification; an attacker who can change endpoint or certificate settings may redirect traffic or weaken security.

## Graceful shutdown and deployment

On termination, stop accepting new work, mark unready, drain in-flight requests, flush safe buffers, close connections and exit before the orchestrator deadline. Handle repeated signals and forced termination. For streaming APIs, define what happens to partial responses. Health state should change before traffic is removed where platform integration allows.

## Practical tasks

1. Implement separate liveness/readiness endpoints on a sample service; simulate an optional dependency outage and confirm liveness remains stable.
2. Add startup config validation and prove malformed config fails without printing secrets.
3. Add graceful shutdown that stops new work and drains bounded requests; verify with a local client.
4. Design config schema migration and rollback when renaming a field.

## Assessment

1. How does readiness differ from liveness?
2. Why should liveness avoid depending on every downstream service?
3. What problem does startup probing solve?
4. What makes a health check harmful during an outage?
5. How should shutdown handle in-flight requests?
6. What should a config schema document?
7. Why avoid logging full config?
8. Which config changes require restart?
9. Why can load balancer health not prove user success?
10. How should config rollout be made reversible?

## References

[Kubernetes probes](https://kubernetes.io/docs/concepts/configuration/liveness-readiness-startup-probes/), [Twelve-Factor config](https://12factor.net/config), and [AWS Well-Architected Reliability](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html). External pages were blocked by HTTP tunnel 403; no live service was tested.
