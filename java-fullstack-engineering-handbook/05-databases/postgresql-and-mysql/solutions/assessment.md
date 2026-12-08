# PostgreSQL and MySQL assessment key

1. Dialect, types, NULL, locks, planner and operations vary.
2. Exact supported server/driver versions.
3. Multiple row versions/snapshots for concurrency.
4. Engines implement levels and locking differently.
5. Abort when serializable schedule cannot safely complete.
6. Roll back/retry full idempotent transaction within bounded budget.
7. Index covers rows matching a predicate.
8. Generated column plus index where supported; plan still differs.
9. Optimizer/statistics and runtime vary.
10. Old row versions/cleanup.
11. Avoid local/session timezone-dependent values.
12. Equality/case/accent comparison determines uniqueness.
13. Bound resources, waits and failure time.
14. Concurrent same-key insert; database constraint allows one and app maps conflict.
15. I/O, locks, replica lag and resource usage remain.
16. Deletes/corruption can replicate; backup is separate recovery artifact.
17. Acceptable data loss versus restore time.
18. Restore isolated copy and measure recovered state/time.
19. Database may have committed despite lost response.
20. Durable operation key/result, dedupe and reconciliation.
21. They may become invalid and need reconnect/retry policies.
22. Expand, compatible app, backfill, enforce/switch, contract.
23. Shared CRUD/constraints/transactions plus concurrent races, migrations, failover, restore and plans.
24. None; SQLite is not equivalent evidence.
25. Example syntax only, unexecuted.
26. Compare operators, null/types, indexes and query results on each target version.
27. InnoDB range-related lock behavior under relevant isolation/index plan.
28. Route read to primary or use version/consistency token and bounded wait.
29. Load/failure/restore/security evidence on production-matched versions.
30. Passing target engine tests and operational drills; supplied scripts alone validate nothing at runtime.
