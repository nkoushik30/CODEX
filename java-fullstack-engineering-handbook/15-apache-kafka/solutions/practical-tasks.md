# Apache Kafka practical task solutions

1. **Solution:** Use account ID when per-account sequence matters; state hot-key and partition-count constraints.
2. **Solution:** Pair replication factor, acks=all and min.insync.replicas with an explicit outage/availability objective.
3. **Solution:** Commit offsets after durable effect and use unique event IDs/upsert or inbox dedup.
4. **Solution:** Increase useful partition parallelism and benchmark; consumers above partition count are idle.
5. **Solution:** Use bounded retry, quarantine/DLQ with original offset and operator replay; preserve ordering implications.
6. **Solution:** Compare arrival/processing rates, hot partitions, rebalances and downstream saturation before adding consumers.
7. **Solution:** Derive from replay/compliance window, storage budget and consumer outage tolerance.
8. **Solution:** Key state snapshots, retain tombstones appropriately and account for asynchronous cleanup.
9. **Solution:** Choose compatibility mode, optional/defaulted fields, producer rollout and replay-reader tests.
10. **Solution:** Do not claim broker transaction covers SQL; use idempotent DB writes/outbox or CDC and reconcile.
11. **Solution:** Check group membership churn, poll interval, long processing and cooperative strategy.
12. **Solution:** A local log simulator models offsets only, not Kafka replication or group protocol.
