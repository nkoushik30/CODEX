# Metrics and Monitoring interview questions and answers

1. **Question:** What is a metric?
   **Answer:** Numeric measurement aggregated over time/dimensions.

2. **Question:** What is a counter?
   **Answer:** Monotonically increasing count except reset.

3. **Question:** What is a gauge?
   **Answer:** Point-in-time value that can rise/fall.

4. **Question:** What is a histogram?
   **Answer:** Distribution buckets/sums/counts useful for latency.

5. **Question:** What is a summary metric?
   **Answer:** Observation summary/quantiles, implementation-dependent.

6. **Question:** What is a denominator?
   **Answer:** Eligible population used to compute a ratio.

7. **Question:** What is cardinality?
   **Answer:** Number of unique label combinations/series.

8. **Question:** What is RED?
   **Answer:** Rate, errors, duration.

9. **Question:** What is USE?
   **Answer:** Utilization, saturation, errors.

10. **Question:** What is burn rate?
   **Answer:** Current error-budget consumption pace relative to objective.

11. **Question:** Why report sample count?
   **Answer:** Interpret metric precision and avoid comparing sparse cohorts.

12. **Question:** What is error budget?
   **Answer:** Allowed unreliability from SLO target/window.

13. **Question:** What is missing-data policy?
   **Answer:** Rule for absent metric points in query/alert.

14. **Question:** Why use milliseconds consistently?
   **Answer:** Avoid unit mismatch in latency queries and thresholds.

15. **Question:** What is queue age?
   **Answer:** Time oldest outstanding work has waited.

16. **Question:** What is service rate?
   **Answer:** Completed work per unit time.

17. **Question:** What is instrumentation boundary?
   **Answer:** Point in request lifecycle where event is counted.

18. **Question:** What is label?
   **Answer:** Dimension used to partition metric series.

19. **Question:** Why avoid unbounded labels?
   **Answer:** Series explosion causes storage and query cost.

20. **Question:** How calculate success rate?
   **Answer:** Good eligible events divided by total eligible events.

21. **Question:** What is latency percentile?
   **Answer:** Value below which a given fraction of observed requests fall.

22. **Question:** What is SLO window?
   **Answer:** Time interval over which target is evaluated.

23. **Question:** What is alert deduplication?
   **Answer:** Group repeated notifications for same incident.

24. **Question:** Why separate page and ticket?
   **Answer:** Urgent user harm needs immediate response; nonurgent trends can be tracked.

25. **Question:** How validate SLO query?
   **Answer:** Compare output to hand-calculated raw event examples and edge cases.
