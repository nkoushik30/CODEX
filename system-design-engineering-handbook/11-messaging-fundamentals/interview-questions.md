# Messaging Fundamentals interview questions and answers

1. **Question:** What is at-most-once?
   **Answer:** Message can be lost but is not redelivered under chosen semantics.

2. **Question:** What is at-least-once?
   **Answer:** Message is retried/redelivered, so duplicates are possible.

3. **Question:** What is exactly-once claim scope?
   **Answer:** Specific broker/transaction boundary; not automatically one external effect.

4. **Question:** When acknowledge?
   **Answer:** After the defined successful processing/commit point.

5. **Question:** What is visibility timeout?
   **Answer:** Period a delivered queue item is hidden before potential redelivery.

6. **Question:** What is poison message?
   **Answer:** Message that repeatedly fails processing.

7. **Question:** What is dead-letter queue?
   **Answer:** Separate destination for messages exhausted/filtered from normal retry path.

8. **Question:** What is consumer lag?
   **Answer:** Unprocessed age/count/offset behind produced messages.

9. **Question:** How preserve ordering?
   **Answer:** Use ordered partition/key and limit parallel processing within that scope.

10. **Question:** What is backpressure?
   **Answer:** Slow/reject producers or limit consumers when downstream capacity is constrained.

11. **Question:** Why jitter retry?
   **Answer:** Reduce synchronized retry storms.

12. **Question:** What is message retention?
   **Answer:** How long messages remain available for consumption/replay.

13. **Question:** Why version schema?
   **Answer:** Allow consumers/producers to evolve compatibly.

14. **Question:** What is message id?
   **Answer:** Stable identifier for dedup/tracing one event.

15. **Question:** Does broker ack mean DB committed?
   **Answer:** Not unless the architecture explicitly couples those transaction boundaries.

16. **Question:** How make consumer idempotent?
   **Answer:** Deduplicate stable operation/message id with durable state.

17. **Question:** What is pub/sub?
   **Answer:** Event distribution to multiple subscribers.

18. **Question:** What is work queue?
   **Answer:** Competing consumers share tasks.

19. **Question:** What does oldest-message age reveal?
   **Answer:** User-visible delay beyond raw queue count.

20. **Question:** Why avoid sensitive payload in logs?
   **Answer:** Reduce privacy/security exposure.

21. **Question:** What does in-memory lab prove?
   **Answer:** Repeat delivery until ack in local process.

22. **Question:** Does in-memory queue survive crash?
   **Answer:** No.

23. **Question:** What is retry budget?
   **Answer:** Limit on retry traffic relative to primary work/capacity.

24. **Question:** What is broker replication?
   **Answer:** Copy durable log/queue data across nodes according to broker configuration.

25. **Question:** What remains unverified?
   **Answer:** Broker durability, replication, ordering and throughput.
