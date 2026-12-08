# Storage and Database Architecture assessment answer key

1. **Expected answer:** Structured tables with relations and transaction/query capabilities.
2. **Expected answer:** Store keyed values optimized for known lookup patterns.
3. **Expected answer:** Store semi-structured documents with flexible schema/query.
4. **Expected answer:** Split dataset/work across storage units using a key or range.
5. **Expected answer:** Horizontal partitioning across nodes.
6. **Expected answer:** Key receiving disproportionate request/load.
7. **Expected answer:** Delay between source and replica state.
8. **Expected answer:** Client observes its successful write on subsequent read.
9. **Expected answer:** Guarantees about concurrent transaction visibility/anomalies.
10. **Expected answer:** How much an index filters rows relative to total.
11. **Expected answer:** Indexes add write/storage cost and may not improve queries.
12. **Expected answer:** Compatible additive schema change, migration, then removal after consumers move.
13. **Expected answer:** Create index while reducing blocking of concurrent workload, engine-dependent.
14. **Expected answer:** Restore database to a selected timestamp using backups/logs.
15. **Expected answer:** Backup presence does not prove successful application recovery.
16. **Expected answer:** Many requests trigger same cache-miss computation/load.
17. **Expected answer:** Ensuring cached state reflects source changes under policy.
18. **Expected answer:** Atomic set of database operations under consistency/durability guarantees.
19. **Expected answer:** Concurrent writes diverge across replicated locations and require resolution.
20. **Expected answer:** Mark record deleted while retaining data for a period.
21. **Expected answer:** Time and policy governing how long data remains stored.
22. **Expected answer:** Apply appropriate access, encryption and retention controls.
23. **Expected answer:** Reuse bounded DB connections to reduce setup and protect service.
24. **Expected answer:** Optimizer strategy for executing query.
25. **Expected answer:** When access pattern/scale/availability benefits justify its consistency/query trade-offs.
26. **Expected answer:** Specify query/key patterns, transaction/consistency needs, cardinality, growth, latency and ownership before engine choice.
27. **Expected answer:** Model record size, indexes, replicas, retention, compression, growth and backup overhead.
28. **Expected answer:** Distribute load while preserving required locality/order; test skew/hot-key and rebalancing risk.
29. **Expected answer:** Map write invariants and anomalies; choose isolation/locking and retry strategy.
30. **Expected answer:** Define consistency/freshness, routing, lag monitor and failover behavior.
