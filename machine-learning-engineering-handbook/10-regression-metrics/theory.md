# Regression Metrics

Regression metrics summarize different aspects of numeric prediction error. MAE weights absolute error linearly; RMSE gives larger residuals extra weight; R² compares squared error to a mean baseline and can be negative. MAPE is unstable near zero and can overweight small actual values. Choose metrics from decision costs and report target units, cohort counts and uncertainty.

## Metric properties

MAE is robust relative to squared loss but less smooth for optimization. RMSE is sensitive to outliers and emphasizes large errors. R² is not a percentage of “accuracy,” is sample-dependent and can be negative on held-out data. MAPE is undefined at zero and problematic near zero; sMAPE variants have their own interpretation issues. Pinball loss evaluates quantile predictions; interval coverage/width evaluate uncertainty intervals.

## Evaluation practice

Compute metrics on untouched valid predictions, compare against a baseline and stratify by time/value/cohort. Avoid aggregating errors in a way that hides high-cost cases. Use bootstrap or repeated/grouped validation at the independent unit. For forecasts, evaluate rolling-origin windows and horizon-specific errors. The fixture implements MAE/RMSE/R² and pinball loss and checks known vectors; it does not choose a business-optimal metric. References: [scikit-learn regression metrics](https://scikit-learn.org/stable/modules/model_evaluation.html#regression-metrics), [Forecasting: Principles and Practice](https://otexts.com/fpp3/accuracy.html).
