# Neural Network Fundamentals practical task solutions

1. **Expected approach:** Calculate Wx+b with explicit batch/feature axes before activation.
2. **Expected approach:** Stacked affine transforms collapse to a single affine mapping without nonlinearity.
3. **Expected approach:** Use sigmoid-logit derivative p-y and finite differences on a tiny example.
4. **Expected approach:** Inspect activation saturation, initialization, depth, normalization and gradient norms.
5. **Expected approach:** Train until near-zero training loss to validate labels, gradients and optimization.
6. **Expected approach:** Use logits with stable binary cross entropy and interpret sigmoid probability.
7. **Expected approach:** Use logits with cross-entropy over class indices or one-hot targets as API expects.
8. **Expected approach:** Compare activation-aware variance and monitor layer activation/gradient distributions.
9. **Expected approach:** Declare batch/feature/class axes and assert shapes around every layer.
10. **Expected approach:** Track both to detect fitting failure vs overfit.
11. **Expected approach:** Train same split and metric to determine whether nonlinear capacity adds value.
12. **Expected approach:** One sigmoid neuron and one gradient check do not demonstrate multilayer training.
