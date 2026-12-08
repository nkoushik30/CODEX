# Advanced Deep Learning interview questions and answers

1. **Question:** What does residual connection provide?
   **Answer:** Identity path that can ease gradient propagation.

2. **Question:** What does BatchNorm normalize?
   **Answer:** Features using batch statistics in training and running estimates at inference.

3. **Question:** What does LayerNorm normalize?
   **Answer:** Feature dimensions within an example, independent of batch stats.

4. **Question:** What is dropout?
   **Answer:** Randomly masks activations during training.

5. **Question:** What changes in dropout eval mode?
   **Answer:** Masking is disabled/scaled behavior becomes deterministic.

6. **Question:** What is transfer learning?
   **Answer:** Reuse pretrained representations/weights for a related task.

7. **Question:** What is domain shift?
   **Answer:** Training and deployment distributions differ.

8. **Question:** What is self-attention?
   **Answer:** Computes interactions among query/key/value representations.

9. **Question:** Why positional encoding?
   **Answer:** Attention alone does not encode token order.

10. **Question:** What is attention complexity commonly?
   **Answer:** Quadratic in sequence length for full attention.

11. **Question:** What is mixed precision?
   **Answer:** Use lower precision for selected computations to improve resource efficiency.

12. **Question:** What is gradient accumulation?
   **Answer:** Sum gradients across microbatches before optimizer update.

13. **Question:** Why adjust accumulation loss scale?
   **Answer:** To match intended average gradient over effective batch.

14. **Question:** What is data parallelism?
   **Answer:** Replicas process different batches and aggregate gradients.

15. **Question:** What is model parallelism?
   **Answer:** Model computation/parameters distributed across devices.

16. **Question:** Why check pretraining contamination?
   **Answer:** Benchmark examples may have appeared in pretraining data.

17. **Question:** What is freezing layers?
   **Answer:** Prevent selected pretrained parameters from updating.

18. **Question:** What is LayerNorm benefit at small batch?
   **Answer:** Does not depend on batch-wide statistics.

19. **Question:** What should checkpoint contain?
   **Answer:** Weights plus optimizer/scheduler/progress/RNG as needed for resume.

20. **Question:** Does residual syntax compile prove gradients?
   **Answer:** No.

21. **Question:** How compare architecture candidates?
   **Answer:** Same splits, compute budget and quality/latency/cost criteria.

22. **Question:** What can dropout fail to fix?
   **Answer:** Data leakage, wrong objective or distribution mismatch.

23. **Question:** What is an ablation?
   **Answer:** Remove/change component to measure contribution under controlled evaluation.

24. **Question:** Why monitor subgroup behavior?
   **Answer:** Aggregate quality can conceal unequal error patterns.

25. **Question:** Is complex model automatically better?
   **Answer:** No; compare to credible baseline and operational requirements.
