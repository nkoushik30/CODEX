# Loss Functions assessment answer key

1. **Expected answer:** Squared residuals, emphasizing large errors.
2. **Expected answer:** Absolute residual magnitude.
3. **Expected answer:** Quadratic penalty.
4. **Expected answer:** Linear penalty.
5. **Expected answer:** A conditional quantile.
6. **Expected answer:** Bernoulli negative log likelihood for binary targets.
7. **Expected answer:** Stable computation without explicit sigmoid/log extremes.
8. **Expected answer:** Negative log likelihood of target class under predicted categorical distribution.
9. **Expected answer:** No.
10. **Expected answer:** Reweighting difficult examples, often under imbalance; requires validation.
11. **Expected answer:** How element losses aggregate, such as sum or mean.
12. **Expected answer:** Gradient magnitude changes with scaling.
13. **Expected answer:** Exclude invalid/missing target entries from loss contribution.
14. **Expected answer:** Optimization objective may differ from user-facing performance goal.
15. **Expected answer:** Large penalty for confident wrong probabilistic predictions.
16. **Expected answer:** Replace one-hot targets with softened distribution.
17. **Expected answer:** They alter objective and may distort represented population.
18. **Expected answer:** Under/overprediction penalties differ according to requested quantile.
19. **Expected answer:** Repeated selection contaminates final estimate.
20. **Expected answer:** Compare analytic gradient with finite differences on small inputs.
21. **Expected answer:** Overflow/underflow from direct exponentials/log probabilities.
22. **Expected answer:** Simple prediction/reference score to contextualize chosen loss/metric.
23. **Expected answer:** Binary cross entropy from logits and scalar Huber values.
24. **Expected answer:** No.
25. **Expected answer:** Task alignment, held-out metrics, split validity and calibration/error analysis.
26. **Expected answer:** Choose delta from domain scale; quadratic near zero, linear beyond and compare held-out metric.
27. **Expected answer:** Use logits form max(z,0)-zy+log1p(exp(-abs(z))).
28. **Expected answer:** Use asymmetric pinball loss for conditional quantile target and validate coverage/calibration.
29. **Expected answer:** Exclude missing targets from numerator and normalize by valid element count.
30. **Expected answer:** MSE weights large residuals quadratically; MAE is less sensitive to outliers.
