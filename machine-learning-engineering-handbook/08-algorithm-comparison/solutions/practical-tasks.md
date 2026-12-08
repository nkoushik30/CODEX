# Algorithm Comparison practical task solutions

1. **Expected approach:** Keep preprocessing/splits/metrics/tuning budgets aligned, and include operational cost in results.
2. **Expected approach:** Use identical CV folds and report mean/variation plus cohort counts rather than a single best fold.
3. **Expected approach:** Fit scaling in pipeline for scale-sensitive models; tree models often differ; compare fairly.
4. **Expected approach:** Benchmark target hardware under representative concurrency, warm/cold start and batch sizes.
5. **Expected approach:** Use training/validation or nested CV for selection and touch held-out test once for final estimate.
6. **Expected approach:** Evaluate reliability and decision threshold on valid data; AUC alone is not probability quality.
7. **Expected approach:** Document feature requirements, dependencies, update frequency, explanation and on-call implications.
8. **Expected approach:** Use fold strategy matching deployment dependence/time; random splits can overstate performance.
9. **Expected approach:** Set minimum meaningful metric improvement and resource/interpretability budget before comparing.
10. **Expected approach:** Hold other factors constant and remove feature groups; attribute differences only with controlled evidence.
11. **Expected approach:** Capture data snapshot, library versions, seed, folds, metric, hardware and tuning budget.
12. **Expected approach:** The fixture only checks compatible candidates in a shared synthetic CV; not a universal ranking.
