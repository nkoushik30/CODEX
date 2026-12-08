# Distributed Systems Foundations for Java Engineers

A distributed system has independent processes communicating over an imperfect network. Processes can fail independently; network delay and partitions make a slow service indistinguishable from a failed one using timeout alone. Design begins by stating invariants, consistency requirements, failure assumptions and recovery behavior.

## Resilience patterns

Timeouts bound waiting and should propagate as deadlines across calls. Retries require idempotency, bounded attempts, exponential backoff and jitter; they can amplify overload. Circuit breakers stop repeated failing calls and allow controlled probes. Bulkheads isolate resource pools so one dependency cannot consume all threads/connections. Rate limits and backpressure protect capacity. These patterns control impact but do not repair the dependency.

## Data and consistency

Replication improves availability/read capacity while introducing lag and conflicts. Partition keys shape ordering and skew. A timeout after a write leaves outcome uncertain; use idempotency keys/status lookup. Transactional outbox coordinates local DB state and message intent. Sagas use local steps and compensations across services; compensation is a new action, not rollback. State read-after-write and stale-read behavior per operation.

## Operations

Service discovery, health/readiness, graceful shutdown, distributed tracing, correlation ids and SLOs make behavior observable. Logs should omit secrets and personal payload. Trace context must cross asynchronous boundaries. Test partial failures, slow responses, duplicate delivery and recovery. References: [Google SRE: service best practices](https://sre.google/sre-book/service-best-practices/), [AWS Builders Library retries](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter/), [OpenTelemetry](https://opentelemetry.io/docs/), [Martin Kleppmann DDIA](https://dataintensive.net/).

The lab computes capped retry delays from injected jitter and rejects invalid policy; it does not call services or validate a resilience library.
