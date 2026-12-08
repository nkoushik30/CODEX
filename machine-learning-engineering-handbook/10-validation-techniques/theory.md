# Validation Techniques for Machine Learning

Validation estimates generalization under a stated deployment process. The split must prevent information leakage and preserve the units and time relationships that will exist in production. Random row splitting is not universally valid: repeated people, sites, adjacent windows or near-duplicates can cross folds.

## Holdout and cross-validation

Reserve an untouched test set for final evaluation; do not tune repeatedly against it. K-fold cross-validation rotates held-out folds, but fold construction must match sampling. Stratification can preserve class proportions for independent classification rows; it does not prevent group or time leakage. GroupKFold keeps each group in one fold. TimeSeriesSplit trains on earlier observations and validates later ones; use a gap when label or feature windows overlap.

## Leakage and model selection

Leakage includes future outcomes, target-derived features unavailable at prediction time, duplicates across folds, or preprocessing fitted on all rows. Put learned transformations inside a pipeline so they fit separately on each training fold. Feature selection, threshold selection and hyperparameter search belong inside the selection process. Nested CV uses inner folds for selection and outer folds to estimate the complete procedure when no independent test cohort is available.

## Match the deployment boundary

Predict future demand: use forward chaining and preserve forecast horizon and label delay. Predict unseen people: group by person. Predict new hospitals: hold out sites. For drift, report rolling-origin windows rather than only a pooled mean. Record boundaries, groups, seeds, preprocessing, metrics and denominators. Fold variation is not automatically a deployment confidence interval. A score supports a conditional claim about a sample and protocol, not a guarantee under shift. References: [scikit-learn cross-validation](https://scikit-learn.org/stable/modules/cross_validation.html), [data leakage pitfalls](https://scikit-learn.org/stable/common_pitfalls.html#data-leakage), [TimeSeriesSplit](https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.TimeSeriesSplit.html), [GroupKFold](https://scikit-learn.org/stable/modules/generated/sklearn.model_selection.GroupKFold.html).

The fixture below constructs expanding forward index folds and an optional gap. It checks sorted timestamps only; it does not inspect feature availability, group boundaries or label overlap semantics.
