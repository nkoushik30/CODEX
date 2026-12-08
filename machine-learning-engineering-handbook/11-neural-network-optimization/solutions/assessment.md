# Neural Network Optimization assessment answer key

1. **Expected answer:** Current minibatch gradient.
2. **Expected answer:** Decayed velocity/direction from prior gradients.
3. **Expected answer:** Exponential moving averages of gradients and squared gradients.
4. **Expected answer:** Adam-style adaptive updates with decoupled weight decay.
5. **Expected answer:** Parameter update scale.
6. **Expected answer:** Schedule starting with lower rate and increasing before main training rate.
7. **Expected answer:** Learning rate decreases following cosine-shaped schedule.
8. **Expected answer:** Resume equivalent trajectory with momentum/moment estimates and step count.
9. **Expected answer:** Bounds gradient magnitude before update.
10. **Expected answer:** No.
11. **Expected answer:** Changes gradient noise, memory and optimization dynamics.
12. **Expected answer:** A diagnostic comparing parameter change magnitude with parameter scale.
13. **Expected answer:** Prevents budget differences confounding optimizer performance.
14. **Expected answer:** Numerical overflow, invalid values, too-large steps or incorrect data/loss.
15. **Expected answer:** Stop based on validation behavior under a specified patience/rule.
16. **Expected answer:** Parameter shrinkage applied separately from adaptive gradient moment scaling.
17. **Expected answer:** No, particularly with adaptive optimizers.
18. **Expected answer:** Improve repeatability while recognizing hardware/library nondeterminism.
19. **Expected answer:** Model, optimizer, scheduler, step and random states as needed.
20. **Expected answer:** Detect vanishing/exploding or unexpected update scales.
21. **Expected answer:** Step/epoch/token count at which learning rate changes.
22. **Expected answer:** Fairly compare optimizer configurations.
23. **Expected answer:** One exact two-step momentum update and invalid input checks.
24. **Expected answer:** No.
25. **Expected answer:** One final generalization estimate after selection.
26. **Expected answer:** Compute velocity=momentum*prior+gradient and update parameters by learning rate.
27. **Expected answer:** Define schedule unit, warmup/decay and checkpoint state; validate under fixed budget.
28. **Expected answer:** Inspect gradient/update norms, learning rate, numerical inputs and clipping behavior.
29. **Expected answer:** Adam adapts moments; AdamW decouples weight decay from adaptive gradient scaling.
30. **Expected answer:** Persist moments/velocity, step count, scheduler and random state with model.
