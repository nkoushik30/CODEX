# Distributed Systems Foundations interview questions and answers

1. **Question:** Why is distributed time difficult?
   **Answer:** Machines have skewed clocks and network delay; wall-clock readings do not establish causal order.

2. **Question:** What is a Lamport clock?
   **Answer:** A scalar logical clock that respects causal order but cannot identify concurrent events.

3. **Question:** What can a vector clock identify?
   **Answer:** Whether one version causally precedes another or the two are concurrent.

4. **Question:** Does timeout prove a node failed?
   **Answer:** No; the node may be slow, paused or unreachable due to network conditions.

5. **Question:** What is linearizability?
   **Answer:** Operations appear to take effect atomically in a single real-time-respecting order.

6. **Question:** What does eventual consistency promise?
   **Answer:** Replicas converge if updates stop and communication/repair eventually succeed, subject to the model.

7. **Question:** What is a quorum?
   **Answer:** A set of replicas whose acknowledgments satisfy a configured read/write threshold.

8. **Question:** Do intersecting quorums automatically guarantee linearizability?
   **Answer:** No; protocol, versions, membership and ordering assumptions matter.

9. **Question:** Why use fencing tokens?
   **Answer:** They prevent a stale former owner from mutating a resource after lease/leader change.

10. **Question:** What is an idempotent operation?
   **Answer:** Repeating it with the same logical input has the same effect as applying it once.

11. **Question:** Why are retries dangerous?
   **Answer:** They can duplicate side effects and intensify overload.

12. **Question:** What is exponential backoff with jitter?
   **Answer:** Increasing delays with randomized spread to reduce synchronized retry bursts.

13. **Question:** What does a deadline provide?
   **Answer:** A finite end-to-end time budget that downstream work can respect.

14. **Question:** What is a retry budget?
   **Answer:** A limit on retry traffic relative to original requests or capacity.

15. **Question:** Why is exactly-once delivery insufficient?
   **Answer:** Delivery semantics do not alone guarantee one business effect across failures and external systems.

16. **Question:** What does a transactional outbox solve?
   **Answer:** It atomically records state change and a message intent in one database transaction for later publishing.

17. **Question:** What creates a hot partition?
   **Answer:** Skewed keys direct disproportionate traffic or data to one shard.

18. **Question:** What is backpressure?
   **Answer:** A mechanism that slows/rejects producers when downstream capacity is constrained.

19. **Question:** What is a circuit breaker for?
   **Answer:** Stop repeated calls to a failing dependency and permit controlled recovery probes.

20. **Question:** What does CAP discuss?
   **Answer:** Tradeoffs for consistency and availability when a network partition occurs.

21. **Question:** Why define consistency scope?
   **Answer:** Guarantees can differ by key, session, operation or region; vague global claims mislead.

22. **Question:** How handle duplicate consumer messages?
   **Answer:** Use durable idempotency/dedup keyed by operation and define retention/replay behavior.

23. **Question:** What is causal consistency?
   **Answer:** Operations that are causally related are observed in the same causal order.

24. **Question:** Why use monotonic time for deadlines?
   **Answer:** It is not affected by wall-clock adjustments during elapsed-time measurement.

25. **Question:** What should happen after uncertain write timeout?
   **Answer:** Expose an operation identifier/status lookup or replay safely with idempotency semantics.
