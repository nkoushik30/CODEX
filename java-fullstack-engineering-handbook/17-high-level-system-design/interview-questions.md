# High-Level System Design interview questions and answers

1. **Question:** What is high-level design?
   **Answer:** Architecture of major components, data flows, deployment and quality behavior.

2. **Question:** Why estimate scale first?
   **Answer:** Capacity and partition choices depend on workload magnitude.

3. **Question:** What is stateless service?
   **Answer:** Request handling does not rely on local persistent session state.

4. **Question:** What is load balancer?
   **Answer:** Distributes requests across backend instances.

5. **Question:** What is cache invalidation?
   **Answer:** Mechanism maintaining freshness/correctness of cached data.

6. **Question:** What is queue backpressure?
   **Answer:** Bounded acceptance/processing to match downstream capacity.

7. **Question:** What is read replica lag?
   **Answer:** Delay for replica to reflect primary commit.

8. **Question:** What is sharding?
   **Answer:** Partitioning data across nodes.

9. **Question:** What is hot key?
   **Answer:** Key receiving disproportionate traffic.

10. **Question:** What is idempotency?
   **Answer:** Repeated logical action produces one intended effect.

11. **Question:** What is graceful degradation?
   **Answer:** Preserve critical features while reducing optional capability.

12. **Question:** Why retry bounded?
   **Answer:** Limit amplification and protect deadlines/capacity.

13. **Question:** What is RTO?
   **Answer:** Target time to recover.

14. **Question:** What is RPO?
   **Answer:** Maximum acceptable data loss window.

15. **Question:** Is replication backup?
   **Answer:** No, errors/deletes can replicate.

16. **Question:** What is fanout-on-write?
   **Answer:** Precompute/feed-copy updates when source publishes.

17. **Question:** What is fanout-on-read?
   **Answer:** Assemble feed when user requests it.

18. **Question:** Why hybrid fanout?
   **Answer:** Handle skewed user popularity with different strategies.

19. **Question:** What is consistency model?
   **Answer:** Rules about when writes become visible to reads.

20. **Question:** What is capacity headroom?
   **Answer:** Extra resources reserved for peaks, failure and deployment.

21. **Question:** What is progressive delivery?
   **Answer:** Gradual rollout with measured health and abort controls.

22. **Question:** Why design failure path?
   **Answer:** Partial failures and retries define correctness and user behavior.

23. **Question:** What is data ownership?
   **Answer:** Component authoritative for a specific fact/state.

24. **Question:** How handle scarce inventory?
   **Answer:** Atomic conditional update or reservation/lease with idempotency.

25. **Question:** What makes design interview strong?
   **Answer:** Explicit assumptions, estimates, tradeoffs and validation.
