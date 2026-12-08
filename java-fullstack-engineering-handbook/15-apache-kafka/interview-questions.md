# Apache Kafka interview questions and answers

1. **Question:** What is a partition?
   **Answer:** An ordered append-only shard within a topic.

2. **Question:** What ordering does Kafka provide?
   **Answer:** Record order within a partition.

3. **Question:** What does a consumer group do?
   **Answer:** Shares topic partitions among group members.

4. **Question:** What is consumer lag?
   **Answer:** Distance between log end and consumer position/committed offset.

5. **Question:** When commit offsets?
   **Answer:** After durable processing for at-least-once semantics.

6. **Question:** What is idempotent producer?
   **Answer:** Producer protocol deduplicating retry duplicates using IDs/sequences.

7. **Question:** What does acks=all mean?
   **Answer:** Waits for current in-sync replica acknowledgments under config.

8. **Question:** What limits acks=all availability?
   **Answer:** min.insync.replicas can reject writes when ISR shrinks.

9. **Question:** Does Kafka guarantee global order?
   **Answer:** No, only partition order.

10. **Question:** How select a key?
   **Answer:** Choose entity/order boundary whose records need stable partition ordering.

11. **Question:** What is log compaction?
   **Answer:** Asynchronous retention of latest keyed values and tombstones.

12. **Question:** Does Kafka transaction include SQL?
   **Answer:** No, not automatically.

13. **Question:** Why can extra consumers be idle?
   **Answer:** A partition is assigned to at most one group member at a time.

14. **Question:** What is a rebalance?
   **Answer:** Group reassignment of partitions after membership/metadata changes.

15. **Question:** What is a poison event?
   **Answer:** Record repeatedly failing processing.

16. **Question:** Why avoid unbounded retry?
   **Answer:** Blocks progress, consumes capacity and increases lag.

17. **Question:** What does retention control?
   **Answer:** Time/size based log availability.

18. **Question:** How should events evolve?
   **Answer:** Apply compatibility policy and test old/new reader combinations.

19. **Question:** What is a tombstone?
   **Answer:** Null-valued keyed record used to mark delete in compacted topics.

20. **Question:** What is hot partition?
   **Answer:** Partition receiving disproportionate load, often due to key skew.

21. **Question:** What does `acks` not prove?
   **Answer:** Downstream business processing completed.

22. **Question:** What is at-least-once?
   **Answer:** No lost committed work under stated assumptions but duplicate processing can occur.

23. **Question:** What enables Kafka-to-Kafka EOS?
   **Answer:** Transactions coordinating consumed offsets and produced records.

24. **Question:** Name key Kafka metrics.
   **Answer:** Lag, ISR/under-replication, request latency/errors, disk, rebalances.

25. **Question:** What does a local offset simulator prove?
   **Answer:** Only its own sequential model, not broker semantics.
