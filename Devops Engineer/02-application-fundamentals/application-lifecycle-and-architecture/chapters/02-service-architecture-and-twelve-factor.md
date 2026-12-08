# Service architecture, statelessness and Twelve-Factor practices

**Priority:** P0 · **Prerequisites:** HTTP and application lifecycle. **Goal:** design an application boundary that can be configured, scaled and deployed without relying on a single machine's hidden state.

## Client/server and service boundaries

A client sends a request to a server over a protocol; the server validates identity/input, applies business logic and may call data stores or other services. A monolith packages multiple capabilities in one deployable unit. It can simplify transactions, local development and operations, but modules may become tightly coupled and scale together. Microservices can allow independent ownership/deployment, but introduce network latency, partial failure, distributed data ownership, observability and deployment complexity. Split by stable business capability and team ownership, not trend.

A service boundary should have an explicit contract: request/response schemas, authentication, authorization, error semantics, timeout, retry/idempotency behavior, version compatibility and availability expectations. API gateways and reverse proxies can centralize routing/policy but are additional dependencies and potential bottlenecks.

## Stateless and stateful behavior

A stateless request handler does not depend on process-local state surviving between requests; durable state is stored in a database/object store or an explicit session service. This allows instances to be replaced and load-balanced. It does not mean the application has no state. Caches and local temporary files are ephemeral and must tolerate loss. Stateful services require deliberate placement, replication, backup, consistency and recovery.

Sessions can use signed/encrypted cookies or server-side stores; keys and expiry matter. Do not put sensitive data in readable client tokens. Sticky sessions reduce flexibility and can hide local-state coupling. Background jobs and queues need idempotency because delivery may repeat.

## Twelve-Factor concepts

Twelve-Factor guidance encourages one codebase, explicit dependencies, config in environment, backing services as attached resources, build/release/run separation, stateless processes, port binding, concurrency, disposability, dev/prod parity, logs as event streams and admin tasks as one-off processes. These are useful heuristics, not universal laws. Environment variables are convenient but may leak through process inspection; use a secret manager/identity system for secret values. Strict dev/prod parity can be limited by cost/compliance, so document differences and test the risky boundaries.

## Resilience and health

Set timeouts on dependency calls; retries must be bounded and safe. A circuit breaker can stop repeated calls to a failing service, while rate limiting protects capacity. Graceful shutdown stops accepting new work, completes/cancels in-flight requests within a deadline and closes connections. Health endpoints should distinguish process liveness from readiness to serve; don't make liveness depend on every downstream system or restart storms can result.

## Practical tasks

1. Draw a request/data flow for a monolith and a proposed service split; include trust/failure boundaries and operational costs.
2. Refactor a local handler to store durable state externally or in a local test database; restart the process and confirm state behavior.
3. Add bounded dependency timeouts, idempotency and graceful shutdown to a sample service.
4. Compare a local session approach and stateless token/session-store approach, including security and invalidation trade-offs.

## References

[Twelve-Factor App](https://12factor.net/), [AWS Well-Architected Reliability Pillar](https://docs.aws.amazon.com/wellarchitected/latest/reliability-pillar/welcome.html), and [Martin Fowler microservices](https://martinfowler.com/articles/microservices.html). Network requests returned HTTP tunnel 403; external claims were not independently checked.
