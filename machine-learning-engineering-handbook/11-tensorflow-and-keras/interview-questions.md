# TensorFlow and Keras interview questions and answers

1. **Question:** What is a TensorFlow tensor?
   **Answer:** Multi-dimensional value with dtype/device semantics and optional gradient tracking.

2. **Question:** What does Keras compile set?
   **Answer:** Optimizer, loss and metrics for training/evaluation.

3. **Question:** Does a metric drive gradients?
   **Answer:** Usually no; loss defines optimized objective.

4. **Question:** What does from_logits=True mean?
   **Answer:** Loss receives raw scores rather than probabilities.

5. **Question:** What is tf.data?
   **Answer:** Composable dataset pipeline for reading, transforming and batching data.

6. **Question:** Why prefetch?
   **Answer:** Overlap data preparation and device work when beneficial.

7. **Question:** Why cache placement matters?
   **Answer:** It changes what gets recomputed/frozen and data freshness/augmentation behavior.

8. **Question:** What does custom loop cost?
   **Answer:** More control but user owns gradient, metric, checkpoint and distribution details.

9. **Question:** What is model serialization test?
   **Answer:** Verify saved artifact can load and meet input/output contract.

10. **Question:** Why pin framework version?
   **Answer:** API, kernel and serialization behavior can vary by release.

11. **Question:** What does determinism require?
   **Answer:** Seeds plus deterministic operations/environment, with supported limitations.

12. **Question:** What is mixed precision?
   **Answer:** Use lower precision selectively for speed/memory with numeric safeguards.

13. **Question:** What should checkpoint store?
   **Answer:** Model and optimizer state plus progress/config/randomness as needed.

14. **Question:** What is input signature?
   **Answer:** Explicit shape/dtype contract for serving function.

15. **Question:** Why avoid Python callback in input path?
   **Answer:** It can bottleneck graph/parallel execution.

16. **Question:** What does this example model output?
   **Answer:** One logit per input example.

17. **Question:** What loss matches binary logits?
   **Answer:** Binary cross entropy with from_logits=True.

18. **Question:** Does TensorFlow runtime exist here?
   **Answer:** No.

19. **Question:** What did py_compile validate?
   **Answer:** Syntax, not framework imports/APIs or model execution.

20. **Question:** Why compare baseline?
   **Answer:** Context for whether complexity adds value.

21. **Question:** What is validation leakage?
   **Answer:** Selection/training sees information from held-out evaluation.

22. **Question:** What is a serving schema?
   **Answer:** Documented, checked input shape/type/semantic contract.

23. **Question:** Why monitor inference memory/latency?
   **Answer:** Production constraints can differ from training.

24. **Question:** Can AUC alone set decision threshold?
   **Answer:** No.

25. **Question:** What remains unverified?
   **Answer:** Framework API run, gradient, training, serialization and device performance.
