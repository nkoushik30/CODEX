# LLM Fine-Tuning assessment answer key

1. **Expected answer:** Updating all or most base model parameters on task data.
2. **Expected answer:** Parameter-efficient fine-tuning that updates a small adapter or parameter subset.
3. **Expected answer:** Low-rank trainable updates applied to selected weight transformations.
4. **Expected answer:** Adapter update capacity and associated trainable parameter footprint.
5. **Expected answer:** Prevent near-duplicate/user-specific leakage across evaluation partitions.
6. **Expected answer:** Estimate final generalization after model and prompt choices are fixed.
7. **Expected answer:** Weights, optimizer states, gradients, activations, sequence/context and runtime overhead.
8. **Expected answer:** Loss of prior capabilities after narrow fine-tuning.
9. **Expected answer:** No; task, safety and held-out behavior require evaluation.
10. **Expected answer:** Use preregistered validation criteria and safety gates; keep test untouched.
11. **Expected answer:** Combining learned adapter deltas with base weights for deployment.
12. **Expected answer:** Base model revision, tokenizer, adapter configuration and framework/runtime.
13. **Expected answer:** Fine-tuning on examples mapping instructions/context to desired responses.
14. **Expected answer:** Malformed messages, roles or targets can corrupt learning and evaluation.
15. **Expected answer:** Data minimization, deduplication, privacy controls and extraction/privacy testing.
16. **Expected answer:** Evaluation examples overlap training data or related sources.
17. **Expected answer:** Ensure adapter reproduction and compatible inference behavior.
18. **Expected answer:** Memory and numeric behavior; it needs quality and compatibility measurement.
19. **Expected answer:** Controlled small sweep against validation, with fixed schedule and early stop policy.
20. **Expected answer:** It affects resume/reproducibility and can be large.
21. **Expected answer:** Documentation of intended use, limitations, evaluation and deployment context.
22. **Expected answer:** Task quality, safety, subgroup behavior, privacy and serving checks.
23. **Expected answer:** Adapters/merging/quantization change latency and memory characteristics.
24. **Expected answer:** Known good model/base/adapter package and configuration that can be restored.
25. **Expected answer:** No; factual grounding and retrieval/evidence checks remain necessary.
26. **Expected answer:** Compare dataset size, trainable parameter budget, quality, hardware, adapter lifecycle and serving complexity.
27. **Expected answer:** Define task boundaries and canonical messages; remove secrets/PII, duplicates and leakage; validate schema and split by source/entity.
28. **Expected answer:** Separate users/documents/time sources across train/validation/test and preserve a final untouched evaluation set.
29. **Expected answer:** Budget weights, gradients, optimizer states, activations, sequence lengths and checkpoint overhead; account for precision and framework.
30. **Expected answer:** Select target modules, rank/alpha/dropout, learning rate and sequence packing; record config and compare against baseline.
