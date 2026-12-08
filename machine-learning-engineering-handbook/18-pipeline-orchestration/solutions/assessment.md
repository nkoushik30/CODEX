# Pipeline Orchestration assessment answer key

1. **Expected answer:** Directed acyclic graph describing ordered task dependencies.
2. **Expected answer:** Scheduling, dependency management, execution state and retry of workflow tasks.
3. **Expected answer:** Rerun yields same logical output without duplicate side effect.
4. **Expected answer:** Run workflow for historical schedule/data periods.
5. **Expected answer:** Mark expected completeness point for event-time data.
6. **Expected answer:** Durable completed stage state enabling safe resumption.
7. **Expected answer:** Usually an effect guarantee built via idempotency/transactions, not scheduler promise alone.
8. **Expected answer:** Attempt/time budgets and failure classification.
9. **Expected answer:** Cap simultaneous workflow/task execution.
10. **Expected answer:** Create tasks based on runtime input cardinality.
11. **Expected answer:** Controlled transition requiring evidence and authorization.
12. **Expected answer:** Reproduce dependencies and code for each run.
13. **Expected answer:** Mapping of source, transformations, run and resulting outputs.
14. **Expected answer:** Use same idempotent key or explicit new run with audited intent.
15. **Expected answer:** Input arriving after expected processing window.
16. **Expected answer:** Wait for an external condition/event before downstream work.
17. **Expected answer:** Prevent historical workloads starving current production.
18. **Expected answer:** Run/stage IDs, status, duration, version and safe diagnostics.
19. **Expected answer:** Metadata and logs can expose credentials broadly.
20. **Expected answer:** Target completion/freshness for whole pipeline.
21. **Expected answer:** Resume from durable stage outputs after validating consistency.
22. **Expected answer:** Python-based workflow orchestration platform.
23. **Expected answer:** Kubernetes-oriented ML workflow pipeline system.
24. **Expected answer:** AWS managed ML workflow and approval orchestration.
25. **Expected answer:** Unit/integration DAG tests, idempotency/retry, backfill and permission checks.
26. **Expected answer:** Model data validation, features, train, evaluate, register and deploy as explicit stages with typed inputs/outputs.
27. **Expected answer:** Use stable run/stage key and atomic output publish; retry must not duplicate side effects.
28. **Expected answer:** Use event/time/manual trigger with late data policy, timezone, backfill and overlap rules.
29. **Expected answer:** Classify transient/permanent failure, bound attempts/backoff, timeout and alert owner.
30. **Expected answer:** Bound date range/concurrency, isolate compute, idempotent output and protect production quota.
