# PostgreSQL and MySQL for Java applications

PostgreSQL and MySQL are relational database engines with overlapping SQL and distinct type, locking, indexing, replication, DDL and operational behavior. Portability is a tested contract, not an assumption based on similar syntax. This chapter compares transaction isolation, indexes, identity generation, JSON, upsert, collations, migrations, connection pools, backups and observability. The included scripts are review examples; these engines are not installed in this validation environment, so their execution remains unverified.

## Transaction and storage differences

PostgreSQL uses MVCC snapshots and offers configurable isolation including serializable with possible serialization failures. MySQL's InnoDB also uses MVCC and row locking, with isolation and gap/next-key lock behavior that depends on engine/version and query/index path. PostgreSQL's vacuum reclaims obsolete versions; MySQL InnoDB purge/undo cleanup has different internals. A generic phrase like “repeatable read” is not enough to infer identical anomalies. Test concurrent invariants on the target version and schema.

Both support B-tree indexes and transactions, but DDL, online index operations, partial/functional indexes, generated columns, JSON operators and optimizer behavior differ by release. PostgreSQL supports partial indexes; MySQL has different generated/functional index capabilities and restrictions. Type coercion, collations, timestamp behavior and NULL ordering can change results. Use explicit types, collation, time zone and ordering.

## Java integration and migrations

Use JDBC prepared statements, bounded connection pools and transaction scopes. Do not share Connection instances across concurrent requests unless the driver explicitly supports that usage. Return connections in `finally`/try-with-resources, configure validation and timeouts, and monitor pool wait separately from query time. Retries for serialization/deadlock failures must repeat the complete idempotent transaction and avoid repeating nontransactional side effects.

Migrations should be versioned and tested from empty and prior production-like schemas. Use expand/backfill/contract for mixed application versions. Large index builds, table rewrites and locks can affect availability. Backups require restore drills; replication is not a backup. Define RPO/RTO, verify point-in-time recovery, and test failover with application pool reconnect behavior.

## Portability matrix and evidence

Maintain a matrix for syntax, constraints, isolation, locking, JSON, pagination and migration operations. Run shared repository contract tests on exact PostgreSQL/MySQL versions, then engine-specific concurrency and EXPLAIN/load tests. The local SQLite fixtures elsewhere in this handbook are not substitute evidence. [PostgreSQL docs](https://www.postgresql.org/docs/current/), [MySQL 8.4 reference manual](https://dev.mysql.com/doc/refman/8.4/en/), [JDBC transactions](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/java/sql/Connection.html).
