# Pandas assessment key

1. Labeled axis for rows (and columns).
2. Labels versus positional integer indexing.
3. Match values by index labels during many operations.
4. Preserve entity identity and detect duplicate records.
5. Right key unique for each left-row association as declared.
6. Compare row counts and key multiplicities before/after join.
7. Missing sentinels have dtype-specific propagation; use isna/isna rather than equality.
8. Configure groupby dropna intentionally.
9. View/copy ambiguity may prevent expected mutation or cause warning.
10. Maintain feature/label/entity alignment across reorder.
11. Split first; fit transform on training only.
12. Execute array-level operations without Python loop per row.
13. Temporary full-size arrays coexist.
14. References arbitrary Python objects, higher overhead and slower operations.
15. memory_usage(deep=True) and process peak RSS.
16. Explicit timezone, format and parse error policy.
17. Avoid leakage from correlated same entity.
18. Match forward deployment chronology.
19. Unequal chunk sizes require weighted sums/counts; plain mean misweights chunks.
20. Preserve as explicit missing/unknown or reject per contract.
21. Nullable/missing semantics and operations differ from NumPy dtype.
22. Validate cardinality, counts, unmatched and nulls.
23. Can compact repeated values; unknown categories/vocabulary require policy.
24. Carry stable IDs and apply same permutation to targets.
25. APIs, dtypes and defaults can change.
26. Schema selection, grouping and merge validation on small fixtures.
27. Large data performance/memory and model generalization.
28. Compare results/keys across chunk boundaries and full reference data.
29. Split/group/time protocol and fit preprocessing only within training fold.
30. Passing tests plus realistic version-pinned data-volume/profile and leakage-safe model evaluation. Small frame tests do not establish production capacity.
