# Amazon SageMaker AI interview questions and answers

1. **Question:** What is SageMaker Processing?
   **Answer:** Managed execution for data processing/evaluation jobs.

2. **Question:** What is SageMaker Training?
   **Answer:** Managed training job on selected compute.

3. **Question:** What is SageMaker Batch Transform?
   **Answer:** Batch inference over stored dataset.

4. **Question:** What is real-time endpoint?
   **Answer:** Persistent hosted inference endpoint for low-latency calls.

5. **Question:** What is async inference?
   **Answer:** Managed queued inference for larger/longer requests.

6. **Question:** What is serverless inference?
   **Answer:** Managed on-demand endpoint option for intermittent bounded workloads.

7. **Question:** What is SageMaker Pipeline?
   **Answer:** Managed workflow orchestration for ML stages.

8. **Question:** What is Model Registry?
   **Answer:** Versioned model catalog with approval/lifecycle metadata.

9. **Question:** What is Feature Store?
   **Answer:** Online/offline feature management storage.

10. **Question:** What is Model Monitor?
   **Answer:** Tooling to capture/monitor input/model quality signals.

11. **Question:** Why VPC configuration?
   **Answer:** Control network path and data access boundaries.

12. **Question:** What is execution role?
   **Answer:** IAM role assumed by SageMaker job/endpoint.

13. **Question:** How checkpoint Spot training?
   **Answer:** Persist recoverable state to durable storage and resume after interruption.

14. **Question:** What is multi-model endpoint?
   **Answer:** Host multiple models on shared endpoint infrastructure.

15. **Question:** What is endpoint variant?
   **Answer:** Model/configuration serving traffic as one deployment variant.

16. **Question:** What is data capture?
   **Answer:** Store sampled endpoint request/response data for monitoring.

17. **Question:** Why control data capture?
   **Answer:** Payload may contain sensitive information and incur storage cost.

18. **Question:** What is distributed training?
   **Answer:** Train across multiple workers/nodes with communication strategy.

19. **Question:** Why request quota increase?
   **Answer:** Account/region defaults can limit instance or endpoint provisioning.

20. **Question:** What is lifecycle config?
   **Answer:** Bootstrap script/configuration for notebook instance.

21. **Question:** How autoscale endpoint?
   **Answer:** Scale from invocation/concurrency/latency signals with warmup and quotas.

22. **Question:** What is deployment guardrail?
   **Answer:** Controls for traffic shift, alarms and rollback in managed deployment.

23. **Question:** Why register model?
   **Answer:** Capture approved artifact lineage and promotion state.

24. **Question:** What does managed service not manage?
   **Answer:** Customer data access, model validity, cost, security settings and recovery still need design.

25. **Question:** How reduce notebook cost?
   **Answer:** Right-size, auto-stop, quotas and dedicated ephemeral usage.
