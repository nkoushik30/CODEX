# PyTorch assessment answer key

1. **Expected answer:** N-dimensional array with dtype/device and optional autograd history.
2. **Expected answer:** Enables training behavior in layers such as dropout/batch norm.
3. **Expected answer:** Switches modules to evaluation behavior; it does not disable autograd.
4. **Expected answer:** Stops recording gradients in its context.
5. **Expected answer:** Computes gradients for recorded operations.
6. **Expected answer:** Clear accumulated gradients before independent update.
7. **Expected answer:** Numerical stability and expected raw-score input.
8. **Expected answer:** Mapping of model parameters/buffers or optimizer state to tensors.
9. **Expected answer:** Resume momentum/adaptive estimates correctly.
10. **Expected answer:** Batching/iteration over a dataset with worker and sampling policies.
11. **Expected answer:** Use lower precision selectively to improve memory/throughput with stability controls.
12. **Expected answer:** Small output/gradient differences across runs.
13. **Expected answer:** Can synchronize GPU and stall execution.
14. **Expected answer:** Debugging whether model can fit small fixed examples.
15. **Expected answer:** Operations generally require compatible tensor devices.
16. **Expected answer:** Inference-focused context disabling gradient tracking with extra restrictions/optimization.
17. **Expected answer:** Learning-rate progress and schedule position.
18. **Expected answer:** Control data augmentation/randomness across loader processes.
19. **Expected answer:** Serialization may execute code or introduce malicious state.
20. **Expected answer:** Runtime tests were not run.
21. **Expected answer:** Python source parses; it does not verify imported APIs or tensors.
22. **Expected answer:** Automatic differentiation through recorded operations.
23. **Expected answer:** One logit per example, shape batch.
24. **Expected answer:** Gradients add to existing .grad until zeroed.
25. **Expected answer:** Improve reproducible continuation.
26. **Expected answer:** Return raw last-layer scores and pair with binary_cross_entropy_with_logits.
27. **Expected answer:** Set train mode, clear grads, forward/loss, backward and optimizer step.
28. **Expected answer:** Set eval mode and use no_grad/inference_mode; these control different concerns.
29. **Expected answer:** Save state dict, optimizer/scheduler, epoch, config and RNG state as needed.
30. **Expected answer:** Assert batch/feature/target shapes and move model/data to same device/dtype.
