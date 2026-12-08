# Infrastructure and Observability interview questions and answers

1. **Question:** What is IaC?
   **Answer:** Declarative/versioned management of infrastructure resources.

2. **Question:** What is Terraform state?
   **Answer:** Mapping of configuration resources to managed real resources and attributes.

3. **Question:** Why lock state?
   **Answer:** Prevent concurrent state mutation.

4. **Question:** What is drift?
   **Answer:** Difference between declared and deployed configuration.

5. **Question:** What is metric?
   **Answer:** Aggregated numeric measurement over time.

6. **Question:** What is structured log?
   **Answer:** Machine-readable event with named fields.

7. **Question:** What is trace?
   **Answer:** Connected spans representing request execution path.

8. **Question:** What is cardinality?
   **Answer:** Number of distinct label combinations/time series.

9. **Question:** Why high cardinality costly?
   **Answer:** Increases storage/indexing/processing and can destabilize telemetry.

10. **Question:** What is SLI?
   **Answer:** Measured service behavior indicator.

11. **Question:** What is SLO?
   **Answer:** Target value/range for an SLI over a period.

12. **Question:** What is error budget?
   **Answer:** Allowed SLI misses implied by SLO.

13. **Question:** What is burn rate?
   **Answer:** Rate of error budget consumption.

14. **Question:** What is symptom alert?
   **Answer:** Alert on user-visible impact rather than only internal cause.

15. **Question:** Why low-cardinality route labels?
   **Answer:** Bound time-series dimensions while retaining useful aggregation.

16. **Question:** What does trace context do?
   **Answer:** Correlates spans across service boundaries.

17. **Question:** What is sampling?
   **Answer:** Selecting subset of traces/events to record.

18. **Question:** Why redaction?
   **Answer:** Prevent secrets/PII from entering telemetry stores.

19. **Question:** What is runbook?
   **Answer:** Actionable incident diagnosis/mitigation instructions.

20. **Question:** Does IaC rollback undo DB migration?
   **Answer:** Not necessarily; data/schema recovery requires separate plan.

21. **Question:** What is drift remediation?
   **Answer:** Controlled reconciliation of deployed state to intended declaration.

22. **Question:** What is burn-rate multi-window alert?
   **Answer:** Combines short and long windows to catch fast and sustained budget loss.

23. **Question:** What is JVM saturation signal?
   **Answer:** Heap/GC, thread/connection pool or CPU/queue pressure.

24. **Question:** What belongs in postmortem?
   **Answer:** Impact timeline, contributing factors, recovery and owned improvements.

25. **Question:** Why validate telemetry in staging?
   **Answer:** Catch missing/incorrect instrumentation before production incident.
