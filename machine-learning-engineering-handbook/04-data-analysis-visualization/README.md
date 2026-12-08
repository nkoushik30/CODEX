# DataFrames, arrays and exploratory visualization

NumPy arrays carry shape, dtype and strides. Broadcasting compares trailing dimensions, which must match or be 1. A vector `(d,)` broadcasts across `X` shape `(n,d)`; a column `(n,1)` broadcasts across features. A view may share backing memory, while some indexing creates a copy. Check dtype promotion, integer overflow and the cost of temporary arrays. Pandas and Polars represent tabular data, but operation, null and lazy execution behavior differ. Use explicit schema and column names, validate join multiplicity and project only needed columns. In Pandas, many-to-many joins multiply matches and `validate=` can enforce the intended relationship. Lazy query plans can push filtering and projection before I/O.

EDA begins with row grain, units, label availability, missingness, range, duplicates and time coverage. Histograms depend on bin choice and can conceal class differences. Box plots summarize distributions and do not identify cause. Scatterplots and grouped summaries reveal relationships. Record group counts and inspect anomalies under a reproducible policy. Visualize missingness and drift separately from model quality. Mark whether a plot comes from actual data or an illustrative synthetic sample.

## Interview and revision

Explain whether `(3,1)` and `(1,4)` broadcast and how many elements the resulting operation creates. The result shape is `(3,4)`.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [NumPy 2.2.6 broadcasting](https://raw.githubusercontent.com/numpy/numpy/v2.2.6/doc/source/user/basics.broadcasting.rst)
- [Pandas 2.3.3 merging and join validation](https://raw.githubusercontent.com/pandas-dev/pandas/v2.3.3/doc/source/user_guide/merging.rst)
