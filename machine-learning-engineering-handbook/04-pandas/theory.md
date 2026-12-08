# Pandas for Machine Learning Engineering

Pandas provides labeled Series and DataFrame operations for tabular data. Labels, indexes, dtypes and missing-value behavior influence joins, splits and feature pipelines. This chapter covers ingestion, schema checks, selection, missing data, groupby, joins, time series, leakage boundaries, vectorized operations and memory. The fixture validates and aggregates a tiny DataFrame; it does not establish performance for large data or every pandas dtype/version.

## DataFrame semantics and schema

A DataFrame aligns many operations by index labels, not always row position. Duplicate indexes and column labels can make assignment/join behavior surprising. Validate expected columns, dtypes, nullability, key uniqueness and units at ingestion. `.loc` selects labels; `.iloc` selects integer positions. Chained assignment and views/copies require care; use explicit `.loc` and ownership boundaries. Nullable extension dtypes differ from NumPy dtypes and may propagate missing values differently.

## Missing values, aggregation and joins

Missing values can be None, NaN, NaT or `pd.NA`, with dtype-dependent semantics. Decide whether to reject, impute, flag or preserve missingness; fit imputation on training data only. GroupBy defaults can drop NA keys unless configured. Merge cardinality should be validated (`one_to_one`, `many_to_one`, etc.) to detect accidental row fanout. Check row counts and key uniqueness before/after joins. Avoid filling unknown values with zero unless zero has the same meaning.

## ML data boundaries and efficiency

Split by time/entity before learned preprocessing. Preserve stable row IDs through filters, sorts, merges and feature generation; assert target alignment. Avoid `.apply` for simple vectorized arithmetic when a native operation expresses it. Object dtype and Python callbacks can be slow and memory-heavy. Measure deep memory usage, copy behavior and peak intermediates; chunk large pipelines where appropriate. Pin pandas version and parse dates/time zones explicitly.

The lab validates required schema, duplicate keys, grouped sums and many-to-one merge behavior. Three tests use synthetic data only. They do not train models or validate large-scale performance. [Pandas indexing](https://pandas.pydata.org/docs/user_guide/indexing.html), [Merge guide](https://pandas.pydata.org/docs/user_guide/merging.html), [Missing data](https://pandas.pydata.org/docs/user_guide/missing_data.html).
