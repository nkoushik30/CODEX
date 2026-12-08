# Regression Algorithms

Regression estimates a numeric target and supports both prediction and structured error analysis. This chapter compares ordinary least squares, Ridge, Lasso, Elastic Net, polynomial basis expansion and robust regression. Model choice depends on feature scale, collinearity, outliers, sample size, interpretability, compute and deployment constraints. Tune complexity and regularization on training/validation data only.

## Linear models and regularization

Ordinary least squares minimizes squared residuals and is sensitive to outliers. Ridge adds an L2 penalty, shrinking coefficients while usually retaining features. Lasso adds L1 penalty and can set coefficients to zero, but selection can be unstable with correlated predictors. Elastic Net combines penalties. Standardize features inside the training pipeline so penalties are comparable. Intercepts and target/feature transformations affect coefficient interpretation.

## Nonlinearity, robust loss and diagnostics

Polynomial or basis features permit nonlinear relationships but increase variance and extrapolation risk. Robust losses reduce influence of large residuals under specific assumptions; they do not automatically handle mislabeled subgroups. Inspect residuals versus fitted values and important covariates, heteroscedasticity, leverage and temporal structure. Compare MAE, RMSE and R²; R² can be negative and depends on the evaluation sample. Report error in target units and by operationally important cohorts.

## Validation and uncertainty

Use a valid split, nested or isolated tuning, and a simple baseline. Cross-validation folds must respect groups/time. Confidence intervals for metrics and coefficients rely on assumptions; bootstrap at the independent sampling unit when appropriate. Do not infer causality from predictive regression coefficients. The fixture compares OLS/Ridge on synthetic collinear data with sklearn and checks metric arithmetic; it does not establish a real model's performance.

References: [scikit-learn linear models](https://scikit-learn.org/stable/modules/linear_model.html), [regression metrics](https://scikit-learn.org/stable/modules/model_evaluation.html#regression-metrics), [ESL chapter on linear methods](https://hastie.su.domains/ElemStatLearn/).
