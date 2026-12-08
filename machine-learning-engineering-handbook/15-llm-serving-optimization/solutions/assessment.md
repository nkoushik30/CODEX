# LLM Serving and Optimization assessment answer key

1. **Expected answer:** Executing a trained model to handle production prediction/generation requests.
2. **Expected answer:** Combining concurrent requests into batches to improve accelerator efficiency.
3. **Expected answer:** Added latency while requests are collected for a larger batch.
4. **Expected answer:** Stored attention keys/values from prior tokens to avoid recomputing during generation.
5. **Expected answer:** More tokens increase KV state and often compute and prefill cost.
6. **Expected answer:** Representing weights/activations with reduced numeric precision.
7. **Expected answer:** No; hardware kernels, bandwidth and workload determine gains.
8. **Expected answer:** Bound/shape incoming work so service does not accept beyond safe capacity.
9. **Expected answer:** Generation length drives latency and compute cost.
10. **Expected answer:** Time before added capacity is ready, including model load and accelerator provisioning.
11. **Expected answer:** Time oldest pending request has waited.
12. **Expected answer:** High percentile request latency such as p95/p99.
13. **Expected answer:** Connect resource consumption to useful workload and compare serving options.
14. **Expected answer:** Duplicate requests to candidate version without serving its output to users.
15. **Expected answer:** Serve a limited cohort on a new version and compare predefined health/quality metrics.
16. **Expected answer:** A versioned artifact is not changed in place after deployment.
17. **Expected answer:** Key by all relevant identity/model/prompt/context inputs and honor privacy/deletion.
18. **Expected answer:** Predictable reduced service under load or dependency failure.
19. **Expected answer:** Release scarce capacity when client abandons request.
20. **Expected answer:** Completed useful work per unit time.
21. **Expected answer:** Demand approaches or exceeds resource capacity.
22. **Expected answer:** Average lengths hide memory and latency behavior of long requests.
23. **Expected answer:** Minimal safe metadata for latency/error/version, not secrets or unnecessary prompt data.
24. **Expected answer:** Only activity, not good throughput, latency or quality.
25. **Expected answer:** Route traffic to immutable known-good artifact and verify task/safety health.
26. **Expected answer:** Measure task quality, p95/p99 latency, throughput, availability, cost/request and error/refusal across workload cohorts.
27. **Expected answer:** Benchmark dynamic/static batch size, queue wait and memory against latency target and throughput.
28. **Expected answer:** Estimate context/concurrency footprint, use paging/cache sharing or quantization where supported, then validate quality and tail latency.
29. **Expected answer:** Compare supported formats and representative prompts for task quality, memory, throughput and hardware compatibility.
30. **Expected answer:** Use queue depth/age, in-flight work and accelerator utilization with cold-start lead time and saturation guard.
