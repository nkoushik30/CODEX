# Performance Engineering interview questions and answers

1. **Question:** What is performance engineering?
   **Answer:** Systematic measurement/design to meet workload performance goals.

2. **Question:** What is throughput?
   **Answer:** Useful work completed per unit time.

3. **Question:** What is latency?
   **Answer:** Elapsed time for an operation.

4. **Question:** What is tail latency?
   **Answer:** High-percentile response time experienced by slower requests.

5. **Question:** What is bottleneck?
   **Answer:** Resource or stage limiting overall throughput/latency.

6. **Question:** What is profiling?
   **Answer:** Measure execution/resource cost by code path.

7. **Question:** What is load testing?
   **Answer:** Exercise system under representative or target workload.

8. **Question:** What is stress testing?
   **Answer:** Push beyond expected load to find limits/failure behavior.

9. **Question:** What is soak test?
   **Answer:** Run extended workload to detect leaks/gradual degradation.

10. **Question:** What is open-loop load?
   **Answer:** Issue requests on schedule independent of response completion.

11. **Question:** What is coordinated omission?
   **Answer:** Closed-loop load hides long delays by issuing fewer requests during slowdown.

12. **Question:** Why measure p99?
   **Answer:** Expose tail behavior hidden by average/median.

13. **Question:** What is queueing theory relevance?
   **Answer:** Arrival rates near service capacity can cause rapidly growing wait time.

14. **Question:** What is saturation?
   **Answer:** Resource demand approaches/exceeds service capacity.

15. **Question:** Why include warmup?
   **Answer:** JIT/cache/model loading can distort steady-state measurements.

16. **Question:** What is cache hit rate?
   **Answer:** Share of requests served from cache.

17. **Question:** What is Amdahl’s law?
   **Answer:** Speedup limited by serial fraction of workload.

18. **Question:** What is p50?
   **Answer:** Median latency.

19. **Question:** Why use representative data?
   **Answer:** Payload size/skew affects compute, memory and query path.

20. **Question:** What is backpressure?
   **Answer:** Control mechanism limiting accepted work when downstream capacity is constrained.

21. **Question:** How compare benchmarks?
   **Answer:** Same environment, workload, warmup, quality and repetitions.

22. **Question:** What is resource utilization?
   **Answer:** Fraction of resource capacity used.

23. **Question:** Why CPU alone insufficient?
   **Answer:** Work may be constrained by memory/I/O/network/lock/GPU queue.

24. **Question:** What is capacity headroom?
   **Answer:** Unused capacity reserved for peaks/failures/growth.

25. **Question:** How validate optimization?
   **Answer:** Repeat benchmark and correctness/regression tests under target workload.
