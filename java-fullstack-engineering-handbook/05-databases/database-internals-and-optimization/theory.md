# Database internals and optimization

Database performance depends on storage structures, transactions, locks, logs, statistics and workload. A query's apparent simplicity does not reveal its physical cost. This chapter introduces B-tree indexes, pages, buffer caches, write-ahead logging, MVCC, lock contention, query planning, statistics, connection pools and transaction sizing. The SQLite fixture inspects one local index plan and tests conditional inventory mutation; its behavior does not establish PostgreSQL/MySQL internals.

## Storage and indexes

Relational engines organize table and index data into pages and use memory buffers to avoid repeated storage reads. B-trees maintain ordered keys and pointers; writes split/rebalance pages and update indexes. Sequential scans can outperform index probes when much of a table qualifies. Index-only scans depend on engine visibility/covering behavior. Statistics estimate cardinality and selectivity; stale statistics can produce poor plans. Index width and write frequency affect cache density and maintenance.

## Transactions, logs and concurrency

Write-ahead logging records changes before data pages are persisted so recovery can replay/undo according to engine design. Commit durability depends on configuration and storage acknowledgment. MVCC engines retain row versions to support concurrent snapshots; long transactions can delay vacuum/cleanup and grow storage. Locks and latches have different scopes. Deadlocks can occur across transaction lock cycles; engines abort a participant and applications must retry safely. Keep transactions short and avoid remote calls while holding locks.

## Query and workload optimization

Inspect actual plans with representative parameters and data. Watch rows estimated versus actual, scans, join algorithm, sort/hash spill, buffers, lock waits and execution time. Parameter selectivity can change best plan. N+1 calls and too many small transactions add round trips and log work. Large transactions hold locks and generate recovery pressure. Connection pools should align with DB capacity; raising pool size can worsen contention. Partitioning, replication and sharding introduce routing, consistency and rebalancing costs rather than free scale.

The SQLite fixture verifies a conditional stock decrement and checks an indexed lookup plan contains the named index. The behavior is scoped to its SQLite version and tiny in-memory data; it does not demonstrate real storage I/O, MVCC, WAL durability or production tuning. [PostgreSQL EXPLAIN](https://www.postgresql.org/docs/current/using-explain.html), [PostgreSQL WAL](https://www.postgresql.org/docs/current/wal-intro.html), [SQLite query planner](https://www.sqlite.org/queryplanner.html).
