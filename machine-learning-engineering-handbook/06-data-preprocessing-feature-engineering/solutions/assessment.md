# Preprocessing and Feature Engineering assessment answer key

1. **Expected answer:** Learned statistics must not see held-out data; fitting inside a pipeline also avoids fold leakage.
2. **Expected answer:** For nominal categories without a meaningful order, it injects artificial numeric rank.
3. **Expected answer:** Follow an explicit tested fallback and trigger monitoring; do not crash or silently remap meaning.
4. **Expected answer:** Missingness can carry signal, but behavior must be justified and monitored for source changes.
5. **Expected answer:** Only use feature data available at or before the prediction instant.
6. **Expected answer:** A controlled comparison that removes/adds a feature group to estimate incremental value.
7. **Expected answer:** Distance-based and many regularized/gradient optimizers; exact impact is estimator-dependent.
8. **Expected answer:** Bundled/versioned with the estimator or a shared implementation with parity tests.
9. **Expected answer:** Run common fixtures through both paths and compare encoded values, null handling and tolerances.
10. **Expected answer:** Inconsistent fit/transform, train-test leakage through preprocessing and manual step drift.
11. **Expected answer:** Related entities or future records can appear in both sets, leaking identity/time structure.
12. **Expected answer:** Use a documented grouping/unknown policy and monitor frequency; avoid arbitrary target-informed encoding.
13. **Expected answer:** It can leak labels unless computed out-of-fold with smoothing and careful temporal/group boundaries.
14. **Expected answer:** Same-shaped features can change meaning, creating silent inference mismatch.
15. **Expected answer:** A transform whose parameters/vocabulary are estimated from data, such as median imputation or scaling.
16. **Expected answer:** Learned statistics must not see held-out data; fitting inside a pipeline also avoids fold leakage.
17. **Expected answer:** For nominal categories without a meaningful order, it injects artificial numeric rank.
18. **Expected answer:** Follow an explicit tested fallback and trigger monitoring; do not crash or silently remap meaning.
19. **Expected answer:** Missingness can carry signal, but behavior must be justified and monitored for source changes.
20. **Expected answer:** Only use feature data available at or before the prediction instant.
21. **Expected answer:** A controlled comparison that removes/adds a feature group to estimate incremental value.
22. **Expected answer:** Distance-based and many regularized/gradient optimizers; exact impact is estimator-dependent.
23. **Expected answer:** Bundled/versioned with the estimator or a shared implementation with parity tests.
24. **Expected answer:** Run common fixtures through both paths and compare encoded values, null handling and tolerances.
25. **Expected answer:** Inconsistent fit/transform, train-test leakage through preprocessing and manual step drift.
26. **Expected answer:** Split first, fit preprocessing and estimator in one Pipeline on training folds, then evaluate without refitting on held-out data.
27. **Expected answer:** Use one-hot/appropriate encoder for nominal categories; ordinal encoding only where rank semantics are justified.
28. **Expected answer:** Define a stable unknown-category policy and test new values; for sklearn OneHotEncoder handle_unknown can ignore but monitor rates.
29. **Expected answer:** Use indicators only with rationale, train-fit imputation, and track per-feature missing rate by cohort/time.
30. **Expected answer:** Use event availability timestamp and causal windows; test strict as-of boundaries.
