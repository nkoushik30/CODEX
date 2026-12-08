# Pandas scenario responses

## PD-01
Check key uniqueness and merge cardinality before/after; determine if duplicate records are valid versions or bad data. Deduplicate by explicit effective-time rule or fail.

## PD-02
Keep missingness as null/indicator or train-only imputation; zero is a separate value unless domain defines equivalence. Validate missing subgroup behavior.

## PD-03
Align on explicit stable keys or use positional arrays only after verifying order/length. Assert no unexpected missing/duplicate labels.

## PD-04
Split chronologically with forecast horizon and embargo; fit preprocessing on past only and reserve later evaluation periods.

## PD-05
Use categorical/nullable types only if cardinality/semantics support it; benchmark memory and serialization/downstream compatibility, preserve unknown category behavior.
