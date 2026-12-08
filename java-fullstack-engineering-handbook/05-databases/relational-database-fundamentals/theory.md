# Relational database fundamentals

Relational databases store facts in relations and enforce integrity through keys, constraints and transactions. Application correctness depends on schema design, query shape, isolation, indexes and recovery behavior. This chapter covers tables/rows, keys, normalization, constraints, ACID, transactions, isolation anomalies, indexes and query plans. The lab uses Python's SQLite in-memory engine to verify selected constraints and rollback behavior; it does not stand in for PostgreSQL or MySQL semantics.

## Relations, keys and normalization

A relation has attributes and tuples; SQL tables approximate this model while allowing NULL and implementation-specific behavior. A primary key identifies rows, foreign keys enforce references, unique constraints prevent duplicate values and CHECK constraints encode row predicates. Choose stable identifiers and define nullability explicitly. First normal form rules out repeating groups; 2NF and 3NF remove specific partial/transitive dependencies under their definitions. Normalization reduces update anomalies. Denormalization can improve read shape but creates synchronization obligations.

Functional dependencies express that one attribute set determines another. Candidate keys and dependencies guide schema decomposition. Preserve lossless joins and dependencies where required. Avoid storing derived facts inconsistently. Separate entities based on ownership and lifecycle, not only current page layout. Include units, time zone, currency and status lifecycle in column semantics.

## Transactions and isolation

Atomicity groups changes; consistency means constraints remain valid; isolation controls concurrent visibility; durability depends on commit/storage guarantees. A transaction is not automatically serializable. Read committed, repeatable read and serializable semantics differ by engine. Common anomalies include dirty reads, non-repeatable reads, phantom rows and lost updates. Use row/unique constraints and conditional updates to enforce invariants at the database boundary. Handle serialization/deadlock retries as bounded whole-transaction retries with idempotent external effects.

## Indexes and query plans

Indexes trade write work and storage for lookup/navigation. B-tree indexes support ordered equality/range patterns; composite index usefulness depends on leading columns and workload. An index is not automatically used. Inspect EXPLAIN plans with realistic statistics and data volume. Avoid speculative indexes and verify write amplification, cache footprint and deployment build cost. A query returning many rows may favor sequential access even when indexed.

SQLite tests demonstrate primary/foreign/unique constraints, a transaction rollback and a simple index-supported lookup contract. They do not validate another engine's locking, planner, replication, durability or production scale. [PostgreSQL constraints](https://www.postgresql.org/docs/current/ddl-constraints.html), [PostgreSQL transaction isolation](https://www.postgresql.org/docs/current/transaction-iso.html), [SQLite transactions](https://www.sqlite.org/lang_transaction.html).
