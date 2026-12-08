# Neural Network Optimization interview questions and answers

1. **Question:** What does SGD use?
   **Answer:** Current minibatch gradient.

2. **Question:** What does momentum accumulate?
   **Answer:** Decayed velocity/direction from prior gradients.

3. **Question:** What are Adam moments?
   **Answer:** Exponential moving averages of gradients and squared gradients.

4. **Question:** What is AdamW?
   **Answer:** Adam-style adaptive updates with decoupled weight decay.

5. **Question:** What does learning rate control?
   **Answer:** Parameter update scale.

6. **Question:** What is warmup?
   **Answer:** Schedule starting with lower rate and increasing before main training rate.

7. **Question:** What is cosine decay?
   **Answer:** Learning rate decreases following cosine-shaped schedule.

8. **Question:** Why persist optimizer state?
   **Answer:** Resume equivalent trajectory with momentum/moment estimates and step count.

9. **Question:** What does gradient clipping do?
   **Answer:** Bounds gradient magnitude before update.

10. **Question:** Does clipping fix wrong gradients?
   **Answer:** No.

11. **Question:** What is batch-size effect?
   **Answer:** Changes gradient noise, memory and optimization dynamics.

12. **Question:** What is update-to-weight ratio?
   **Answer:** A diagnostic comparing parameter change magnitude with parameter scale.

13. **Question:** Why compare equal compute?
   **Answer:** Prevents budget differences confounding optimizer performance.

14. **Question:** What causes NaN loss?
   **Answer:** Numerical overflow, invalid values, too-large steps or incorrect data/loss.

15. **Question:** What is early stopping?
   **Answer:** Stop based on validation behavior under a specified patience/rule.

16. **Question:** What is decoupled weight decay?
   **Answer:** Parameter shrinkage applied separately from adaptive gradient moment scaling.

17. **Question:** Is L2 always same as weight decay?
   **Answer:** No, particularly with adaptive optimizers.

18. **Question:** Why seed experiments?
   **Answer:** Improve repeatability while recognizing hardware/library nondeterminism.

19. **Question:** What should a checkpoint include?
   **Answer:** Model, optimizer, scheduler, step and random states as needed.

20. **Question:** Why inspect gradient norms?
   **Answer:** Detect vanishing/exploding or unexpected update scales.

21. **Question:** What is schedule unit?
   **Answer:** Step/epoch/token count at which learning rate changes.

22. **Question:** Why fixed validation?
   **Answer:** Fairly compare optimizer configurations.

23. **Question:** What does lab test?
   **Answer:** One exact two-step momentum update and invalid input checks.

24. **Question:** Does optimizer fixture prove convergence?
   **Answer:** No.

25. **Question:** What is final test for?
   **Answer:** One final generalization estimate after selection.
