# Neural Network Fundamentals assessment answer key

1. **Expected answer:** Affine transform Wx+b followed by a nonlinearity.
2. **Expected answer:** They let stacked layers represent nonlinear functions.
3. **Expected answer:** Chain-rule computation of loss gradients through model operations.
4. **Expected answer:** A scalar in (0,1), often interpreted as binary probability after calibration assumptions.
5. **Expected answer:** max(0,z).
6. **Expected answer:** Maps logits to normalized class probabilities.
7. **Expected answer:** Numerically stable combined formulation avoids explicit probability clipping in common APIs.
8. **Expected answer:** Parameter minus learning rate times gradient.
9. **Expected answer:** Update step scale.
10. **Expected answer:** Gradients shrink across layers, limiting earlier parameter learning.
11. **Expected answer:** Gradient magnitude grows excessively and destabilizes updates.
12. **Expected answer:** Control activation/gradient scale at start of training.
13. **Expected answer:** Allows affine shift independent of input.
14. **Expected answer:** Axis representing examples processed together.
15. **Expected answer:** Objective on training examples, not generalization.
16. **Expected answer:** Model selection/early stopping on held-out data.
17. **Expected answer:** Debugging check that the network can fit a small controlled subset.
18. **Expected answer:** Approximate derivative numerically to check analytic/autodiff gradients.
19. **Expected answer:** Caps large gradients; it does not solve every instability.
20. **Expected answer:** Constrains/penalizes parameter behavior to affect fit and generalization.
21. **Expected answer:** Axis mistakes can yield valid but incorrect calculations.
22. **Expected answer:** A guarantee of easy training, good finite-data generalization or efficient representation.
23. **Expected answer:** Training and validation behavior over training progression.
24. **Expected answer:** One binary sigmoid neuron and analytic gradients.
25. **Expected answer:** No.
26. **Expected answer:** Calculate Wx+b with explicit batch/feature axes before activation.
27. **Expected answer:** Stacked affine transforms collapse to a single affine mapping without nonlinearity.
28. **Expected answer:** Use sigmoid-logit derivative p-y and finite differences on a tiny example.
29. **Expected answer:** Inspect activation saturation, initialization, depth, normalization and gradient norms.
30. **Expected answer:** Train until near-zero training loss to validate labels, gradients and optimization.
