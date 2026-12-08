# Estimate Scale interview questions and answers

1. **Question:** What is RPS?
   **Answer:** Requests per second.

2. **Question:** How convert requests/day to RPS?
   **Answer:** Divide by 86,400 seconds/day.

3. **Question:** What is peak-to-average ratio?
   **Answer:** Peak traffic divided by average traffic.

4. **Question:** What is Little’s Law?
   **Answer:** L = λW: average items in system equals arrival rate times average time.

5. **Question:** What is concurrency estimate?
   **Answer:** Throughput times average latency under steady-state assumptions.

6. **Question:** What is write amplification?
   **Answer:** Physical storage writes exceed logical writes.

7. **Question:** What is logical storage?
   **Answer:** Application data volume before replication/index/physical overhead.

8. **Question:** What is usable storage?
   **Answer:** Capacity available after redundancy/metadata/headroom overhead.

9. **Question:** What is egress?
   **Answer:** Outbound network data transfer.

10. **Question:** Why separate read/write load?
   **Answer:** Operations have different cost, latency and scaling patterns.

11. **Question:** What is hot-key skew?
   **Answer:** Unequal request distribution concentrated on key/partition.

12. **Question:** Why size for AZ failure?
   **Answer:** Surviving capacity must handle traffic during degraded topology.

13. **Question:** What is retry amplification?
   **Answer:** Additional load from repeated calls after failures/timeouts.

14. **Question:** What does cache working set mean?
   **Answer:** Frequently accessed data subset likely to benefit from cache.

15. **Question:** Why include backups?
   **Answer:** Retention and recovery copies consume storage/bandwidth.

16. **Question:** What is sensitivity analysis?
   **Answer:** Vary inputs to show impact on estimate.

17. **Question:** What is headroom?
   **Answer:** Reserved capacity for growth, burst, failure or maintenance.

18. **Question:** Decimal GB versus GiB?
   **Answer:** GB uses powers of 10; GiB uses powers of 2.

19. **Question:** What is queue stability?
   **Answer:** Service capacity exceeds long-run arrival rate under assumptions.

20. **Question:** Why account for fanout?
   **Answer:** One external request can trigger multiple internal operations.

21. **Question:** What is record-size distribution?
   **Answer:** Range/shape of payload sizes, not just mean.

22. **Question:** Why benchmark?
   **Answer:** Replace uncertain assumed cost/throughput with measured system behavior.

23. **Question:** What is average latency?
   **Answer:** Arithmetic mean request duration.

24. **Question:** Why tail latency?
   **Answer:** Slow fraction can dominate user experience and queueing.

25. **Question:** How report estimate?
   **Answer:** Formula, units, assumptions, range, uncertainty and validation plan.
