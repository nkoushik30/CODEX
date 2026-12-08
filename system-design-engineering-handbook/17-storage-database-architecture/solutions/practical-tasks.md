# Storage and Database Architecture practical task solutions

1. **Solution:** Specify query/key patterns, transaction/consistency needs, cardinality, growth, latency and ownership before engine choice.
2. **Solution:** Model record size, indexes, replicas, retention, compression, growth and backup overhead.
3. **Solution:** Distribute load while preserving required locality/order; test skew/hot-key and rebalancing risk.
4. **Solution:** Map write invariants and anomalies; choose isolation/locking and retry strategy.
5. **Solution:** Define consistency/freshness, routing, lag monitor and failover behavior.
6. **Solution:** Use additive compatible rollout, backfill/checkpoint, dual-read/write policy and safe contract phase.
7. **Solution:** Classify fields, minimize retention, encrypt, restrict access, audit and exercise deletion.
8. **Solution:** Document source of truth, key scope/tenant, TTL, invalidation, stale read and stampede handling.
9. **Solution:** Set RPO/RTO, point-in-time recovery, immutable copies, keys and tested restore.
10. **Solution:** Specify write authority, replication/conflict handling, consistency, partition behavior and failover/failback.
11. **Solution:** Inspect query plan, index selectivity, cardinality and resource saturation before adding replicas.
12. **Solution:** Measure successful transaction/read, latency, errors, saturation, replication lag and recovery.
