# Architecture styles

An architecture style constrains how a system is decomposed and how components communicate. It is a starting set of trade-offs, not a quality guarantee. Choose the simplest style that meets measurable quality attributes and team/operational constraints; revisit when evidence changes.

## Common styles

A layered architecture separates presentation, application/domain logic, and infrastructure. Dependencies should point inward or through stable interfaces; otherwise domain rules leak into controllers and persistence. It is easy to understand and deploy as one unit, but coarse layers can become pass-throughs or shared-database coupling.

A modular monolith deploys one process while enforcing bounded modules, explicit APIs and ownership. It retains simple transactions and operations while enabling independent reasoning; module boundaries need automated dependency checks and data ownership, not just package names. Microservices add independently deployed services, network failure, distributed ownership and platform overhead. Use them when independent scaling/release/security/team boundaries justify those costs, and plan discovery, observability, compatibility, data migration, and on-call ownership.

Hexagonal (ports and adapters) isolates domain decisions behind ports; adapters translate HTTP, database, queue or vendor APIs. It improves test substitution and protects domain logic from infrastructure, but unnecessary abstraction can obscure simple flows. Event-driven architecture decouples producers and consumers in time, supports fan-out and asynchronous work, and introduces eventual consistency, duplicate delivery, schema evolution, replay and tracing requirements.

CQRS separates command handling from query models where write/read needs diverge; it may create projection lag and duplicated state. Event sourcing stores domain events as the source of truth; it requires event versioning, replay discipline, snapshots and correction strategy, and is not equivalent to logging every change. Serverless, peer-to-peer, and client-server styles are selected for their respective elasticity, topology, control, and failure tradeoffs rather than fashion.

## Selection method

1. State functional boundaries, load shape, availability, latency, consistency, security and recovery requirements.
2. Identify independent change/scaling/team/security boundaries and transaction invariants.
3. Compare candidate styles against coupling, failure isolation, deployment, data ownership and operational maturity.
4. Draw runtime and deployment views; mark synchronous calls, queues, stores, trust zones and failure paths.
5. Record decision, alternatives, assumptions, consequences and revisit triggers in an ADR.
6. Validate the riskiest assumption with a vertical slice or fault/latency experiment.

## References

- [C4 model](https://c4model.com/)
- [AWS microservices guidance](https://docs.aws.amazon.com/whitepapers/latest/microservices-on-aws/microservices-on-aws.html)
- [Martin Fowler on microservices](https://martinfowler.com/articles/microservices.html)
- [Microsoft architecture styles](https://learn.microsoft.com/en-us/azure/architecture/guide/architecture-styles/)
