# Metrics, validation and cross-validation

**Priority:** P0 · **Prerequisites:** probability and supervised learning. **Goal:** select valid measurements and estimate model behavior under a split design that resembles deployment.

## Confusion matrix and threshold metrics

For binary classification, true positives (TP) are positive cases correctly predicted; false positives (FP) are negative cases predicted positive; true negatives (TN) and false negatives (FN) are the remaining outcomes. Precision is `TP/(TP+FP)` and answers “among predicted positives, how many were correct?” Recall is `TP/(TP+FN)` and answers “among actual positives, how many did we find?” Specificity is `TN/(TN+FP)`. F1 is the harmonic mean of precision and recall. Undefined denominators require explicit handling.

Accuracy `(TP+TN)/N` can mislead when classes are imbalanced. ROC curves plot true-positive rate against false-positive rate as threshold varies; ROC-AUC measures ranking across thresholds but can look favorable when the negative class dominates. Precision-recall curves focus on positive retrieval and depend on prevalence; PR-AUC is often more informative for rare positives. Always report class prevalence and operating threshold.

For regression, MAE gives average absolute error in target units; RMSE also uses target units but squares errors before averaging, emphasizing large errors. MAPE is unstable near zero and can bias relative error. Report residual distributions and performance by meaningful horizon/segment where data permits.

## Calibration and decision quality

Discrimination measures ordering; calibration measures whether predicted probabilities match observed frequencies. A model can have strong AUC but systematically overstate probability. Reliability diagrams, Brier score and log loss assess probability quality with different sensitivities. Calibration should be fitted on a validation partition, not the final test. A threshold turns scores into decisions and encodes false-positive/false-negative trade-offs and human review capacity.

## Split strategy

Random holdout assumes examples are exchangeable enough for the deployment question. Stratification can preserve label proportions but does not prevent user/document leakage. GroupKFold-like strategies keep related entities together; temporal splits simulate future prediction; nested validation can separate hyperparameter/model selection from performance estimation when selection bias is a concern. Repeatedly checking a fixed validation set can overfit choices to it too.

All learned transforms must be fit only within each training fold. Put preprocessing and estimator into one pipeline passed to the CV tool. Resampling, feature selection, imputation, normalization and calibration also belong inside the correct training/validation boundary. If preprocessing is fit before splitting, information leaks from held-out examples.

## Uncertainty and comparison

A score is an estimate with variation. Use repeated splits or bootstrap with a resampling unit that respects dependencies (for example users, not rows). Paired comparisons evaluate models on the same cases and can reduce noise, but the test set must remain untouched until decisions are fixed. Report confidence intervals and the sample/label design; do not claim a small score difference is meaningful without uncertainty and practical impact.

## Practical tasks

1. From a confusion matrix, compute precision, recall, specificity, F1 and accuracy. Find a threshold that meets a stated recall requirement and report the precision cost.
2. Compare random and grouped cross-validation on repeated user records. Explain the deployment interpretation of each score.
3. Build a pipeline containing imputation/scaling and estimator; confirm the full pipeline is refit per fold.
4. Plot a reliability curve for a classifier and compare before/after calibration using validation data only.

## Troubleshooting

- **High accuracy but users report missed positives:** inspect class prevalence, recall, threshold and label delay.
- **CV much higher than production:** split mismatch, leakage, distribution shift or test contamination.
- **Calibration degraded after deployment:** prevalence or feature distribution changed; check labels and model version.
- **Confidence interval implausibly narrow:** resampling unit may ignore clusters or repeated measures.
- **Metric undefined for a segment:** report denominator/sample count and choose safe handling; do not silently replace NaN with zero.

## Assessment

1. What question does precision answer?
2. Why does PR-AUC depend on prevalence?
3. How does RMSE differ from MAE?
4. What is calibration?
5. Why does stratification not prevent leakage?
6. When is group split useful?
7. Why must imputation occur inside cross-validation?
8. What is the role of a final test set?
9. How should bootstrap respect repeated users?
10. Why is an undefined metric not automatically zero?

## Key notes

- State the metric, denominator and threshold.
- Report prevalence and confusion counts.
- Accuracy can hide minority class failures.
- ROC-AUC measures ranking, not calibrated probabilities.
- PR-AUC is sensitive to class prevalence.
- MAE and RMSE weight errors differently.
- MAPE is problematic near zero.
- Calibration should use held-out validation data.
- Random split is an assumption, not a default truth.
- Group/time splits reflect dependency and deployment.
- Fit every learned transform inside each training fold.
- A pipeline helps preserve this boundary.
- Repeated validation selection can overfit the validation set.
- Paired comparisons require fixed cases and careful interpretation.
- Uncertainty should respect sampling units.

## References and research status

[scikit-learn model evaluation](https://scikit-learn.org/stable/modules/model_evaluation.html), [cross-validation](https://scikit-learn.org/stable/modules/cross_validation.html), [calibration](https://scikit-learn.org/stable/modules/calibration.html). Pages could not be fetched in this run because of HTTP tunnel 403; code/library behavior is not independently verified.
