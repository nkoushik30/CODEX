# Microservices Architecture

Microservices are independently deployable services organized around business capability and data ownership. Independence requires contract discipline, automation and on-call capacity; splitting a monolith without these can increase coupling while adding network and operational failure modes. A service boundary should align with a model/team change boundary, not merely a database table.

## Boundaries and data

Assign one authoritative writer for each business fact. Services own their persistence and expose changes via APIs/events rather than cross-service table writes. Queries spanning contexts use composition, API aggregation, materialized read models or a warehouse according to latency/freshness needs. Cross-service workflows use sagas/outbox/inbox and explicit reconciliation; distributed transactions are exceptional and often unavailable across heterogeneous systems. Avoid synchronous call chains on latency-critical paths; define timeouts and partial response behavior.

## Runtime and delivery

Each edge includes identity, authorization, deadlines, retry budget, schema, rate limit and observability. Service discovery, gateway, mesh and orchestration are platform choices, not boundary design substitutes. CI/CD needs contract checks, progressive rollout, health signals, rollback and backward-compatible expand/contract data changes. Autoscale on useful saturation/queue metrics and account for downstream capacity. Resilience includes bulkheads, circuit breakers, load shedding and graceful degradation.

## Organizational and operational design

Map service ownership, language/context, SLO, dependencies, data, runbook and escalation. Track golden signals, traces across async work, dependency and queue health, change failure, restore practice and cost. Security boundaries require least privilege, authenticated service identity, secret rotation, audit and data classification. Set a service-count/ownership threshold that the team can operate; modular monolith may be preferable until independent change justifies split.

## References

- [AWS microservices on AWS](https://docs.aws.amazon.com/whitepapers/latest/microservices-on-aws/microservices-on-aws.html)
- [Google Cloud microservices architecture](https://cloud.google.com/architecture/microservices-architecture-introduction)
- [Martin Fowler on microservices](https://martinfowler.com/articles/microservices.html)
