# Polars practical tasks

1. Compare eager DataFrame and lazy LazyFrame execution boundaries.
2. Build a lazy scan that projects only required columns and filters early.
3. Inspect optimized and unoptimized plans with explain.
4. Validate schema and strict casts for numeric features.
5. Group events by user while defining null-key policy.
6. Validate join cardinality and preserve row IDs.
7. Compare NaN and null behavior in filtering and aggregation.
8. Stream a large CSV sink where supported and measure peak RSS.
9. Convert Polars to NumPy/pandas and check dtype, null and copy semantics.
10. Split by time/entity before learned transformations.
11. Profile collect points and avoid repeated materialization.
12. Pin Polars version and test schema across upgrade.
