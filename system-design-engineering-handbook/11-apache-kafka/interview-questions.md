# Apache Kafka interview questions and answers

1. **Question:** What is a Kafka topic?
   **Answer:** Named logical stream split into partitions.

2. **Question:** What is partition offset?
   **Answer:** Position of record within a partition log.

3. **Question:** What ordering does Kafka provide?
   **Answer:** Within one partition.

4. **Question:** How choose per-entity order?
   **Answer:** Use entity as record key to route to same partition.

5. **Question:** What is a consumer group?
   **Answer:** Consumers divide partitions among group members.

6. **Question:** Can consumers exceed partitions for throughput?
   **Answer:** No, extra members may be idle.

7. **Question:** What is ISR?
   **Answer:** In-sync replicas eligible under configured replication policy.

8. **Question:** What does acks=all signify?
   **Answer:** Wait for configured in-sync replicas subject to broker settings.

9. **Question:** Why producer idempotence?
   **Answer:** Suppress duplicate log writes from retries under supported conditions.

10. **Question:** Does producer idempotence make DB consumer exactly once?
   **Answer:** No.

11. **Question:** What does offset commit mean?
   **Answer:** Consumer progress position is stored for later resume.

12. **Question:** Commit before or after side effect?
   **Answer:** After processing to avoid lost work; duplicates require idempotency.

13. **Question:** What is rebalance?
   **Answer:** Partition ownership reassigned among group members.

14. **Question:** What is retention?
   **Answer:** Keep log records for configured time/size.

15. **Question:** What is compaction?
   **Answer:** Retain latest values by key under compaction rules.

16. **Question:** What is consumer lag?
   **Answer:** Unprocessed offset/age behind partition head.

17. **Question:** What does under-replicated partition signal?
   **Answer:** Replica health/capacity issue relative to replication factor.

18. **Question:** What is message key for?
   **Answer:** Partition selection and often per-key ordering.

19. **Question:** What is schema compatibility?
   **Answer:** Ability for versions of producers/consumers to interoperate.

20. **Question:** What does lab commit_offset return?
   **Answer:** Next offset after processed record, monotonic with current.

21. **Question:** Does lab run Kafka?
   **Answer:** No.

22. **Question:** What is partitioner?
   **Answer:** Maps key/record to partition.

23. **Question:** Why avoid changing partition count casually?
   **Answer:** Key mapping/order and workload behavior can shift.

24. **Question:** What should Kafka monitoring include?
   **Answer:** ISR, replication, lag, rebalance, request latency, disk and error rates.

25. **Question:** Is Kafka a database transaction across services?
   **Answer:** No; transactions have bounded broker scope.
