# Ensemble Learning

Ensembles combine models to improve predictive performance, stability or robustness. Bagging trains models on resampled data and aggregates outputs; random forests add feature subsampling; boosting builds learners sequentially to correct residual errors; stacking trains a meta-model on out-of-fold predictions. Ensembles increase compute, complexity and monitoring burden, and their gains must be measured on valid splits.

## Bagging, forests and boosting

Bagging can reduce variance for unstable learners. Random forests decorrelate trees by sampling features at splits. Boosting reduces bias by sequentially optimizing a loss but can overfit noisy labels if depth, learning rate or iterations are excessive. Gradient boosting variants differ in regularization, missing-value handling and computational design. Tune complexity using validation and compare against simpler baselines.

## Stacking and leakage

A stacking meta-model must train on out-of-fold predictions, not predictions from base models fitted on the same rows; otherwise it learns overly optimistic base outputs. Keep groups/time separated in folds. Calibration and threshold selection need distinct valid data or nested evaluation. Feature importance from an ensemble is not causal and can be biased by correlated or high-cardinality features. Use permutation/ablation or domain review as appropriate.

## Deployment tradeoffs

Track inference latency, memory, model size, feature availability and explanation needs. Ensembles can increase cold-start and serving resource use. Monitor calibration, cohort errors, data drift and model version. The fixture compares random forest and gradient boosting on a synthetic classification set; it checks that the models fit and predict, not which is superior in a real application. References: [scikit-learn ensemble methods](https://scikit-learn.org/stable/modules/ensemble.html), [stacking](https://scikit-learn.org/stable/modules/ensemble.html#stacked-generalization).
