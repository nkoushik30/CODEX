# Apache Kafka assessment answer key

1. **Expected answer:** An ordered append-only shard within a topic.
2. **Expected answer:** Record order within a partition.
3. **Expected answer:** Shares topic partitions among group members.
4. **Expected answer:** Distance between log end and consumer position/committed offset.
5. **Expected answer:** After durable processing for at-least-once semantics.
6. **Expected answer:** Producer protocol deduplicating retry duplicates using IDs/sequences.
7. **Expected answer:** Waits for current in-sync replica acknowledgments under config.
8. **Expected answer:** min.insync.replicas can reject writes when ISR shrinks.
9. **Expected answer:** No, only partition order.
10. **Expected answer:** Choose entity/order boundary whose records need stable partition ordering.
11. **Expected answer:** Asynchronous retention of latest keyed values and tombstones.
12. **Expected answer:** No, not automatically.
13. **Expected answer:** A partition is assigned to at most one group member at a time.
14. **Expected answer:** Group reassignment of partitions after membership/metadata changes.
15. **Expected answer:** Record repeatedly failing processing.
16. **Expected answer:** Blocks progress, consumes capacity and increases lag.
17. **Expected answer:** Time/size based log availability.
18. **Expected answer:** Apply compatibility policy and test old/new reader combinations.
19. **Expected answer:** Null-valued keyed record used to mark delete in compacted topics.
20. **Expected answer:** Partition receiving disproportionate load, often due to key skew.
21. **Expected answer:** Downstream business processing completed.
22. **Expected answer:** No lost committed work under stated assumptions but duplicate processing can occur.
23. **Expected answer:** Transactions coordinating consumed offsets and produced records.
24. **Expected answer:** Lag, ISR/under-replication, request latency/errors, disk, rebalances.
25. **Expected answer:** Only its own sequential model, not broker semantics.
26. **Expected answer:** Use account ID when per-account sequence matters; state hot-key and partition-count constraints.
27. **Expected answer:** Pair replication factor, acks=all and min.insync.replicas with an explicit outage/availability objective.
28. **Expected answer:** Commit offsets after durable effect and use unique event IDs/upsert or inbox dedup.
29. **Expected answer:** Increase useful partition parallelism and benchmark; consumers above partition count are idle.
30. **Expected answer:** Use bounded retry, quarantine/DLQ with original offset and operator replay; preserve ordering implications.
