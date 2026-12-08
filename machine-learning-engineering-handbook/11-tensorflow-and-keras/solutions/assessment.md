# TensorFlow and Keras assessment answer key

1. **Expected answer:** Multi-dimensional value with dtype/device semantics and optional gradient tracking.
2. **Expected answer:** Optimizer, loss and metrics for training/evaluation.
3. **Expected answer:** Usually no; loss defines optimized objective.
4. **Expected answer:** Loss receives raw scores rather than probabilities.
5. **Expected answer:** Composable dataset pipeline for reading, transforming and batching data.
6. **Expected answer:** Overlap data preparation and device work when beneficial.
7. **Expected answer:** It changes what gets recomputed/frozen and data freshness/augmentation behavior.
8. **Expected answer:** More control but user owns gradient, metric, checkpoint and distribution details.
9. **Expected answer:** Verify saved artifact can load and meet input/output contract.
10. **Expected answer:** API, kernel and serialization behavior can vary by release.
11. **Expected answer:** Seeds plus deterministic operations/environment, with supported limitations.
12. **Expected answer:** Use lower precision selectively for speed/memory with numeric safeguards.
13. **Expected answer:** Model and optimizer state plus progress/config/randomness as needed.
14. **Expected answer:** Explicit shape/dtype contract for serving function.
15. **Expected answer:** It can bottleneck graph/parallel execution.
16. **Expected answer:** One logit per input example.
17. **Expected answer:** Binary cross entropy with from_logits=True.
18. **Expected answer:** No.
19. **Expected answer:** Syntax, not framework imports/APIs or model execution.
20. **Expected answer:** Context for whether complexity adds value.
21. **Expected answer:** Selection/training sees information from held-out evaluation.
22. **Expected answer:** Documented, checked input shape/type/semantic contract.
23. **Expected answer:** Production constraints can differ from training.
24. **Expected answer:** No.
25. **Expected answer:** Framework API run, gradient, training, serialization and device performance.
26. **Expected answer:** Final dense layer emits one raw logit and compile uses BinaryCrossentropy(from_logits=True).
27. **Expected answer:** Map deterministic transforms, shuffle/batch and prefetch; document cache position and seed.
28. **Expected answer:** Save model, optimizer, scheduler/epoch, RNG and configuration as needed.
29. **Expected answer:** Validate shape, dtype, bounds and missingness before model call.
30. **Expected answer:** Loss drives optimization; metrics report behavior and may use different threshold.
