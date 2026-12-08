# LLM Serving and Optimization interview questions and answers

1. **Question:** What is inference serving?
   **Answer:** Executing a trained model to handle production prediction/generation requests.

2. **Question:** What is dynamic batching?
   **Answer:** Combining concurrent requests into batches to improve accelerator efficiency.

3. **Question:** What is batch wait time?
   **Answer:** Added latency while requests are collected for a larger batch.

4. **Question:** What is KV cache?
   **Answer:** Stored attention keys/values from prior tokens to avoid recomputing during generation.

5. **Question:** Why does context length affect memory?
   **Answer:** More tokens increase KV state and often compute and prefill cost.

6. **Question:** What is quantization?
   **Answer:** Representing weights/activations with reduced numeric precision.

7. **Question:** Does quantization always improve speed?
   **Answer:** No; hardware kernels, bandwidth and workload determine gains.

8. **Question:** What is admission control?
   **Answer:** Bound/shape incoming work so service does not accept beyond safe capacity.

9. **Question:** Why bound token budget?
   **Answer:** Generation length drives latency and compute cost.

10. **Question:** What is autoscaling lag?
   **Answer:** Time before added capacity is ready, including model load and accelerator provisioning.

11. **Question:** What is queue age?
   **Answer:** Time oldest pending request has waited.

12. **Question:** What is tail latency?
   **Answer:** High percentile request latency such as p95/p99.

13. **Question:** Why measure cost per request?
   **Answer:** Connect resource consumption to useful workload and compare serving options.

14. **Question:** What is shadow traffic?
   **Answer:** Duplicate requests to candidate version without serving its output to users.

15. **Question:** What is canary rollout?
   **Answer:** Serve a limited cohort on a new version and compare predefined health/quality metrics.

16. **Question:** What is model artifact immutability?
   **Answer:** A versioned artifact is not changed in place after deployment.

17. **Question:** How cache model output safely?
   **Answer:** Key by all relevant identity/model/prompt/context inputs and honor privacy/deletion.

18. **Question:** What is graceful degradation?
   **Answer:** Predictable reduced service under load or dependency failure.

19. **Question:** Why cancel inference?
   **Answer:** Release scarce capacity when client abandons request.

20. **Question:** What is throughput?
   **Answer:** Completed useful work per unit time.

21. **Question:** What is saturation?
   **Answer:** Demand approaches or exceeds resource capacity.

22. **Question:** Why benchmark sequence distribution?
   **Answer:** Average lengths hide memory and latency behavior of long requests.

23. **Question:** What should model endpoint log?
   **Answer:** Minimal safe metadata for latency/error/version, not secrets or unnecessary prompt data.

24. **Question:** What does GPU utilization prove?
   **Answer:** Only activity, not good throughput, latency or quality.

25. **Question:** How roll back serving model?
   **Answer:** Route traffic to immutable known-good artifact and verify task/safety health.
