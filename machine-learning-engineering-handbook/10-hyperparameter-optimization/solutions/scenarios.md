# Hyperparameter Optimization scenario solutions

## Scenario 1

Account for selection bias; keep untouched evaluation and report search budget/selection process.

## Scenario 2

Inspect per-fold scores and uncertainty; use robust selection or repeat appropriate validation.

## Scenario 3

Move transform inside estimator pipeline to prevent validation information from fitting it.

## Scenario 4

Check that resource/ranking behavior is appropriate; use full-budget comparison or alternative schedule.

## Scenario 5

Bound n_jobs/pre_dispatch and model/data copies; measure resource budget.
