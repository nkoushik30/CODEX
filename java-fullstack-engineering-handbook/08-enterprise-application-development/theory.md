# Enterprise Application Development

Enterprise applications coordinate domain rules, persistence, external systems and user-facing contracts. Architecture should make transactions, ownership, failure and change boundaries visible. This chapter covers layered architecture, dependency inversion, application services, domain invariants, DTO mapping, validation, transaction scope, external integrations, configuration, modularity and operational readiness.

## Layers and dependency direction

A presentation layer handles transport binding and response mapping. Application services coordinate use cases and transaction boundaries. Domain types encode business rules without depending on web/database frameworks. Infrastructure implements ports for storage, messaging and external providers. Dependencies should point toward stable application/domain contracts. Avoid both anemic pass-through layers and giant service classes; let the use case own orchestration while domain objects protect cohesive invariants.

## Transactions and external effects

Keep a local database transaction short and explicit. Enforce correctness with constraints and conditional updates. A transaction cannot usually include a remote payment/email/queue atomically; use outbox/inbox, idempotency and a saga/compensation policy. Define timeouts, retries and ambiguous outcomes. Configuration and secrets should be externalized, validated at startup and observable without exposing secret values.

## Testing and delivery

Unit-test domain rules, test application use cases with controlled ports, and integration-test persistence/migrations/security on the real engine/framework. Contract-test external adapters. Add health/readiness checks, structured logs, trace IDs, metrics and graceful shutdown. Design compatible migrations and immutable artifacts for rollout. The local example compiles a framework-free application service contract; it does not validate Spring transaction or provider integration. References: [12-factor config](https://12factor.net/config), [Spring Boot reference](https://docs.spring.io/spring-boot/reference/), [AWS transactional outbox](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/transactional-outbox.html).
