# Validation Techniques practical task solutions

1. **Expected approach:** Use forward chaining and preserve forecast horizon/label delay; add a gap if windows overlap.
2. **Expected approach:** Use group-aware splitting and assert disjoint group identities.
3. **Expected approach:** Fit scaler inside a pipeline separately within every training fold.
4. **Expected approach:** Select using CV on training data and evaluate the untouched test once.
5. **Expected approach:** Preserve proportions only if rows are otherwise independent and the deployment sampling matches.
6. **Expected approach:** Inner folds select model; outer folds estimate the full selection procedure.
7. **Expected approach:** Exclude training windows whose feature/label availability overlaps validation.
8. **Expected approach:** Deduplicate or group repeated entities and assert no duplicate identity crosses folds.
9. **Expected approach:** Hold out sites or group by site to match unseen-site use.
10. **Expected approach:** Use rolling-origin folds and report each period, counts and metrics.
11. **Expected approach:** It measures observed split variation, not automatically a deployment confidence interval.
12. **Expected approach:** It checks sorted timestamps and boundaries only; it does not prove absence of feature leakage.
