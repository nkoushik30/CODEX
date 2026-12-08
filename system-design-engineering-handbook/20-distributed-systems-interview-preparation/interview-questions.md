# Distributed Systems Interview Preparation interview questions and answers

1. **Question:** What is linearizability?
   **Answer:** Operations appear to take effect atomically in a real-time-consistent total order.

2. **Question:** What is sequential consistency?
   **Answer:** Operations appear in one total order preserving each process order, not necessarily wall-clock.

3. **Question:** What is causal consistency?
   **Answer:** Causally related operations are observed in causal order.

4. **Question:** What is eventual consistency?
   **Answer:** Replicas converge if updates stop and propagation succeeds.

5. **Question:** What is quorum?
   **Answer:** Minimum replica acknowledgments for an operation.

6. **Question:** What is quorum intersection?
   **Answer:** Read/write sets overlap so a read can observe acknowledged update under assumptions.

7. **Question:** What is leader epoch?
   **Answer:** Monotonic term distinguishing leadership generations.

8. **Question:** What is fencing token?
   **Answer:** Monotonic token preventing stale owner writes.

9. **Question:** What is split brain?
   **Answer:** Multiple nodes independently act as authoritative leader.

10. **Question:** What is anti-entropy?
   **Answer:** Replica reconciliation process.

11. **Question:** What is hinted handoff?
   **Answer:** Temporary storage/forwarding of writes for unavailable replica.

12. **Question:** What is read repair?
   **Answer:** Reconcile stale replica during read.

13. **Question:** What is vector clock?
   **Answer:** Causal version metadata identifying concurrent updates.

14. **Question:** What is idempotent consumer?
   **Answer:** Repeated delivery does not duplicate logical side effect.

15. **Question:** What is at-least-once delivery?
   **Answer:** Messages may repeat but are retried until acknowledged under assumptions.

16. **Question:** What is exactly-once effect?
   **Answer:** Effectively one logical outcome through transactional/idempotent design, not simple broker guarantee.

17. **Question:** What is 2PC?
   **Answer:** Coordinator protocol asking participants to prepare then commit/abort.

18. **Question:** What is saga?
   **Answer:** Sequence of local transactions with compensating actions.

19. **Question:** What is outbox pattern?
   **Answer:** Persist business state and event in one local transaction then publish.

20. **Question:** What is partition key?
   **Answer:** Field assigning records to shard/partition.

21. **Question:** What is hot shard?
   **Answer:** Partition disproportionately loaded.

22. **Question:** What is CAP theorem?
   **Answer:** During network partition, distributed data service cannot guarantee both consistency and availability in the classic model.

23. **Question:** What is PACELC?
   **Answer:** Partition trade-off plus latency/consistency trade-off otherwise.

24. **Question:** Why propagate deadlines?
   **Answer:** Bound distributed work and prevent expired requests consuming capacity.

25. **Question:** What is failure detector?
   **Answer:** Mechanism suspecting node failure based on incomplete network evidence.
