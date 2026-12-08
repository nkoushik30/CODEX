# Polars scenario responses

## POL-01
Return LazyFrame/expression instead of collecting; materialize once at output boundary and inspect optimized plan to verify pushdown.

## POL-02
Assert dimension key uniqueness and join cardinality, check row count; resolve valid duplicates by effective-date rule or reject.

## POL-03
Normalize null/NaN representation at boundary, record dtype and test comparisons, filters and aggregates across conversions.

## POL-04
Inspect explain/profile for non-streamable operators and peak RSS; partition/chunk or change plan while validating equivalent semantics.

## POL-05
Pin versions, declare schema explicitly, compare representative fixtures and migration notes, and gate rollout on dtype/feature identity tests.
