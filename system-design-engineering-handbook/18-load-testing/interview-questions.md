# Load Testing interview questions and answers

1. **Question:** What is load testing?
   **Answer:** Measure system under expected or target workload.

2. **Question:** What is stress testing?
   **Answer:** Push beyond expected capacity to observe failure limits.

3. **Question:** What is soak testing?
   **Answer:** Sustain load to expose leaks and degradation.

4. **Question:** What is spike test?
   **Answer:** Sudden demand increase to assess burst response.

5. **Question:** What is open-loop load?
   **Answer:** Requests launched on target schedule independent of response.

6. **Question:** What is closed-loop load?
   **Answer:** Clients issue next request after prior response.

7. **Question:** What is coordinated omission?
   **Answer:** Load generator suppresses scheduled requests during slow responses, hiding latency.

8. **Question:** What is offered load?
   **Answer:** Intended incoming demand before service completion.

9. **Question:** What is throughput?
   **Answer:** Successful useful operations per unit time.

10. **Question:** What is concurrency?
   **Answer:** Number of simultaneously active requests/users.

11. **Question:** What is p99?
   **Answer:** Latency threshold covering 99 percent of measured requests.

12. **Question:** Why show sample count?
   **Answer:** Quantiles are unreliable with sparse observations.

13. **Question:** What is warmup?
   **Answer:** Initial period excluded/observed separately for caches/JIT/model startup.

14. **Question:** What is saturation?
   **Answer:** Resource demand nearing capacity.

15. **Question:** What is queue age?
   **Answer:** Wait time of oldest outstanding request.

16. **Question:** How validate load generator?
   **Answer:** Check generator resource headroom and compare offered vs achieved rate.

17. **Question:** What is representative payload?
   **Answer:** Request distribution matching real sizes/content patterns.

18. **Question:** Why test N-1?
   **Answer:** Validate capacity with one failure domain unavailable.

19. **Question:** What is a safe abort criterion?
   **Answer:** Predefined user impact, error, resource or data safety threshold.

20. **Question:** Why separate cold/warm cache?
   **Answer:** Cache state changes latency and backend load substantially.

21. **Question:** What is recovery time after load?
   **Answer:** Time to return to normal SLI/capacity after pressure ends.

22. **Question:** What is headroom?
   **Answer:** Capacity above measured demand for growth/failures.

23. **Question:** How report test?
   **Answer:** Load model, environment, duration, metrics, limits, findings and confidence.

24. **Question:** Does synthetic load predict exact production?
   **Answer:** No; results depend on workload/environment fidelity.

25. **Question:** Why use idempotent test operations?
   **Answer:** Avoid duplicated side effects and simplify cleanup.
