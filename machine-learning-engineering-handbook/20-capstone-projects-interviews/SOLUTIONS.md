# Phase 20 worked solution

Use the [practice prompts](PRACTICE.md) first.

## Reference approach

Set prediction and outcome windows, create point-in-time features and deduplicate by entity/time. Compare baseline, regularized logistic regression and a tree under the same split. Select threshold at real capacity, then freeze it before final evaluation. Preserve dataset and transformer versions and validate input schema in serving. Include a smaller test fixture that covers missing data, nonfinite values and reproducibility. Give a fallback for invalid input and a promotion gate involving both model and operational evidence.
