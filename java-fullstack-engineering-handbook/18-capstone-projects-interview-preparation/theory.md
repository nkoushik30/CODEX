# Java Full Stack Capstone and Interview Preparation

## Capstone: multi-tenant service booking platform

Build a production-style booking system using Java 21, Spring Boot, PostgreSQL, a browser client and a documented deployment path. Roles include customer, provider and operator. Core flows: registration/authentication, provider availability, search, booking/reschedule/cancel, payment authorization, notifications, audit and operator reporting. State non-goals and use synthetic data only.

### Requirements and architecture

Define tenant isolation, authorization, booking uniqueness/overlap, idempotent payment, time zone, cancellation policy, availability/search freshness, SLO, retention, audit, rate limits and recovery. Use layered/modular boundaries: API, application/domain, persistence/integration, frontend. Model booking lifecycle as explicit state machine. PostgreSQL transaction/constraint protects overlapping reservation; use optimistic version and idempotency key. Outbox publishes booking/payment events; consumers use inbox dedup. External payment provider is adapter and saga state reconciles ambiguous outcomes. Search/availability read model may be stale with visible freshness contract. Include sequence/context/container diagrams.

### Implementation milestones

1. Repository, JDK/build pinning, CI, formatting, static checks and architecture README.
2. Domain entities/value objects, validation and migrations; unit tests for invariants.
3. REST API, OpenAPI, auth/roles, error contract, pagination and idempotency.
4. JPA/JDBC persistence, indexes, transactions, concurrency tests and seed data.
5. Frontend forms/accessibility, error/empty/loading states and API integration.
6. Security review, input/output encoding, CSRF/CORS policy, secret handling and dependency scan.
7. Integration/contract tests, Docker runtime, observability, SLO dashboards and structured logs.
8. Load test, failure injection, backup/restore drill and deployment/rollback documentation.

### Acceptance and portfolio evidence

Publish source, architecture decisions, ADRs, threat model, API spec, ER diagram, runnable local setup, test report, benchmark protocol/results, known limitations, demo data and screenshots. Do not claim scale/security/availability without evidence. State Java/Spring/DB versions and exact commands. Add one meaningful feature extension and issue log.

## Interview preparation

For coding: clarify constraints, explain data structure/complexity, test boundaries and narrate tradeoffs. For Java: collections/equality, generics, streams, memory model, executors, JVM/GC. For backend: transactions/isolation, REST/security, JPA N+1, cache, messaging and deployment. For system design: clarify, estimate, API/model, baseline, bottlenecks, reliability/security/operations, tradeoffs. Practice STAR examples with role, action, measurable outcome and lesson. Maintain honest project contributions and explain failures.

## References

- [Spring Boot reference](https://docs.spring.io/spring-boot/reference/)
- [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/)
- [OpenAPI](https://spec.openapis.org/oas/latest.html)
- [Java 21 documentation](https://docs.oracle.com/en/java/javase/21/)
