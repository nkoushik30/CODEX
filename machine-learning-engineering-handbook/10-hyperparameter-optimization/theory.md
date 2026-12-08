# Hyperparameter Optimization

Hyperparameter search chooses a training procedure using validation data. The search budget, metric, split, parameter space and selection rule are part of the model. Repeatedly choosing the best noisy score creates selection bias; keep final evaluation separate.

## Search strategies

Grid search exhaustively evaluates a finite Cartesian product and can waste trials on unimportant dimensions. Random search samples combinations and often explores more useful values under equal budget when only a few dimensions matter. Successive halving allocates small resources broadly and increases compute for promising candidates; resource choice and early-stopping bias must match the problem. Bayesian optimization models prior evaluations to choose later trials, but overhead, noisy objectives and conditional spaces affect value. No method compensates for a poor metric or invalid split.

## Search protocol

Define plausible ranges in transformed coordinates (for example, log scale for regularization), conditional constraints and a fixed trial/compute budget. Use the same validation protocol for candidates. Fit preprocessing only within training folds. Parallelism, seeds, failed trials and software versions should be recorded. Select by the primary metric with constraints/tie-breaking rules predeclared; inspect candidate variance and fold scores, not only the maximum. Nested CV or an untouched test is needed to estimate selection performance without optimistic reuse.

## Practical controls

Avoid searching enormous spaces without a reason. Track parameters, resources, split identity, scores, timing and failure status. Check that all candidates receive comparable budgets and that early stopping does not favor fast-learning settings unfairly. Refit the chosen procedure on allowed training data, then evaluate once on held-out data. References: [scikit-learn model selection](https://scikit-learn.org/stable/model_selection.html), [RandomizedSearchCV](https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.RandomizedSearchCV.html), [HalvingGridSearchCV](https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.HalvingGridSearchCV.html), [Bergstra & Bengio random search](https://jmlr.org/papers/v13/bergstra12a.html).

The fixture runs a small, deterministic GridSearchCV over a synthetic dataset. It validates that the search object returns a candidate and score; this is not a benchmark, nested estimate or production model-selection result.
