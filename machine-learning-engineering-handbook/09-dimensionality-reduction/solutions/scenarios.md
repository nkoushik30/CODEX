# Dimensionality Reduction scenario solutions

## Scenario 1

Variance retention is unsupervised and not predictive utility; select dimension on valid downstream metric.
## Scenario 2

Global distance is not reliably preserved; avoid interpreting relative cluster spacing literally.
## Scenario 3

Refit within training folds to prevent test distribution information leakage.
## Scenario 4

Use sparse-compatible truncated SVD and avoid unnecessary dense memory cost.
## Scenario 5

Report subspace instability; correlated/equal-variance directions can rotate and individual component interpretation may be fragile.
