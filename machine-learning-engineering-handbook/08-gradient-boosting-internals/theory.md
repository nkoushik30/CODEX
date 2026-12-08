# Gradient Boosting Internals

Gradient boosting builds an additive model stage by stage. Each new weak learner approximates the negative gradient of the chosen loss with respect to current predictions. Learning rate shrinks each contribution; tree depth/leaf count controls interaction complexity; number of stages controls fitting capacity. Subsampling and regularization can improve generalization. Early stopping must use validation data, never the final test set.

## Loss and function space

For squared-error regression, residual fitting is intuitive; for classification, gradients correspond to a chosen probabilistic loss and prediction link. The tree learner approximates a function update, while leaf values depend on first/second-order statistics in many implementations. Histogram methods bucket feature values to reduce split-search cost, trading exactness for efficiency. Different libraries vary in missing-value, categorical, regularization and parallelism behavior.

## Tuning and failure modes

Learning rate and estimator count interact: smaller steps often need more stages. Depth/leaves enable interaction but can overfit; minimum leaf size and L1/L2 terms regularize. Monitor validation trajectory, residual structure, training time, memory and subgroup errors. Gradient boosting can be sensitive to label noise and distribution changes. Feature importance is not causal. Keep split, preprocessing and early-stopping boundaries leakage-safe.

## Validation

Compare against a simpler baseline on identical group/time-aware splits. Tune with validation or nested evaluation, calibrate if probability semantics matter, and evaluate operational latency. The fixture uses HistGradientBoostingRegressor on synthetic data to confirm a simple nonlinear signal can be fit; it does not compare library performance. References: [scikit-learn gradient boosting](https://scikit-learn.org/stable/modules/ensemble.html#gradient-boosting), [Friedman 2001](https://doi.org/10.1214/aos/1013203451).
