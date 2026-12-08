# Hyperparameter Optimization assessment answer key

1. **Expected answer:** A validation-based selection criterion over training procedures.
2. **Expected answer:** Exhaustive evaluation of a finite parameter product.
3. **Expected answer:** Exploring broad spaces when only some dimensions matter.
4. **Expected answer:** Allocate small resources broadly, then more to promising candidates.
5. **Expected answer:** Use a surrogate of prior trials to propose subsequent candidates.
6. **Expected answer:** The maximum of noisy validation estimates tends to be high.
7. **Expected answer:** Estimate selected procedure once without repeated tuning.
8. **Expected answer:** Inner selection and outer estimation of the selection pipeline.
9. **Expected answer:** Regularization strength can matter multiplicatively across orders of magnitude.
10. **Expected answer:** Parameters, split, metric, seed, resource, score, runtime and status.
11. **Expected answer:** Fold-specific fitting avoids leakage.
12. **Expected answer:** Candidates may rank differently at low versus full resource.
13. **Expected answer:** Prevents post-hoc metric selection to justify a preferred model.
14. **Expected answer:** Bound on trials, time or compute allocated.
15. **Expected answer:** Limit queued work and memory pressure in parallel search.
16. **Expected answer:** Fit the best selected candidate on all supplied search training data.
17. **Expected answer:** Not necessarily after search selection; nested/untouched test helps.
18. **Expected answer:** Evidence about search feasibility and reproducibility.
19. **Expected answer:** It verifies search adds value over simple reference.
20. **Expected answer:** Some parameters apply only for certain model families/choices.
21. **Expected answer:** Surrogate computation and sequential decision latency.
22. **Expected answer:** Different trial count/resources confound search method evaluation.
23. **Expected answer:** That code runs on a controlled fixture, not real-world model performance.
24. **Expected answer:** Avoid CPU/memory oversubscription and unstable resource pressure.
25. **Expected answer:** Final estimate after model selection is fixed.
26. **Expected answer:** Sample plausible C values on logarithmic scale and document bounds.
27. **Expected answer:** Hold split/budget/metric fixed and compare best score plus search coverage.
28. **Expected answer:** Use train-only CV and reserve final untouched test for one final estimate.
29. **Expected answer:** Bound trials/time/resource before starting and record early stopping rules.
30. **Expected answer:** Use a pipeline so each fold fits transforms only on training data.
