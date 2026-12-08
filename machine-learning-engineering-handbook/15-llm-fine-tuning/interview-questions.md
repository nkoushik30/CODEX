# LLM Fine-Tuning interview questions and answers

1. **Question:** What is full fine-tuning?
   **Answer:** Updating all or most base model parameters on task data.

2. **Question:** What is PEFT?
   **Answer:** Parameter-efficient fine-tuning that updates a small adapter or parameter subset.

3. **Question:** What is LoRA?
   **Answer:** Low-rank trainable updates applied to selected weight transformations.

4. **Question:** What does rank control?
   **Answer:** Adapter update capacity and associated trainable parameter footprint.

5. **Question:** Why split data by entity?
   **Answer:** Prevent near-duplicate/user-specific leakage across evaluation partitions.

6. **Question:** Why preserve a test set?
   **Answer:** Estimate final generalization after model and prompt choices are fixed.

7. **Question:** What contributes to training memory?
   **Answer:** Weights, optimizer states, gradients, activations, sequence/context and runtime overhead.

8. **Question:** What is catastrophic forgetting?
   **Answer:** Loss of prior capabilities after narrow fine-tuning.

9. **Question:** Does low training loss prove quality?
   **Answer:** No; task, safety and held-out behavior require evaluation.

10. **Question:** How select a checkpoint?
   **Answer:** Use preregistered validation criteria and safety gates; keep test untouched.

11. **Question:** What is adapter merging?
   **Answer:** Combining learned adapter deltas with base weights for deployment.

12. **Question:** What compatibility metadata matters?
   **Answer:** Base model revision, tokenizer, adapter configuration and framework/runtime.

13. **Question:** What is instruction tuning?
   **Answer:** Fine-tuning on examples mapping instructions/context to desired responses.

14. **Question:** Why validate data schema?
   **Answer:** Malformed messages, roles or targets can corrupt learning and evaluation.

15. **Question:** How reduce memorization risk?
   **Answer:** Data minimization, deduplication, privacy controls and extraction/privacy testing.

16. **Question:** What is data contamination?
   **Answer:** Evaluation examples overlap training data or related sources.

17. **Question:** Why pin model revision?
   **Answer:** Ensure adapter reproduction and compatible inference behavior.

18. **Question:** What does quantized fine-tuning change?
   **Answer:** Memory and numeric behavior; it needs quality and compatibility measurement.

19. **Question:** How tune learning rate?
   **Answer:** Controlled small sweep against validation, with fixed schedule and early stop policy.

20. **Question:** Why track optimizer state?
   **Answer:** It affects resume/reproducibility and can be large.

21. **Question:** What is a model card?
   **Answer:** Documentation of intended use, limitations, evaluation and deployment context.

22. **Question:** What should a release gate include?
   **Answer:** Task quality, safety, subgroup behavior, privacy and serving checks.

23. **Question:** Why benchmark serving path?
   **Answer:** Adapters/merging/quantization change latency and memory characteristics.

24. **Question:** What is rollback artifact?
   **Answer:** Known good model/base/adapter package and configuration that can be restored.

25. **Question:** Does fine-tuning guarantee factuality?
   **Answer:** No; factual grounding and retrieval/evidence checks remain necessary.
