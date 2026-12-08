# Supervised learning fundamentals

**Priority:** P0 · **Prerequisites:** data splits, linear algebra and probability. **Goal:** formulate a prediction task, establish a baseline, train a model and evaluate it without leakage.

## Problem formulation

Supervised learning uses examples with input features `x` and target `y` to learn a function `f(x)` that performs on future examples from a defined population. Regression predicts numeric targets; classification predicts discrete categories or scores. The model is only one part of a system: data collection, label policy, decision threshold, downstream action and monitoring determine real impact.

Before training, define prediction time, unit of prediction, target horizon, allowed features and cost of errors. A feature recorded after the target event is leakage even if it is highly predictive in historical data. Decide whether the output should be a ranking, probability or final decision; these are different contracts.

## Empirical risk and generalization

Training minimizes an objective (loss) over observed examples, often with regularization. Empirical training loss measures fit to training data; generalization means performance on unseen relevant data. A model can memorize small/noisy datasets. Use training/validation/test separation, cross-validation when appropriate, and error analysis. Test examples must not influence repeated model selection.

The bias-variance framing describes underfitting and sensitivity to sample variation: a model too simple misses structure; a model too flexible may fit noise. More complexity can improve fit without improving future performance. Regularization penalizes certain parameter patterns; tree constraints, dropout and early stopping are other controls with different assumptions.

## Common model families

- **Linear regression:** predicts a weighted sum for numeric targets. Coefficients are interpretable only under feature/collinearity and scaling context; residual assumptions matter for inference.
- **Logistic regression:** maps a linear score through a sigmoid/softmax to class probabilities under a model. Its probability calibration is not guaranteed.
- **Decision trees:** split features into regions and capture nonlinear interactions; deep trees can overfit and be unstable.
- **Random forests:** average decorrelated trees to reduce variance, at cost of larger models and less direct interpretation.
- **Gradient boosting:** builds additive learners to correct residual patterns; tuning, missing-value behavior and leakage control matter.
- **Nearest neighbors/SVMs:** useful for certain geometry/margin settings; scaling and dataset size affect performance.

A model family is selected by task, data size, interpretability, latency, operational needs and baseline results, not novelty.

## Feature engineering and preprocessing

Features encode information available at prediction time. Numeric scaling helps distance/margin methods. Categorical encodings need a policy for unknown values. Missing values can be informative or biased; imputation must be fit on training folds. Text features may use sparse counts, TF-IDF or learned embeddings. Feature selection based on all data leaks test information. Keep transformations in a fitted pipeline so training and inference apply the same steps.

## Metrics and thresholding

For classification, precision is true positives divided by predicted positives; recall is true positives divided by actual positives. F1 balances them through a harmonic mean. ROC-AUC measures ranking across thresholds; PR-AUC is often more revealing for rare positives. Calibration checks probability reliability. For regression, MAE is interpretable in target units; RMSE penalizes large errors more. Use metrics that reflect the business action and inspect confusion/residual patterns.

Threshold selection is separate from model fitting. A default 0.5 threshold has no universal optimality. Consider false-positive/false-negative costs, intervention capacity, fairness obligations and probability calibration. Segment evaluation can reveal failure, but small samples bring uncertainty and privacy obligations.

## Training workflow

1. Define target, population, prediction time and success metric.
2. Validate labels and create a leakage-safe split.
3. Establish a simple baseline.
4. Fit preprocessing/model on training data only.
5. Tune using validation or cross-validation.
6. Inspect errors, calibration and relevant segments.
7. Evaluate the frozen candidate once on held-out test.
8. Record dataset/model/configuration versions and limitations.

## Practical tasks

### Guided: classification baseline

Use a public or synthetic binary dataset. Establish majority-class and logistic-regression baselines. Compare precision, recall, confusion matrix and PR-AUC. Select a threshold using a stated false-positive/false-negative cost. Keep preprocessing inside the training pipeline.

### Independent: regression failure analysis

A forecasting model performs well randomly split but poorly on newer data. Investigate temporal leakage, feature availability, drift and label horizon. Create a time-based validation design and report uncertainty and error by horizon.

## Troubleshooting

- **Near-perfect score suspicious:** inspect leakage, duplicate groups, target-derived fields and train/test overlap.
- **Train high, validation low:** overfit, split shift, preprocessing mismatch or small sample; inspect learning curves and errors.
- **Good AUC, poor operations:** calibration, threshold, prevalence shift or downstream capacity may be wrong.
- **Metric changes after deployment:** compare feature schema, missingness, label delay, population and versioned transforms.
- **Model ignores minority class:** inspect sample size, class weights/resampling and PR/recall; avoid synthetic resampling leakage.

## Assessment

1. Distinguish regression from classification.
2. Why is prediction-time availability part of feature validity?
3. What does a baseline establish?
4. Why keep validation and test separate?
5. What is regularization?
6. When might PR-AUC be preferred over accuracy?
7. Why is 0.5 not a universal threshold?
8. What does calibration measure?
9. Why must preprocessing be fit inside each training fold?
10. Name risks of random splitting for time-dependent data.

## Key notes

- Define task and decision before selecting model.
- Data leakage can masquerade as excellent generalization.
- Baselines prevent unnecessary complexity.
- Training loss is not a deployment quality estimate.
- Fit preprocessing only on training data.
- Keep related examples grouped across splits.
- Metrics represent different error trade-offs.
- AUC measures ranking, not calibration.
- Threshold depends on costs and operational capacity.
- Test data should remain untouched during tuning.
- Error analysis reveals data/model failures hidden by averages.
- Record versions and configuration for every result.
- Segment metrics require uncertainty and privacy review.
- Production feature pipeline must match training pipeline.
- Monitor delayed labels and population drift.

## References and research status

[scikit-learn supervised learning](https://scikit-learn.org/stable/supervised_learning.html), [model evaluation](https://scikit-learn.org/stable/modules/model_evaluation.html), and [ISLR](https://www.statlearning.com/). External pages could not be fetched because of HTTP tunnel 403; examples and current library specifics are unverified.
