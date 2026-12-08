# Apache Kafka assessment answer key

1. **Expected answer:** Named logical stream split into partitions.
2. **Expected answer:** Position of record within a partition log.
3. **Expected answer:** Within one partition.
4. **Expected answer:** Use entity as record key to route to same partition.
5. **Expected answer:** Consumers divide partitions among group members.
6. **Expected answer:** No, extra members may be idle.
7. **Expected answer:** In-sync replicas eligible under configured replication policy.
8. **Expected answer:** Wait for configured in-sync replicas subject to broker settings.
9. **Expected answer:** Suppress duplicate log writes from retries under supported conditions.
10. **Expected answer:** No.
11. **Expected answer:** Consumer progress position is stored for later resume.
12. **Expected answer:** After processing to avoid lost work; duplicates require idempotency.
13. **Expected answer:** Partition ownership reassigned among group members.
14. **Expected answer:** Keep log records for configured time/size.
15. **Expected answer:** Retain latest values by key under compaction rules.
16. **Expected answer:** Unprocessed offset/age behind partition head.
17. **Expected answer:** Replica health/capacity issue relative to replication factor.
18. **Expected answer:** Partition selection and often per-key ordering.
19. **Expected answer:** Ability for versions of producers/consumers to interoperate.
20. **Expected answer:** Next offset after processed record, monotonic with current.
21. **Expected answer:** No.
22. **Expected answer:** Maps key/record to partition.
23. **Expected answer:** Key mapping/order and workload behavior can shift.
24. **Expected answer:** ISR, replication, lag, rebalance, request latency, disk and error rates.
25. **Expected answer:** No; transactions have bounded broker scope.
26. **Expected answer:** Key by customer id and ensure all related events route to same partition.
27. **Expected answer:** Commit next offset after processing; handle redelivery idempotently.
28. **Expected answer:** Define acks, replication factor and min ISR consistent with availability/durability needs.
29. **Expected answer:** Add consumers up to partition count; each partition assigned to one member at a time.
30. **Expected answer:** Stop/finish bounded inflight work and commit progress under ownership transition.
