# Pandas practical answers

1. Check schema, dtype, nulls, key constraints, units and allowed categories; fail with safe diagnostics.
2. loc selects labels; iloc selects position; duplicate labels can select multiple rows.
3. Fit imputer on train only and apply unchanged to validation/test; preserve missing indicators if informative.
4. `merge(validate='many_to_one')` and assert row-count/key invariants.
5. Left merge and explicit unknown-segment indicator; don't silently drop unmatched.
6. Configure `dropna` deliberately or impute/reject by semantic rule.
7. Parse UTC/timezone explicitly, normalize and sort using stable timestamp plus tie key.
8. Carry ID column, assert uniqueness/alignment; index alone may be reset/duplicated.
9. Vectorized arithmetic avoids Python callback overhead; compare correctness and memory.
10. Use memory_usage(deep=True), inspect dtype/cardinality; object columns often dominate.
11. Chunk and combine associative sufficient statistics; don't average chunk means unweighted.
12. Group split so one user's rows never cross partitions; preserve time order if needed.
