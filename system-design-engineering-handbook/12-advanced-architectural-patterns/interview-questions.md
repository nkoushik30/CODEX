# Advanced Architectural Patterns interview questions and answers

1. **Question:** What is CQRS?
   **Answer:** Separate command and query models/paths.

2. **Question:** What is event sourcing?
   **Answer:** Persist domain events as canonical change history.

3. **Question:** What is transactional outbox?
   **Answer:** Commit business state and event intent atomically.

4. **Question:** What is saga?
   **Answer:** Sequence of local commits with recovery/compensation.

5. **Question:** What is cell-based design?
   **Answer:** Partition system into isolated deployment units limiting fault blast radius.

6. **Question:** What is sharding?
   **Answer:** Distributing data across partitions by key.

7. **Question:** What is hotspot?
   **Answer:** Uneven key/load concentration on a shard or cell.

8. **Question:** What is cache-aside?
   **Answer:** Application reads cache then source and populates cache on miss.

9. **Question:** What is write-through cache?
   **Answer:** Writes update cache and backing store through coordinated path.

10. **Question:** What is admission control?
   **Answer:** Bound/shape incoming work before resource saturation.

11. **Question:** What is backpressure?
   **Answer:** Signal or mechanism limiting upstream work to downstream capacity.

12. **Question:** What is load shedding?
   **Answer:** Reject work to protect critical capacity.

13. **Question:** What is materialized view?
   **Answer:** Precomputed query-oriented projection.

14. **Question:** What is projection lag?
   **Answer:** Delay for derived view to reflect committed source changes.

15. **Question:** What is strangler pattern?
   **Answer:** Incremental migration by routing bounded functions to replacement.

16. **Question:** What is active-active conflict?
   **Answer:** Concurrent independent regional writes require deterministic or business resolution.

17. **Question:** What is fencing token?
   **Answer:** Monotonic ownership token preventing stale actor writes.

18. **Question:** Why event replay risky?
   **Answer:** May repeat external effects or encounter old schemas.

19. **Question:** What is cache key isolation?
   **Answer:** Include dimensions such as tenant/auth that affect result validity.

20. **Question:** Why shard rebalancing hard?
   **Answer:** Data movement, ownership cutover, consistency and cross-shard requests.

21. **Question:** What does ADR record?
   **Answer:** Context, decision, alternatives, consequences and revisit trigger.

22. **Question:** When use patterns?
   **Answer:** When a defined force/invariant justifies added complexity.

23. **Question:** What is idempotency?
   **Answer:** Repeated operation yields one intended business effect.

24. **Question:** Why define recovery?
   **Answer:** Pattern failures often create partial state requiring replay/reconciliation.

25. **Question:** What is pattern interaction?
   **Answer:** Combined behaviors can create new consistency, retry or recovery risks.
