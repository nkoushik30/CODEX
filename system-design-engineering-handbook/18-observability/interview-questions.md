# Observability interview questions and answers

1. **Question:** What is observability?
   **Answer:** Ability to infer internal system state from emitted telemetry.

2. **Question:** What are metrics?
   **Answer:** Aggregated numeric time series with labels.

3. **Question:** What are logs?
   **Answer:** Timestamped event records with contextual fields.

4. **Question:** What are traces?
   **Answer:** Causal spans following request across components.

5. **Question:** What is RED?
   **Answer:** Rate, errors, duration for request services.

6. **Question:** What is USE?
   **Answer:** Utilization, saturation, errors for resources.

7. **Question:** What is high cardinality?
   **Answer:** Too many unique label combinations/time series.

8. **Question:** Why avoid customer ID labels?
   **Answer:** Unbounded cardinality and privacy risk.

9. **Question:** What is trace context propagation?
   **Answer:** Carry trace IDs over service and message boundaries.

10. **Question:** What is sampling?
   **Answer:** Retain a subset of telemetry to control volume.

11. **Question:** What is tail sampling?
   **Answer:** Make sampling decision after observing trace outcome/duration.

12. **Question:** What is SLI?
   **Answer:** Measured user-relevant reliability indicator.

13. **Question:** What is alert fatigue?
   **Answer:** Reduced responsiveness from noisy/low-value alarms.

14. **Question:** What is actionable alert?
   **Answer:** Indicates impact and owner/action under a defined urgency.

15. **Question:** Why monitor telemetry pipeline?
   **Answer:** Detect blind spots caused by dropped/missing data.

16. **Question:** What is structured logging?
   **Answer:** Consistent machine-readable event schema.

17. **Question:** What is log redaction?
   **Answer:** Remove or mask sensitive fields before storage/export.

18. **Question:** What is dashboard?
   **Answer:** Visualized signals for operational questions/trends.

19. **Question:** What is exemplars?
   **Answer:** Links from metric points to representative traces.

20. **Question:** How instrument async trace?
   **Answer:** Inject/extract trace context in queue/message metadata.

21. **Question:** Why use monotonic time?
   **Answer:** Reliable elapsed duration despite wall-clock changes.

22. **Question:** What is histogram?
   **Answer:** Distribution aggregation useful for latency quantiles.

23. **Question:** What is p99 latency?
   **Answer:** Latency value at 99th percentile under measured sample.

24. **Question:** Why not page on CPU alone?
   **Answer:** High resource use may not correspond to user harm/action.

25. **Question:** What belongs in telemetry schema?
   **Answer:** Stable field meaning, units, dimensions, privacy and ownership.
