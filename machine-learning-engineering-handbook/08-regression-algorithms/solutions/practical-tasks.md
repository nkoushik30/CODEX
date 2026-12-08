# Regression Algorithms task solutions

1. **Expected approach:** Use Ridge shrinkage and validation-selected alpha; inspect coefficient stability and prediction metrics.
2. **Expected approach:** Standardize inside folds, tune alpha on training validation and report instability among correlated predictors.
3. **Expected approach:** Explain linear versus squared penalty, outlier sensitivity and business cost; report in target units.
4. **Expected approach:** Plot residuals against fitted/time/features and check heteroscedasticity, nonlinearity, outliers and dependence.
5. **Expected approach:** Place feature generation/scaling/model in a pipeline and choose degree/regularization using validation.
6. **Expected approach:** State sampling/model assumptions and dependence; use appropriate robust/bootstrap inference when needed.
7. **Expected approach:** Use same split, metric and tuning budget; prefer complexity only for stable held-out improvement.
8. **Expected approach:** Confirm data quality and target definition, compare robust loss and standard metric, report affected cohorts.
9. **Expected approach:** Keep dependent entities within folds and ensure validation estimates match deployment generalization.
10. **Expected approach:** It means model squared error exceeds the evaluation-set mean baseline under that definition; inspect split/target/data.
11. **Expected approach:** Detect out-of-range inputs, bound/fallback and avoid assuming polynomial behavior outside observed support.
12. **Expected approach:** Known synthetic data checks code and metric arithmetic only, not a claim about real model quality.
