# Hibernate mappings, JPA queries and transaction boundaries

An entity has identity and lifecycle states. A persistence context tracks managed instances and writes detected changes at flush under its configured behavior. Flushing SQL does not mean transaction commit. Persistence context identity also does not prove that another transaction sees the same snapshot. Model relationships with clear ownership, foreign keys and expected lifecycle. Cascades propagate ORM operations by configuration and differ from database cascades. Use an entity DTO to avoid lazy traversal after a session closes and exposing persistence details to JSON.

N+1 queries arise when a page of parent entities is read and an additional query is issued per object while navigating associations. Inspect emitted SQL or query counts. Fetch joins, projections and batching trade network round trips, memory and row multiplication. A collection fetch join can break efficient pagination or lead to more rows than expected. A two-stage query for parent IDs and then needed children is an option. Choose optimistic version checks for occasional concurrent edits and explicit locking or atomic SQL when a hot invariant requires it. Retry whole transactions only for known safe conflicts.

## Interview and revision

Distinguish eager fetch metadata and the actual number of SQL statements. Describe how flushing, committing and optimistic locking interact.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Hibernate 6.6 fetching](https://raw.githubusercontent.com/hibernate/hibernate-orm/6.6/documentation/src/main/asciidoc/userguide/chapters/fetching/Fetching.adoc)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [Spring 6.2.15 IoC introduction](https://raw.githubusercontent.com/spring-projects/spring-framework/v6.2.15/framework-docs/modules/ROOT/pages/core/beans/introduction.adoc)
