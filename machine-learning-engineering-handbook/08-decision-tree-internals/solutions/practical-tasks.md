# Decision Tree Internals practical task solutions

1. **Expected approach:** Compute parent impurity minus sample-weighted child impurities and choose maximal positive gain.
2. **Expected approach:** Tune depth, min samples/leaf and pruning on valid folds; evaluate stability and compute.
3. **Expected approach:** It may favor high-cardinality or correlated features and is not causal; compare permutation/ablation.
4. **Expected approach:** Use encoding that preserves nominal semantics; ordinal codes only when real order exists.
5. **Expected approach:** Assess sampling variance, correlated features and regularization; report robustness across folds/bootstraps.
6. **Expected approach:** Select pruning alpha on validation folds, balancing fit and smaller tree complexity.
7. **Expected approach:** Check exact estimator/version semantics and test missing/unseen categories rather than assume support.
8. **Expected approach:** Compare train/validation error and leaf sizes; constrain growth or prune using development data.
9. **Expected approach:** Evaluate on held-out data with repeated permutations; consider correlated predictors and cohort variability.
10. **Expected approach:** Leaf predictions are piecewise constant and outside observed support may not follow trend; detect unsupported inputs.
11. **Expected approach:** Single tree is interpretable but unstable; forest reduces variance at model-size and interpretability cost.
12. **Expected approach:** It computes one numeric binary Gini split; it is not a complete tree learner or generalization test.
