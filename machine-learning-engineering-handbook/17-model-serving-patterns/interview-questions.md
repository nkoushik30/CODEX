# Model-Serving Patterns interview questions and answers

1. **Question:** What is batch inference?
   **Answer:** Generate predictions over a stored dataset on a schedule or job.

2. **Question:** What is online inference?
   **Answer:** Produce prediction in response to an interactive request.

3. **Question:** What is async inference?
   **Answer:** Accept work for later execution and expose durable status/result retrieval.

4. **Question:** What is model multiplexing?
   **Answer:** Serve multiple models from shared infrastructure/process resources.

5. **Question:** What is model ensemble?
   **Answer:** Combine outputs from multiple models.

6. **Question:** What is edge inference?
   **Answer:** Run model on device or near data source.

7. **Question:** What is cold start?
   **Answer:** Delay to initialize worker/model after inactivity or scale event.

8. **Question:** What is model warmup?
   **Answer:** Load/execute representative path to initialize runtime and kernels.

9. **Question:** What is feature freshness?
   **Answer:** How recently feature values reflect source events.

10. **Question:** What is point-in-time correctness?
   **Answer:** Use only data available at prediction time.

11. **Question:** How make batch jobs idempotent?
   **Answer:** Stable output key and checkpoint with safe overwrite/deduplication.

12. **Question:** What is model fallback?
   **Answer:** Approved alternate model or behavior when primary unavailable.

13. **Question:** Why calibrate ensemble output?
   **Answer:** Combined scores may not correspond to valid probabilities.

14. **Question:** What is data locality?
   **Answer:** Compute placed near data to reduce transfer/latency or support privacy.

15. **Question:** What is TCO?
   **Answer:** Total cost across compute, operations, storage and supporting infrastructure.

16. **Question:** What is quality-adjusted throughput?
   **Answer:** Rate of useful predictions meeting quality criteria, not raw request count.

17. **Question:** How isolate tenants?
   **Answer:** Quota, queue, memory and authorization boundaries.

18. **Question:** What is model artifact prefetch?
   **Answer:** Download/load candidate before switching traffic.

19. **Question:** Why account for version overlap?
   **Answer:** Old and new workers coexist during rollout and consume resources.

20. **Question:** What is online feature store?
   **Answer:** Low-latency service returning feature values for prediction.

21. **Question:** What is drift?
   **Answer:** Distribution/behavior change that can reduce model performance.

22. **Question:** When use edge?
   **Answer:** Local latency/privacy/offline benefits justify device constraints and update burden.

23. **Question:** How serve long jobs?
   **Answer:** Queue, durable status, bounded retries and completion contract.

24. **Question:** What is deterministic cohorting?
   **Answer:** Stable assignment of request/tenant to release variant.

25. **Question:** What is graceful fallback?
   **Answer:** Safe response under model unavailability with known quality/contract limitations.
