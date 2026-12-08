# Activation Functions assessment answer key

1. **Expected answer:** Open interval (0,1).
2. **Expected answer:** (-1,1).
3. **Expected answer:** Outputs zero with zero derivative under common convention.
4. **Expected answer:** Piecewise linear activation with small negative slope.
5. **Expected answer:** Logits into probabilities along a chosen class axis.
6. **Expected answer:** Numerical stability without changing normalized result.
7. **Expected answer:** Large magnitude inputs yield near-flat outputs and small gradients.
8. **Expected answer:** Smooth gating activation used in transformer-style networks.
9. **Expected answer:** Variance-scaled initialization often used for symmetric activations.
10. **Expected answer:** Variance scaling for ReLU-like activations.
11. **Expected answer:** Binary cross entropy with logits.
12. **Expected answer:** Categorical cross entropy implementation expecting logits.
13. **Expected answer:** Fused logits loss is more numerically stable.
14. **Expected answer:** Unit that remains in negative region and outputs zero for relevant inputs.
15. **Expected answer:** Activation derivative becomes small over large input regions.
16. **Expected answer:** Activation values and gradient norms.
17. **Expected answer:** Not mathematically; frameworks choose a subgradient convention.
18. **Expected answer:** Nonlinearity.
19. **Expected answer:** No, composition remains linear/affine.
20. **Expected answer:** The class dimension.
21. **Expected answer:** To control split/metric and isolate the design choice.
22. **Expected answer:** No.
23. **Expected answer:** Zero.
24. **Expected answer:** One.
25. **Expected answer:** Small numerical values and softmax normalization only.
26. **Expected answer:** Use one logit with binary cross-entropy-with-logits; interpret sigmoid output with calibration context.
27. **Expected answer:** Compare ReLU/LeakyReLU/GELU given architecture, initialization and validation.
28. **Expected answer:** Subtract max logit before exponentiation and normalize along class axis.
29. **Expected answer:** Measure activation/gradient distributions and review initialization/learning rate.
30. **Expected answer:** Tanh is zero-centered but both saturate at large magnitude.
