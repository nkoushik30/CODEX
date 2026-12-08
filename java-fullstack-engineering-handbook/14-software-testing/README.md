# Java and frontend testing strategy

Test properties at the cheapest boundary that actually verifies them. Unit tests cover deterministic domain logic, integration tests cover real serialization, security filters and persistence, while end-to-end tests cover key browser journeys and deployment wiring. Mock collaborators to drive branch and failure behavior, not framework internals. Use a local database or Testcontainers to exercise the real dialect where constraints, isolation or migrations matter. H2 smoke tests help with integrated Java flow and do not certify full PostgreSQL behavior.

Write tests with readable setup, action and assertion. Assert outputs, failure classifications and persistent postconditions. Use fixed clocks, synthetic data, short deadlines and deterministic concurrency fixtures. React Testing Library exercises outcomes through semantics where possible, while Playwright can assert navigation and user-visible failures. Coverage is evidence about executed code paths. It does not measure test correctness. Inspect flakes by identifying shared state, repeated external calls and unstable selectors.

## Interview and revision

Explain which bug could slip through 100% unit coverage when migrations and database constraints are evaluated only in integration.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [Hibernate 6.6 fetching](https://raw.githubusercontent.com/hibernate/hibernate-orm/6.6/documentation/src/main/asciidoc/userguide/chapters/fetching/Fetching.adoc)
