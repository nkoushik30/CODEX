# Database internals assessment key

1. Root/internal node ranges lead to leaf key and row/page reference.
2. Fraction/effectiveness of rows predicate selects.
3. Sequential I/O can be cheaper than many random index lookups for broad result.
4. Recovery/replay of logged changes according to configured durability.
5. Multiple row versions/snapshots for concurrent semantics.
6. Old versions cannot be reclaimed while needed by snapshot.
7. Transactions each wait on lock held by other in cycle.
8. Retry whole idempotent transaction boundedly after rollback/abort.
9. Optimizer plan/operators/access paths; analyze variants can show actual execution.
10. Estimated prediction versus observed row count.
11. Memory cache of database pages.
12. More simultaneous queries/contention can saturate CPU/locks/cache.
13. Extra index mutations/pages/log work for writes.
14. Different selectivity changes best scan/join strategy.
15. Predicate and update occur atomically at database statement boundary.
16. Holds locks/snapshot over uncertain network and transaction cannot roll back remote effects.
17. Routing, cross-partition query, rebalancing and key skew.
18. Sort/hash spills beyond memory budget to temporary storage.
19. Snapshot versions and sometimes locks/resources.
20. Actual rows, buffers, timing, wait, spills and workload distribution.
21. Plan can vary strongly by selectivity.
22. Writes, storage, cache, maintenance/build time.
23. External idempotency key, outbox/saga and reconciliation; don't blindly repeat payment call.
24. Conditional stock update, plan name and missing-SKU result.
25. PostgreSQL/MySQL MVCC, WAL, lock, durability and production planner/runtime.
26. Query still performs same inefficient work; replica can add lag/staleness.
27. Lock waits, blocked sessions, deadlocks and transaction age.
28. Based on useful DB concurrency, queueing, CPU/locks and workload measurement.
29. Predefined latency/error/resource regression threshold and rollback path.
30. Target-engine representative plan/load/transaction/failure evidence. SQLite test is scoped fixture evidence only.
