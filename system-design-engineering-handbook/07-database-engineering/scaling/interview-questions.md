# Database Scaling interview questions and answers

1. **Question:** Explain: When should a database be sharded?
   **Answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.

2. **Question:** Explain: What is a hot shard?
   **Answer:** A shard disproportionately loaded by skewed key/tenant distribution.

3. **Question:** Explain: Why are hash sharding and range queries in tension?
   **Answer:** Hash spreads keys but destroys natural ordering/locality for range scans.

4. **Question:** Explain: What does replica lag affect?
   **Answer:** Freshness and read-your-write behavior when reads route away from primary.

5. **Question:** Explain: Why is rebalance risky?
   **Answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.

6. **Question:** How would you validate: When should a database be sharded?
   **Answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.

7. **Question:** How would you validate: What is a hot shard?
   **Answer:** A shard disproportionately loaded by skewed key/tenant distribution.

8. **Question:** How would you validate: Why are hash sharding and range queries in tension?
   **Answer:** Hash spreads keys but destroys natural ordering/locality for range scans.

9. **Question:** How would you validate: What does replica lag affect?
   **Answer:** Freshness and read-your-write behavior when reads route away from primary.

10. **Question:** How would you validate: Why is rebalance risky?
   **Answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.

11. **Question:** What failure mode matters for: When should a database be sharded?
   **Answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.

12. **Question:** What failure mode matters for: What is a hot shard?
   **Answer:** A shard disproportionately loaded by skewed key/tenant distribution.

13. **Question:** What failure mode matters for: Why are hash sharding and range queries in tension?
   **Answer:** Hash spreads keys but destroys natural ordering/locality for range scans.

14. **Question:** What failure mode matters for: What does replica lag affect?
   **Answer:** Freshness and read-your-write behavior when reads route away from primary.

15. **Question:** What failure mode matters for: Why is rebalance risky?
   **Answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.

16. **Question:** What tradeoff applies to: When should a database be sharded?
   **Answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.

17. **Question:** What tradeoff applies to: What is a hot shard?
   **Answer:** A shard disproportionately loaded by skewed key/tenant distribution.

18. **Question:** What tradeoff applies to: Why are hash sharding and range queries in tension?
   **Answer:** Hash spreads keys but destroys natural ordering/locality for range scans.

19. **Question:** What tradeoff applies to: What does replica lag affect?
   **Answer:** Freshness and read-your-write behavior when reads route away from primary.

20. **Question:** What tradeoff applies to: Why is rebalance risky?
   **Answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.

21. **Question:** What production signal would you watch for: When should a database be sharded?
   **Answer:** After measured bottlenecks exceed viable query/schema/vertical/read-scaling improvements and workload can partition.

22. **Question:** What production signal would you watch for: What is a hot shard?
   **Answer:** A shard disproportionately loaded by skewed key/tenant distribution.

23. **Question:** What production signal would you watch for: Why are hash sharding and range queries in tension?
   **Answer:** Hash spreads keys but destroys natural ordering/locality for range scans.

24. **Question:** What production signal would you watch for: What does replica lag affect?
   **Answer:** Freshness and read-your-write behavior when reads route away from primary.

25. **Question:** What production signal would you watch for: Why is rebalance risky?
   **Answer:** Routing, dual writes, partial copies and concurrent mutations can create missing/duplicate/inconsistent data.
