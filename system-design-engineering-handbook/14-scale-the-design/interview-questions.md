# Scale the Design interview questions and answers

1. **Question:** What is vertical scaling?
   **Answer:** Increasing resources of one node.

2. **Question:** What is horizontal scaling?
   **Answer:** Adding nodes/instances/partitions.

3. **Question:** What is stateless tier?
   **Answer:** Compute layer without durable local session/state dependency.

4. **Question:** What is read replica lag?
   **Answer:** Delay between primary write and replica visibility.

5. **Question:** What is sharding?
   **Answer:** Partitioning data across nodes.

6. **Question:** What is consistent hashing?
   **Answer:** Hash mapping reducing reassignment on node membership changes.

7. **Question:** Does consistent hash prevent hotspots?
   **Answer:** No, key/request skew can still concentrate load.

8. **Question:** What is autoscaling cooldown?
   **Answer:** Wait period to avoid reacting to transient fluctuations.

9. **Question:** What is admission control?
   **Answer:** Reject or shape incoming work before saturation.

10. **Question:** What is load shedding?
   **Answer:** Drop lower-priority work to preserve critical capacity.

11. **Question:** Why bounded queue?
   **Answer:** Prevent unbounded storage/latency accumulation.

12. **Question:** What is cache invalidation?
   **Answer:** Maintaining cache freshness/correctness when source changes.

13. **Question:** What is cache stampede?
   **Answer:** Many requests concurrently recompute same expired/missing item.

14. **Question:** What is denormalized read model?
   **Answer:** Precomputed query representation derived from authoritative data.

15. **Question:** What is hot partition?
   **Answer:** Disproportionately loaded partition.

16. **Question:** Why test realistic skew?
   **Answer:** Uniform load hides hot key/tenant failures.

17. **Question:** What is scale headroom?
   **Answer:** Capacity above current demand for burst/failure/maintenance.

18. **Question:** What is graceful overload?
   **Answer:** Controlled rejection/degradation before cascading failure.

19. **Question:** What is queue age?
   **Answer:** How long oldest work has waited.

20. **Question:** Why cache auth scope?
   **Answer:** Prevent cross-user/tenant data leakage.

21. **Question:** What is bottleneck migration?
   **Answer:** As one constraint is relieved, another becomes limiting.

22. **Question:** Why measure p99?
   **Answer:** Tail behavior matters for user experience and queueing.

23. **Question:** What is backpressure?
   **Answer:** Mechanism communicating downstream capacity limits upstream.

24. **Question:** What should load test report?
   **Answer:** Workload, config, latency percentiles, errors, throughput, cost and limits.

25. **Question:** Does max QPS alone show scalability?
   **Answer:** No, it omits latency, error, cost, recovery and consistency.
