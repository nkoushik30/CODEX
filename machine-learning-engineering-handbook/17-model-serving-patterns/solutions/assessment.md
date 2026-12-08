# Model-Serving Patterns assessment answer key

1. **Expected answer:** Generate predictions over a stored dataset on a schedule or job.
2. **Expected answer:** Produce prediction in response to an interactive request.
3. **Expected answer:** Accept work for later execution and expose durable status/result retrieval.
4. **Expected answer:** Serve multiple models from shared infrastructure/process resources.
5. **Expected answer:** Combine outputs from multiple models.
6. **Expected answer:** Run model on device or near data source.
7. **Expected answer:** Delay to initialize worker/model after inactivity or scale event.
8. **Expected answer:** Load/execute representative path to initialize runtime and kernels.
9. **Expected answer:** How recently feature values reflect source events.
10. **Expected answer:** Use only data available at prediction time.
11. **Expected answer:** Stable output key and checkpoint with safe overwrite/deduplication.
12. **Expected answer:** Approved alternate model or behavior when primary unavailable.
13. **Expected answer:** Combined scores may not correspond to valid probabilities.
14. **Expected answer:** Compute placed near data to reduce transfer/latency or support privacy.
15. **Expected answer:** Total cost across compute, operations, storage and supporting infrastructure.
16. **Expected answer:** Rate of useful predictions meeting quality criteria, not raw request count.
17. **Expected answer:** Quota, queue, memory and authorization boundaries.
18. **Expected answer:** Download/load candidate before switching traffic.
19. **Expected answer:** Old and new workers coexist during rollout and consume resources.
20. **Expected answer:** Low-latency service returning feature values for prediction.
21. **Expected answer:** Distribution/behavior change that can reduce model performance.
22. **Expected answer:** Local latency/privacy/offline benefits justify device constraints and update burden.
23. **Expected answer:** Queue, durable status, bounded retries and completion contract.
24. **Expected answer:** Stable assignment of request/tenant to release variant.
25. **Expected answer:** Safe response under model unavailability with known quality/contract limitations.
26. **Expected answer:** Compare freshness, request latency, throughput, cost, feature availability and operational fit.
27. **Expected answer:** Persist operation state, idempotency key, queue contract, cancellation, completion notification and expiry.
28. **Expected answer:** Share workers across compatible models while isolating memory, load time, tenant capacity and version routing.
29. **Expected answer:** Define constituent availability, deadline allocation, output calibration, missing-member behavior and cost.
30. **Expected answer:** Evaluate privacy, offline operation, hardware limits, update security and model drift versus cloud control.
