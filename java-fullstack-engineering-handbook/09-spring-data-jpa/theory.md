# Spring Data JPA

Spring Data JPA reduces repository boilerplate while preserving JPA provider and database behavior. Repository abstractions do not remove the need to understand query plans, transactions, entity lifecycle or fetch strategy. This chapter covers repository interfaces, derived queries, `@Query`, projections, pagination, specifications, transaction boundaries, locking, auditing, migrations and testing.

## Repository queries and result shape

Use derived method names for simple stable predicates; explicit JPQL/native queries for complex joins or measured hot paths. Projections can limit selected columns and avoid serializing entity graphs. Pageable queries require stable ordering and bounded size. Specifications/criteria help compose filters but can generate expensive SQL. Inspect the emitted SQL and actual target-engine plan. Avoid returning unbounded collections from service endpoints.

## Transactions and locking

Place transaction boundaries around application use cases, not arbitrary repository calls. Understand read-only hints and propagation in the deployed framework version. Optimistic locking with `@Version` detects stale updates; pessimistic locks consume concurrency and require timeout/deadlock handling. A transaction annotation only works when invocation crosses the relevant proxy boundary. Keep network calls outside database locks, use constraints for uniqueness and make retries idempotent.

## Testing and migrations

Use repository slice tests for mapping/query shape, then integration tests against the production database engine/version for isolation, dialect, migration and plan behavior. Embedded databases can differ materially. Manage schema with versioned migrations rather than relying on ORM auto-update for production. References: [Spring Data JPA reference](https://docs.spring.io/spring-data/jpa/reference/), [Hibernate query guide](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html), [Flyway](https://documentation.red-gate.com/flyway).

The local Java fixture defines repository/page contracts without Spring dependencies. It verifies Java API shape only; no JPA provider or Spring Data repository was started.
