# Classification Algorithms

Classification predicts a discrete label or class probability. This chapter compares logistic regression, Naive Bayes, decision trees, random forests and support vector machines. Algorithm choice depends on feature type, sample size, nonlinearity, interpretability, latency, calibration and error costs. Separate ranking quality from probability quality and threshold selection.

## Algorithms and assumptions

Logistic regression models log odds as a linear function and benefits from scaling/regularization. Naive Bayes applies conditional independence assumptions and can be a useful fast baseline. Decision trees model nonlinear interactions but can overfit; ensembles reduce variance or improve fit at compute/interpretability cost. SVMs can work well on scaled moderate data; kernel methods may scale poorly. Compare a simple baseline under the same split and tuning budget.

## Metrics, imbalance and calibration

Confusion matrix counts depend on the threshold. Precision, recall, F-score and PR curves are often informative for rare positives; ROC AUC describes ranking and can look strong under extreme imbalance. Choose threshold from explicit costs/capacity on validation data. Calibrate probabilities if downstream decisions interpret them as risks. Report subgroup sample counts and uncertainty. Class weighting/resampling should occur within training folds and may affect calibration.

## Validation

Prevent target leakage and respect groups/time in splitting. Tune hyperparameters on training/validation folds; do not repeatedly inspect test results. Diagnose errors by class/cohort, inspect calibration and compare to baseline. The local fixture fits logistic regression to synthetic data and validates confusion-matrix arithmetic; it does not establish production quality. References: [scikit-learn classification](https://scikit-learn.org/stable/supervised_learning.html), [precision-recall metrics](https://scikit-learn.org/stable/modules/model_evaluation.html#precision-recall-f-measure-metrics), [calibration](https://scikit-learn.org/stable/modules/calibration.html).
