# Database Scaling practical task solutions

1. **Expected approach:** Use query plans, CPU/IO, lock waits, connections, storage and workload evidence before choosing a scaling step.
2. **Expected approach:** Route stale-tolerant reads only; protect read-your-write and monitor replication lag.
3. **Expected approach:** Balance tenant size/traffic and co-locate common transactions; plan hot tenant isolation and query routing.
4. **Expected approach:** Range helps ordered access but can hotspot; hash spreads writes but weakens range locality.
5. **Expected approach:** Version routing map, copy/dual-write or controlled migration, reconcile counts and cut over with rollback path.
6. **Expected approach:** Reconsider key/aggregate boundary; if unavoidable define saga/compensation and consistency contract.
7. **Expected approach:** Salt/subpartition/cache or isolate key while preserving aggregation and ordering semantics.
8. **Expected approach:** Use primary/session stickiness or replication-position wait where needed; define fallback on replica lag.
9. **Expected approach:** Model number/size of partitions against query filters and maintenance limits; monitor skew and metadata.
10. **Expected approach:** Alert on per-shard queue/latency/CPU/IO, imbalance, lag, routing errors and rebalance progress.
11. **Expected approach:** Exercise node loss, stale map, failover, backup restore and partial rebalance with documented RPO/RTO.
12. **Expected approach:** It proves stable local mapping and rough distribution for sample keys, not distributed consistency or balance under real workload.
