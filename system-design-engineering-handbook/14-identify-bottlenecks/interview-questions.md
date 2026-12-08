# Identify Bottlenecks interview questions and answers

1. **Question:** What is bottleneck?
   **Answer:** Resource or stage constraining end-to-end throughput/latency.

2. **Question:** What is saturation?
   **Answer:** Demand exceeds or nears resource serving capacity, often with queue growth.

3. **Question:** What is utilization?
   **Answer:** Fraction of resource capacity in use.

4. **Question:** What is USE?
   **Answer:** Utilization, saturation, errors resource method.

5. **Question:** What is RED?
   **Answer:** Rate, errors, duration request method.

6. **Question:** What is p99?
   **Answer:** 99th percentile latency.

7. **Question:** Why averages mislead?
   **Answer:** Tail delays can be hidden in small request fraction.

8. **Question:** What is Little’s Law?
   **Answer:** Average in-flight work equals arrival rate times average latency.

9. **Question:** What is queue age?
   **Answer:** Wait time of oldest/pending work; can reveal lag beyond depth.

10. **Question:** What is flame graph?
   **Answer:** Profile visualization aggregating stack samples.

11. **Question:** What is lock contention?
   **Answer:** Threads waiting to acquire shared synchronization.

12. **Question:** What is connection pool saturation?
   **Answer:** Demand exhausts available pooled connections, causing waits/failure.

13. **Question:** What is cache hit ratio?
   **Answer:** Fraction requests served from cache under defined denominator.

14. **Question:** Why measure by segment?
   **Answer:** Aggregate metrics hide hot endpoint/key/tenant/region.

15. **Question:** What is benchmark warmup?
   **Answer:** Pre-run allowing runtime/JIT/cache to reach representative state.

16. **Question:** Why one change at a time?
   **Answer:** Identify causal effect and avoid confounding.

17. **Question:** What is bottleneck migration?
   **Answer:** Optimization shifts limiting resource elsewhere.

18. **Question:** How find slow query?
   **Answer:** Trace/query metrics, inspect plan, locks and actual rows/IO.

19. **Question:** What is hot partition?
   **Answer:** Partition receiving disproportionate workload.

20. **Question:** Why test downstream limits?
   **Answer:** Horizontal scaling can amplify dependency demand.

21. **Question:** What is profiling overhead?
   **Answer:** Measurement itself may alter performance behavior.

22. **Question:** What is controlled experiment?
   **Answer:** Change one factor with fixed workload/environment and measured outcome.

23. **Question:** What is capacity headroom?
   **Answer:** Available margin for burst/failure/maintenance.

24. **Question:** How avoid high-cardinality labels?
   **Answer:** Use bounded dimensions/cohorts rather than unique IDs.

25. **Question:** What should optimization report include?
   **Answer:** Baseline, hypothesis, test conditions, outcome and remaining bottleneck.
