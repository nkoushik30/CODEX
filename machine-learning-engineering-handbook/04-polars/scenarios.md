# Polars scenarios

## POL-01 · Lazy plan unexpectedly collects
A helper calls collect in the middle and prevents downstream pushdown. Preserve laziness.

## POL-02 · Join multiplies rows
Duplicate dimension keys inflate features. Detect and resolve cardinality.

## POL-03 · Null versus NaN mismatch
Missing values compare differently after pandas/Polars conversion. Define a stable missing-data contract.

## POL-04 · Streaming pipeline OOM
A requested streaming plan falls back to materialization. Inspect unsupported operators and bound memory.

## POL-05 · Upgrade changes schema
Dependency upgrade changes inferred dtype and downstream model features. Pin and contract-test.
