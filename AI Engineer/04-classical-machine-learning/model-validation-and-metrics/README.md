# Model validation and metrics

**Priority:** P0 · **Goal:** estimate generalization honestly and choose metrics aligned with the task.

## Baselines first

Create a simple baseline before complex modeling: majority class, linear model, rules or existing process. Confirm labels and target definition, inspect class balance, then define an evaluation protocol. A high score can reflect leakage, duplicated records, target leakage or an unrepresentative test set.

## Splits and cross-validation

Random splits suit independent IID examples; temporal splits suit future prediction; grouped splits keep related entities together. Stratification can preserve class proportions but does not solve leakage. Fit normalization, vocabulary and feature selection on training folds only. Cross-validation helps estimate variability on limited data, but repeated tuning against the same folds overfits the selection process.

## Metrics

- Classification: precision, recall, F1, confusion matrix, ROC-AUC, PR-AUC and calibration. Accuracy may be misleading with imbalance.
- Regression: MAE, RMSE and task-specific error; inspect residuals and scale effects.
- Ranking/retrieval: recall@k, precision@k, MRR or nDCG depending on use.
- Probability quality: calibration curves/Brier score when decisions use confidence.

Select threshold and metric based on error cost and downstream decision. Report confidence intervals or variation across folds where useful. Segment analysis can reveal uneven performance, but small groups create uncertainty and privacy considerations.

## Practical tasks

1. Train a baseline and tree model using a leakage-safe split; compare metrics and errors.
2. Tune a decision threshold based on stated false-positive/false-negative cost.
3. Construct a leakage example and show how a temporal/group split changes the result.

## References

scikit-learn model selection: <https://scikit-learn.org/stable/model_selection.html> · metrics: <https://scikit-learn.org/stable/modules/model_evaluation.html>
