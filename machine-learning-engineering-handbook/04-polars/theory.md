# Polars for Machine Learning Engineering

Polars is a columnar DataFrame library with eager and lazy APIs, expression-based transformations and query optimization. Its execution model differs from pandas in indexing, nulls, expressions, streaming and collection. This chapter covers DataFrame/LazyFrame, expressions, schema, joins, grouping, null handling, streaming, memory and interoperability. The fixture and tests were run with Polars 2.2.0 from a temporary target directory; only the small local examples were validated.

## Expressions and lazy plans

Polars expressions describe column operations and can be optimized as a query plan. LazyFrame defers execution until collect or sink, enabling projection and predicate pushdown when supported. Eager DataFrame executes immediately. Inspect `explain()` and profile representative data rather than assuming all operations stream or push down. Avoid collecting intermediate results unnecessarily; materialization can dominate memory.

## Types, joins and nulls

Declare/inspect schema; casts can fail or introduce nulls depending on strictness. Polars null semantics differ from floating NaN and from pandas missing values. Group-by null behavior and join validation must be explicit. Verify join cardinality and row counts. Sort order and tie behavior should be specified. Preserve stable row keys through transformations; do not rely on implicit row index semantics.

## ML pipeline and interoperability

Fit data-dependent transformations only on training partitions, whether eager or lazy. Group/time splits must occur before learned aggregation or imputation that could leak. Streaming has operator and data-type constraints, so measure peak memory. Conversion between Polars, Arrow, NumPy and pandas may copy or change null/dtype representation. Pin Polars/Arrow versions and test output schema and row alignment.

The fixture expresses schema validation, lazy filter/select and grouped totals using Polars expressions. Its tests are skipped when Polars is unavailable; they have not run in this environment. No throughput or memory claim is made. [Polars lazy guide](https://docs.pola.rs/user-guide/lazy/), [Polars expressions](https://docs.pola.rs/user-guide/expressions/), [Polars data types](https://docs.pola.rs/user-guide/concepts/data-types-and-structures/).
