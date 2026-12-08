# Database Internals

Database internals explain why query shape, transaction duration and recovery policy affect latency and correctness. This chapter introduces pages and indexes, buffer pools, write-ahead logs, MVCC, locks, query planning, checkpoints and recovery. These mechanisms vary by engine; concepts are not a substitute for version-specific documentation and workload testing.

## Storage, indexes and plans

Tables and indexes are organized into pages/blocks; accessing a row can involve index traversal and data-page reads. B-tree indexes support ordered lookup/range patterns, but each index adds storage and write maintenance. The optimizer estimates costs from statistics and chooses a plan; stale statistics, skew and parameter differences can produce poor choices. Read the actual plan for representative data and compare estimated versus observed rows. Avoid tuning based only on a tiny fixture.

## Transactions, MVCC and locks

Write-ahead logging records changes before dirty pages are persisted, supporting recovery after failure. MVCC may preserve row versions so readers can observe a consistent snapshot while writers proceed; old versions require cleanup. Locks protect conflicting operations and can block or deadlock. Long transactions increase contention and retain versions. Isolation semantics differ by engine. Use constraints, conditional updates and bounded transactions to enforce invariants instead of relying on application prechecks.

## Durability and operations

Checkpoints limit recovery work but can create I/O pressure. Replication and backups serve different recovery goals. Monitor lock waits, deadlocks, transaction age, buffer/cache behavior, WAL/log volume, checkpoint pressure, vacuum/cleanup, plan regressions and storage. Test crash recovery, backup restore and failover against RPO/RTO. The SQLite fixture validates a conditional update and a local primary-key plan only; it does not emulate PostgreSQL MVCC/WAL internals. References: [PostgreSQL WAL](https://www.postgresql.org/docs/current/wal-intro.html), [PostgreSQL MVCC](https://www.postgresql.org/docs/current/mvcc-intro.html), [SQLite query planner](https://www.sqlite.org/queryplanner.html).
