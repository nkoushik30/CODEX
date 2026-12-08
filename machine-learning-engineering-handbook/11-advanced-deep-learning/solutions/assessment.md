# Advanced Deep Learning assessment answer key

1. **Expected answer:** Identity path that can ease gradient propagation.
2. **Expected answer:** Features using batch statistics in training and running estimates at inference.
3. **Expected answer:** Feature dimensions within an example, independent of batch stats.
4. **Expected answer:** Randomly masks activations during training.
5. **Expected answer:** Masking is disabled/scaled behavior becomes deterministic.
6. **Expected answer:** Reuse pretrained representations/weights for a related task.
7. **Expected answer:** Training and deployment distributions differ.
8. **Expected answer:** Computes interactions among query/key/value representations.
9. **Expected answer:** Attention alone does not encode token order.
10. **Expected answer:** Quadratic in sequence length for full attention.
11. **Expected answer:** Use lower precision for selected computations to improve resource efficiency.
12. **Expected answer:** Sum gradients across microbatches before optimizer update.
13. **Expected answer:** To match intended average gradient over effective batch.
14. **Expected answer:** Replicas process different batches and aggregate gradients.
15. **Expected answer:** Model computation/parameters distributed across devices.
16. **Expected answer:** Benchmark examples may have appeared in pretraining data.
17. **Expected answer:** Prevent selected pretrained parameters from updating.
18. **Expected answer:** Does not depend on batch-wide statistics.
19. **Expected answer:** Weights plus optimizer/scheduler/progress/RNG as needed for resume.
20. **Expected answer:** No.
21. **Expected answer:** Same splits, compute budget and quality/latency/cost criteria.
22. **Expected answer:** Data leakage, wrong objective or distribution mismatch.
23. **Expected answer:** Remove/change component to measure contribution under controlled evaluation.
24. **Expected answer:** Aggregate quality can conceal unequal error patterns.
25. **Expected answer:** No; compare to credible baseline and operational requirements.
26. **Expected answer:** Ensure tensor dimensions align and test gradient/shape behavior.
27. **Expected answer:** Use BatchNorm for batch-statistics assumptions or LayerNorm per example/features.
28. **Expected answer:** Enable during training and disable in evaluation; verify module mode.
29. **Expected answer:** Check domain gap, freeze schedule, license and pretraining/data contamination.
30. **Expected answer:** Estimate sequence-length quadratic memory/compute and batch budget.
