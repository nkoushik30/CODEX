# Identify Bottlenecks assessment answer key

1. **Expected answer:** Resource or stage constraining end-to-end throughput/latency.
2. **Expected answer:** Demand exceeds or nears resource serving capacity, often with queue growth.
3. **Expected answer:** Fraction of resource capacity in use.
4. **Expected answer:** Utilization, saturation, errors resource method.
5. **Expected answer:** Rate, errors, duration request method.
6. **Expected answer:** 99th percentile latency.
7. **Expected answer:** Tail delays can be hidden in small request fraction.
8. **Expected answer:** Average in-flight work equals arrival rate times average latency.
9. **Expected answer:** Wait time of oldest/pending work; can reveal lag beyond depth.
10. **Expected answer:** Profile visualization aggregating stack samples.
11. **Expected answer:** Threads waiting to acquire shared synchronization.
12. **Expected answer:** Demand exhausts available pooled connections, causing waits/failure.
13. **Expected answer:** Fraction requests served from cache under defined denominator.
14. **Expected answer:** Aggregate metrics hide hot endpoint/key/tenant/region.
15. **Expected answer:** Pre-run allowing runtime/JIT/cache to reach representative state.
16. **Expected answer:** Identify causal effect and avoid confounding.
17. **Expected answer:** Optimization shifts limiting resource elsewhere.
18. **Expected answer:** Trace/query metrics, inspect plan, locks and actual rows/IO.
19. **Expected answer:** Partition receiving disproportionate workload.
20. **Expected answer:** Horizontal scaling can amplify dependency demand.
21. **Expected answer:** Measurement itself may alter performance behavior.
22. **Expected answer:** Change one factor with fixed workload/environment and measured outcome.
23. **Expected answer:** Available margin for burst/failure/maintenance.
24. **Expected answer:** Use bounded dimensions/cohorts rather than unique IDs.
25. **Expected answer:** Baseline, hypothesis, test conditions, outcome and remaining bottleneck.
26. **Expected answer:** Break down spans/queues by component and correlate with saturation, then profile top contributor.
27. **Expected answer:** For each resource inspect utilization, saturation and errors.
28. **Expected answer:** Measure request rate, errors and duration by service/operation.
29. **Expected answer:** Measure active/idle/waiters, query plan, lock contention, connection limit and downstream.
30. **Expected answer:** Compare arrival and service rate, lag age, key skew, poison retries and consumer capacity.
