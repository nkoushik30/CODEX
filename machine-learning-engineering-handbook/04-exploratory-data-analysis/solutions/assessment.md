# EDA assessment key

1. Explore quality/distribution and form hypotheses; does not prove cause/generalization.
2. Source, sampling, timestamps, entity, target/label process, units and exclusions.
3. Detect collection/version changes and temporal defects.
4. Related rows crossing folds leak entity-specific signal.
5. Information unavailable at prediction time or derived from outcome enters features.
6. Features joined only if available by prediction cutoff.
7. Simulate future and avoid lookahead.
8. Keep related observations together.
9. Unequal class prevalence.
10. Dominant class can yield high accuracy while missing rare costly class.
11. Investigate validity, tail impact and sensitivity; don't blindly exclude.
12. Bins change visual shape/detail.
13. Small n gives unstable estimate.
14. No; confounding/selection possible.
15. Input/label/relationship distribution changes.
16. Reproducibility, lineage and audit.
17. Robustness to defensible preprocessing/assumption choices.
18. Predefine hypothesis and test on separate holdout.
19. Sampling mechanism changes observed case mix.
20. Audit definition, annotator agreement, timing and noise.
21. Ensure feature existed before prediction/label outcome.
22. Cohort-specific missingness and mechanisms.
23. Pin data/code/environment/seed and regenerate charts/tables.
24. Row count, duplicate key count, missing counts and numeric ranges.
25. Cause, representativeness, fairness and model quality.
26. Verify source/unit/domain; reject or transform with documented rule.
27. Assert disjoint group IDs across splits and temporal boundaries.
28. Removes rare failures and biases measured operational risk.
29. Representative point-in-time/group split data and stable metrics under deployment cohort.
30. Unit evidence plus domain and leakage-safe empirical validation; small summary fixture is not deployment evidence.
