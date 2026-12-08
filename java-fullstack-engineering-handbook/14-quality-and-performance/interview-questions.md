# Software Quality and Performance interview questions and answers

1. **Question:** What does p95 mean?
   **Answer:** 95% of observed samples are at or below percentile value under method.

2. **Question:** Why not report average alone?
   **Answer:** It hides slow tail requests.

3. **Question:** What is JMH for?
   **Answer:** JVM microbenchmarks with warmup/fork/measurement controls.

4. **Question:** What is JFR?
   **Answer:** JVM Flight Recorder for low-overhead runtime event/profile data.

5. **Question:** What is warmup?
   **Answer:** Allow JIT/runtime to reach representative state before measurement.

6. **Question:** What is load testing?
   **Answer:** Measure behavior at expected workload/capacity.

7. **Question:** What is stress testing?
   **Answer:** Push beyond normal capacity to observe failure/overload behavior.

8. **Question:** What is soak testing?
   **Answer:** Sustained run to detect long-term leaks/degradation.

9. **Question:** What is throughput?
   **Answer:** Completed work per unit time.

10. **Question:** What is tail latency?
   **Answer:** High percentile response-time behavior.

11. **Question:** What is bottleneck?
   **Answer:** Resource or component limiting workload performance.

12. **Question:** Why profile before optimizing?
   **Answer:** Identify actual limiting cost rather than guessing.

13. **Question:** What should benchmark report?
   **Answer:** JDK, hardware, input, warmup, forks, samples, flags and method.

14. **Question:** Does p99 on 100 samples give strong tail evidence?
   **Answer:** No; there are too few observations.

15. **Question:** What is backpressure?
   **Answer:** Constrain producers when downstream cannot keep pace.

16. **Question:** What is load shedding?
   **Answer:** Reject lower-priority work to preserve critical capacity.

17. **Question:** Why compare same workload?
   **Answer:** Changes in workload confound performance comparison.

18. **Question:** What does line coverage imply for quality?
   **Answer:** Execution only, not behavior correctness.

19. **Question:** What is error budget?
   **Answer:** Allowed failure against a service objective.

20. **Question:** Why monitor resource trends?
   **Answer:** Detect leaks/saturation before user-facing incident.

21. **Question:** What is JIT?
   **Answer:** Just-in-time compilation of code during runtime.

22. **Question:** What does GC pause affect?
   **Answer:** Latency/throughput due to stop-the-world or concurrent work effects.

23. **Question:** What does fixture compute?
   **Answer:** Nearest-rank percentile from finite input samples.

24. **Question:** Does fixture benchmark JVM?
   **Answer:** No.

25. **Question:** What is a quality attribute scenario?
   **Answer:** Stimulus, environment, response and measurable response criterion.
