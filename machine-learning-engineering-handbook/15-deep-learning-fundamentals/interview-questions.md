# Deep Learning Fundamentals interview questions and answers

1. **Question:** What is forward propagation?
   **Answer:** Computing model activations and output from inputs/parameters.

2. **Question:** What is backpropagation?
   **Answer:** Applying chain rule to compute gradients.

3. **Question:** What is learning rate?
   **Answer:** Step scale for parameter updates.

4. **Question:** What is momentum?
   **Answer:** Accumulated gradient direction smoothing updates.

5. **Question:** What is Adam?
   **Answer:** Adaptive optimizer using first/second moment estimates.

6. **Question:** What is AdamW?
   **Answer:** Adam variant with decoupled weight decay.

7. **Question:** What is Xavier initialization?
   **Answer:** Initialization scaling by fan-in/out for signal variance.

8. **Question:** What is He initialization?
   **Answer:** Initialization suited to rectifier activations.

9. **Question:** What is ReLU?
   **Answer:** max(0,x) activation.

10. **Question:** What is dead ReLU?
   **Answer:** Unit receives no positive activation/gradient under its inputs.

11. **Question:** What is BatchNorm?
   **Answer:** Normalization using batch stats in training and running stats at evaluation.

12. **Question:** What is LayerNorm?
   **Answer:** Normalization across features within a sample/token.

13. **Question:** What is dropout?
   **Answer:** Randomly omit activations during training for regularization.

14. **Question:** What is gradient clipping?
   **Answer:** Limit gradient norm/value before update.

15. **Question:** What is overfitting?
   **Answer:** Model fits training patterns but generalizes poorly.

16. **Question:** What is underfitting?
   **Answer:** Model fails to fit training and validation patterns.

17. **Question:** What are logits?
   **Answer:** Unnormalized model scores before probability transform.

18. **Question:** What is cross-entropy?
   **Answer:** Classification loss comparing target with predicted distribution.

19. **Question:** Why separate validation/test?
   **Answer:** Validation guides choices; test estimates final selected model.

20. **Question:** What is early stopping?
   **Answer:** Stop training based on validation criterion and restore checkpoint.

21. **Question:** What is mixed precision?
   **Answer:** Use lower-precision arithmetic selectively to speed/reduce memory.

22. **Question:** What is seed?
   **Answer:** Initial value controlling random generators.

23. **Question:** Does fixed seed ensure determinism?
   **Answer:** Not always across kernels/hardware/framework settings.

24. **Question:** What is class weighting?
   **Answer:** Scale loss by target class to address imbalance.

25. **Question:** What does decreasing train loss prove?
   **Answer:** Optimization progress on training objective only, not generalization.
