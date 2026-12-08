# Preprocessing, feature engineering and leakage

Preprocessing changes raw values into model inputs. Handle missing values based on the data mechanism, fit imputation on training only and optionally include a missingness indicator. Fit scaling or encoding on training only and apply learned state to validation and serving. Standardization subtracts a mean and divides by standard deviation. Min-max scaling ties to observed extrema and new inputs can fall outside the original range. For unknown categoricals, choose an explicit policy. One-hot encoding can create high dimensionality. Target encoding must avoid using labels from rows being transformed or evaluation data, often through inner out-of-fold fitting.

Data leakage includes direct target columns, post-outcome signals, temporal future information and group overlaps. Split first using the unit of generalization. Entities appearing in both sets can inflate evidence. Place transforms in a pipeline so each cross-validation fold fits its own transformation. Record schema, learned transforms and input distributions. Serving must reuse the trained transform and define unseen values. Inspect train/serve skew separately from concept drift.

## Interview and revision

Explain how imputation, scaling and feature selection can each leak information if fitted globally before cross-validation.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [scikit-learn 1.7.2 common pitfalls and data leakage](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/common_pitfalls.rst)
- [scikit-learn group and time validation](https://raw.githubusercontent.com/scikit-learn/scikit-learn/1.7.2/doc/modules/cross_validation.rst)
