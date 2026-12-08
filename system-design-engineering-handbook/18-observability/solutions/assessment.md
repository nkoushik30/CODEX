# Observability assessment answer key

1. **Expected answer:** Ability to infer internal system state from emitted telemetry.
2. **Expected answer:** Aggregated numeric time series with labels.
3. **Expected answer:** Timestamped event records with contextual fields.
4. **Expected answer:** Causal spans following request across components.
5. **Expected answer:** Rate, errors, duration for request services.
6. **Expected answer:** Utilization, saturation, errors for resources.
7. **Expected answer:** Too many unique label combinations/time series.
8. **Expected answer:** Unbounded cardinality and privacy risk.
9. **Expected answer:** Carry trace IDs over service and message boundaries.
10. **Expected answer:** Retain a subset of telemetry to control volume.
11. **Expected answer:** Make sampling decision after observing trace outcome/duration.
12. **Expected answer:** Measured user-relevant reliability indicator.
13. **Expected answer:** Reduced responsiveness from noisy/low-value alarms.
14. **Expected answer:** Indicates impact and owner/action under a defined urgency.
15. **Expected answer:** Detect blind spots caused by dropped/missing data.
16. **Expected answer:** Consistent machine-readable event schema.
17. **Expected answer:** Remove or mask sensitive fields before storage/export.
18. **Expected answer:** Visualized signals for operational questions/trends.
19. **Expected answer:** Links from metric points to representative traces.
20. **Expected answer:** Inject/extract trace context in queue/message metadata.
21. **Expected answer:** Reliable elapsed duration despite wall-clock changes.
22. **Expected answer:** Distribution aggregation useful for latency quantiles.
23. **Expected answer:** Latency value at 99th percentile under measured sample.
24. **Expected answer:** High resource use may not correspond to user harm/action.
25. **Expected answer:** Stable field meaning, units, dimensions, privacy and ownership.
26. **Expected answer:** Show rate/errors/duration by service/route and cohort, with useful p95/p99 and ownership.
27. **Expected answer:** Measure CPU/memory/thread/queue/connection/disk and relate to user impact thresholds.
28. **Expected answer:** Propagate trace context, span boundaries, sampling policy and safe attributes across async edges.
29. **Expected answer:** Use bounded labels and move identifiers to controlled logs/traces; monitor series growth.
30. **Expected answer:** Define schema, severity, timestamp, correlation, redaction and retention.
