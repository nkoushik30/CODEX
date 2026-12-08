# Polars assessment key

1. Immediate result versus deferred plan.
2. Declarative column computation.
3. Avoid reading unused columns.
4. Push filtering toward source when supported.
5. Execute and materialize.
6. Prevent silent dtype changes from sample inference.
7. NaN is float value; null is missing marker.
8. Cast rejects invalid value rather than silently coercing.
9. Preserve feature/entity/target alignment.
10. Unique keys, merge validation/count checks.
11. No; only supported plans stream.
12. Planned/optimized operators and pushdown.
13. Memory/time to compute/store intermediate.
14. Missing-key rows may be included/dropped per behavior.
15. Split first and fit learned transforms on train only.
16. Null representation, dtype, shape, copy.
17. Estimate may omit intermediates/peak and concurrent process usage.
18. Reproducible API/schema/optimizer behavior.
19. Inspect optimized explain output and benchmark read/filter counts.
20. It may materialize or fall back; inspect plan/runtime.
21. Specify preservation, unknown/imputation/reject policy.
22. Catch schema drift and alignment failures.
23. Validate unique event IDs, filter nonnegative amounts, sum per user and sort.
24. No; skipped because dependency missing.
25. Course-pinned Polars dependency.
26. Version-pinned realistic benchmark with peak RSS and semantics checks.
27. It materializes early and blocks downstream optimization.
28. Run schema/output/edge-contract suite and profile before rollout.
29. Features remain paired with correct target/entity row.
30. After installing dependency, tests plus representative dataset plan/profile and leakage-safe model evaluation. Supplied code alone does not validate performance.
