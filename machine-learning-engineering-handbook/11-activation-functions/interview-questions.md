# Activation Functions interview questions and answers

1. **Question:** What is sigmoid range?
   **Answer:** Open interval (0,1).

2. **Question:** What is tanh range?
   **Answer:** (-1,1).

3. **Question:** What does ReLU do for negative input?
   **Answer:** Outputs zero with zero derivative under common convention.

4. **Question:** What is Leaky ReLU?
   **Answer:** Piecewise linear activation with small negative slope.

5. **Question:** What does softmax normalize?
   **Answer:** Logits into probabilities along a chosen class axis.

6. **Question:** Why subtract max in softmax?
   **Answer:** Numerical stability without changing normalized result.

7. **Question:** What is sigmoid saturation?
   **Answer:** Large magnitude inputs yield near-flat outputs and small gradients.

8. **Question:** What is GELU?
   **Answer:** Smooth gating activation used in transformer-style networks.

9. **Question:** What is Xavier initialization?
   **Answer:** Variance-scaled initialization often used for symmetric activations.

10. **Question:** What is He initialization?
   **Answer:** Variance scaling for ReLU-like activations.

11. **Question:** What loss pairs with binary logits?
   **Answer:** Binary cross entropy with logits.

12. **Question:** What loss commonly pairs with multiclass logits?
   **Answer:** Categorical cross entropy implementation expecting logits.

13. **Question:** Why avoid explicit softmax before fused loss?
   **Answer:** Fused logits loss is more numerically stable.

14. **Question:** What is a dead ReLU?
   **Answer:** Unit that remains in negative region and outputs zero for relevant inputs.

15. **Question:** What is gradient saturation?
   **Answer:** Activation derivative becomes small over large input regions.

16. **Question:** What should be monitored by layer?
   **Answer:** Activation values and gradient norms.

17. **Question:** Is ReLU differentiable at zero?
   **Answer:** Not mathematically; frameworks choose a subgradient convention.

18. **Question:** What does activation add to a network?
   **Answer:** Nonlinearity.

19. **Question:** Can stacked linear layers model nonlinear boundaries?
   **Answer:** No, composition remains linear/affine.

20. **Question:** What axis matters for softmax?
   **Answer:** The class dimension.

21. **Question:** Why compare activations on fixed validation?
   **Answer:** To control split/metric and isolate the design choice.

22. **Question:** Does bounded output imply calibrated probability?
   **Answer:** No.

23. **Question:** What does a large negative logit sigmoid approach?
   **Answer:** Zero.

24. **Question:** What does a large positive logit sigmoid approach?
   **Answer:** One.

25. **Question:** What does this lab establish?
   **Answer:** Small numerical values and softmax normalization only.
