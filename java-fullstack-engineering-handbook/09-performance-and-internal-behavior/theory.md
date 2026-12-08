# Persistence Performance and Internal Behavior

ORM performance is shaped by persistence-context identity, dirty checking, flush timing, SQL generation, fetch plans, batching, caches and database behavior. This chapter focuses on JPA/Hibernate behavior that affects performance and correctness. Measure SQL and allocation under representative workload; never infer database work from Java method count alone.

## Persistence context and flush

A persistence context tracks managed entities and identity within a unit of work. Dirty checking can inspect many managed objects at flush/commit, so keep contexts bounded. Flush synchronizes pending changes with SQL but is not a commit. Queries may trigger flush depending on mode. N+1 queries can arise from lazy association traversal. Fetch joins can duplicate root rows and interact with pagination; use DTO projections or bounded two-step fetching when needed.

## Batching and caches

JDBC batching can reduce round trips but depends on driver settings and identifier strategy. Batch inserts/updates and clear the persistence context for large jobs to bound memory. First-level cache is scoped to persistence context; second-level/query caches require invalidation and correctness configuration. A cache hit does not remove consistency concerns. Avoid cache use for mutable or highly shared data without a clear invalidation model.

## Plans and measurement

Capture SQL, bind types, query counts, rows, plans, lock waits and p95/p99 latency. Compare warm/cold behavior and realistic cardinality. Avoid logging sensitive bind values. Tune fetch size, batch size and indexes experimentally. The local fixture calculates a bounded batch plan only; it does not run Hibernate or a JDBC driver. References: [Hibernate batching](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html#batch), [Hibernate persistence context](https://docs.jboss.org/hibernate/orm/current/userguide/html_single/Hibernate_User_Guide.html#pc), [JPA specification](https://jakarta.ee/specifications/persistence/).
