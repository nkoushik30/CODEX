# Evaluation, tuning and interpretability

Use metrics matched to the error contract. MAE weights absolute error; RMSE emphasizes large residuals. Precision and recall depend on decision thresholds. ROC-AUC assesses ranking across thresholds, while precision-recall summaries reveal behavior when positives are rare and depend on prevalence. Evaluate calibration with reliability plots and probabilistic losses. AUC does not certify probability calibration. For clusters, silhouette assesses within/nearest-other separation under the chosen distance; it does not prove usefulness or validity for a business task.

Cross-validation should reflect grouped, temporal or IID assumptions. Tuning on a final set invalidates independence. Nested validation separates model selection and performance estimation when appropriate. Compare fixed baselines and include uncertainty by groups or periods. Permutation feature importance evaluates performance loss under a chosen hold-out shuffle; correlated variables may substitute for each other. Local attribution explains model behavior under assumptions and does not establish causation. Assess slices and stability before relying on explanations.

## Interview and revision

Explain why SHAP or importance estimates describe the fitted model's behavior and do not prove a feature causes the outcome.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
