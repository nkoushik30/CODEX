# PyTorch interview questions and answers

1. **Question:** What is a tensor?
   **Answer:** N-dimensional array with dtype/device and optional autograd history.

2. **Question:** What does Module.train do?
   **Answer:** Enables training behavior in layers such as dropout/batch norm.

3. **Question:** What does Module.eval do?
   **Answer:** Switches modules to evaluation behavior; it does not disable autograd.

4. **Question:** What does no_grad do?
   **Answer:** Stops recording gradients in its context.

5. **Question:** What does backward do?
   **Answer:** Computes gradients for recorded operations.

6. **Question:** Why call zero_grad?
   **Answer:** Clear accumulated gradients before independent update.

7. **Question:** Why use logits loss?
   **Answer:** Numerical stability and expected raw-score input.

8. **Question:** What is state_dict?
   **Answer:** Mapping of model parameters/buffers or optimizer state to tensors.

9. **Question:** Why save optimizer state?
   **Answer:** Resume momentum/adaptive estimates correctly.

10. **Question:** What is DataLoader?
   **Answer:** Batching/iteration over a dataset with worker and sampling policies.

11. **Question:** What is mixed precision?
   **Answer:** Use lower precision selectively to improve memory/throughput with stability controls.

12. **Question:** What can GPU nondeterminism cause?
   **Answer:** Small output/gradient differences across runs.

13. **Question:** Why avoid tensor.item in tight loop?
   **Answer:** Can synchronize GPU and stall execution.

14. **Question:** What is overfit tiny batch test?
   **Answer:** Debugging whether model can fit small fixed examples.

15. **Question:** Why match device?
   **Answer:** Operations generally require compatible tensor devices.

16. **Question:** What does inference_mode provide?
   **Answer:** Inference-focused context disabling gradient tracking with extra restrictions/optimization.

17. **Question:** What does scheduler state track?
   **Answer:** Learning-rate progress and schedule position.

18. **Question:** Why seed workers?
   **Answer:** Control data augmentation/randomness across loader processes.

19. **Question:** Why not load untrusted checkpoint?
   **Answer:** Serialization may execute code or introduce malicious state.

20. **Question:** What does PyTorch availability limit here?
   **Answer:** Runtime tests were not run.

21. **Question:** What does syntax compilation prove?
   **Answer:** Python source parses; it does not verify imported APIs or tensors.

22. **Question:** What is autograd?
   **Answer:** Automatic differentiation through recorded operations.

23. **Question:** What shape does binary logits output here?
   **Answer:** One logit per example, shape batch.

24. **Question:** What is grad accumulation?
   **Answer:** Gradients add to existing .grad until zeroed.

25. **Question:** Why checkpoint RNG?
   **Answer:** Improve reproducible continuation.
