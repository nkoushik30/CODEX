# Advanced-Level Systems interview questions and answers

1. **Question:** What is quorum?
   **Answer:** Minimum replica responses required for a read/write operation.

2. **Question:** What is split brain?
   **Answer:** Multiple nodes act as leader/authority concurrently.

3. **Question:** What is fencing?
   **Answer:** Mechanism preventing stale leader from performing writes.

4. **Question:** What is consensus?
   **Answer:** Agreement protocol for replicated state/leadership under faults.

5. **Question:** What is CAP theorem?
   **Answer:** Under partition, consistency and availability trade-off for distributed data.

6. **Question:** What is PACELC?
   **Answer:** Consistency/latency trade-off during normal operation and partition trade-off during faults.

7. **Question:** What is erasure coding?
   **Answer:** Encode data into fragments with redundancy for reconstruction.

8. **Question:** What is anti-entropy?
   **Answer:** Process reconciling divergent replicas.

9. **Question:** What is lease?
   **Answer:** Time-bounded ownership grant requiring clock/renewal assumptions.

10. **Question:** What is idempotent workflow step?
   **Answer:** Repeated execution produces no duplicate logical side effect.

11. **Question:** What is deadline propagation?
   **Answer:** Carry end-to-end time budget through services.

12. **Question:** What is dual write migration?
   **Answer:** Write old/new systems during transition with reconciliation risk.

13. **Question:** What is backpressure?
   **Answer:** Control upstream demand to protect constrained downstream work.

14. **Question:** What is tail amplification?
   **Answer:** Fanout makes overall latency depend on slowest/long-tail subrequest.

15. **Question:** Why hedged request?
   **Answer:** Send duplicate to reduce tail latency, but increases load and needs cancellation.

16. **Question:** What is causal consistency?
   **Answer:** Reads respect causal ordering of related operations.

17. **Question:** What is read repair?
   **Answer:** Update stale replica as a side effect of read.

18. **Question:** What is durable workflow?
   **Answer:** Persisted execution state recoverable after process failure.

19. **Question:** What is hot shard?
   **Answer:** Partition receiving disproportionate traffic.

20. **Question:** How design global payment writes?
   **Answer:** Assign authority/ledger rules, idempotency, transactional invariants and reconciliation.

21. **Question:** What is an SLO dependency budget?
   **Answer:** Allocated latency/error budget among components on request path.

22. **Question:** Why model partition recovery?
   **Answer:** Reconnection can trigger conflict, replay storms and delayed work.

23. **Question:** What is managed service lock-in?
   **Answer:** Reliance on provider API/semantics/operations that raises switching cost.

24. **Question:** How prove high availability?
   **Answer:** Define scope/SLI, fault model, deployment evidence and recovery test.

25. **Question:** What is advanced design expected?
   **Answer:** Quantified requirements, failure/degraded paths, invariants and evidence-based tradeoffs.
