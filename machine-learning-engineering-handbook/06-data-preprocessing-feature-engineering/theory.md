# Data Preprocessing and Feature Engineering

Preprocessing transforms raw observations into features while preserving training/evaluation boundaries and production parity. Fit learned transforms only on training data, encode missingness and categories deliberately, and keep feature definitions versioned. This chapter covers split strategy, leakage, imputation, scaling, encoding, date/text features, skew, rare categories, feature selection, pipelines, monitoring and reproducible deployment.

## Fit/transform boundaries

Split data before estimating imputation values, scales, vocabularies, feature selection or dimensionality reduction. A transformation may be deterministic per row or learned from a population; learned state must be fit on training folds only and then applied unchanged to validation/test and serving data. Use pipeline abstractions to bind transformation and estimator together. For time or entity-correlated data, random splitting can leak information even when preprocessing is correct.

## Feature definitions and missingness

Define units, valid ranges, timezone, event availability and fallback behavior. Imputation is an assumption, not a neutral repair: add indicators when missingness may carry information and monitor missing rates. One-hot encoding handles nominal categories; ordinal encoding assumes order. Decide how unseen categories behave. Scale features when the estimator is scale-sensitive. Avoid target-derived aggregates that cross fold or time boundaries.

## Selection, parity and operations

Feature engineering should have a hypothesis, a versioned implementation and a held-out test. Use ablations to measure incremental value and inspect subgroup effects. Avoid duplicate correlated features unless they serve a validated reason. Serialize preprocessing with the model artifact, compare online/offline values on shared examples, and monitor schema, missingness and distribution shifts. The fixture uses scikit-learn Pipeline with imputation/scaling and a train/test split; synthetic tests check that fitted preprocessing uses training data only.

References: [scikit-learn common pitfalls](https://scikit-learn.org/stable/common_pitfalls.html), [Pipeline API](https://scikit-learn.org/stable/modules/generated/sklearn.pipeline.Pipeline.html), [ColumnTransformer API](https://scikit-learn.org/stable/modules/generated/sklearn.compose.ColumnTransformer.html).
