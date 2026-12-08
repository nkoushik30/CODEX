# Advanced Microservices Patterns

Microservices make independently owned capabilities communicate across unreliable boundaries. Patterns solve specific failure/consistency problems; each adds operational cost. Begin with domain ownership, a clear service contract and failure budget before adding patterns.

## Reliable changes across boundaries

The transactional outbox writes business state and an event row in the same local database transaction. A publisher later sends the event; a crash between publish and marking delivered can duplicate it, so consumers need stable event IDs and inbox/idempotency handling. CDC can relay the outbox but needs monitoring and replay controls. A saga coordinates a multi-service workflow through local transactions and compensating actions; compensation is a new business action, not time reversal. Decide choreography versus orchestration based on visibility, coupling and workflow complexity. Model timeout, retry, duplicate, late reply, cancellation and human remediation explicitly.

## Traffic and evolution

Use API gateway for edge routing/policy, service discovery for dynamic locations, circuit breakers for fail-fast dependency protection, bulkheads for resource isolation, and bounded retries with deadlines and jitter. Retries can multiply traffic across layers and only help classified transient failures under idempotent semantics. Rate limits and load shedding protect scarce dependencies. Cache only with an explicit freshness/invalidation contract. Strangler migration routes a bounded capability from legacy to replacement and requires data ownership and rollback strategy.

Version APIs/events for compatible rollout; expand/contract schema changes and tolerate old/new producers and consumers during deployment. Observability requires trace context propagation, low-cardinality metrics, structured redaction-safe logs and correlation IDs. Service mesh can centralize traffic policy but does not remove application-level business semantics or failure analysis.

## References

- [AWS transactional outbox pattern](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html)
- [Azure saga pattern](https://learn.microsoft.com/en-us/azure/architecture/patterns/saga)
- [OpenTelemetry](https://opentelemetry.io/docs/)
