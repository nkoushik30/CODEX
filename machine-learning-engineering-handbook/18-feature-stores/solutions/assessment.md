# Feature Stores assessment answer key

1. **Expected answer:** Platform managing feature definitions and serving offline/online feature values.
2. **Expected answer:** Historical/batch feature storage for training and analysis.
3. **Expected answer:** Low-latency serving store for prediction-time features.
4. **Expected answer:** Object/key identifying subject for feature values.
5. **Expected answer:** Only use values available at prediction time.
6. **Expected answer:** Different feature values/semantics during training versus inference.
7. **Expected answer:** Age/delay of feature value relative to source events.
8. **Expected answer:** Compute and write feature values to serving/storage layer.
9. **Expected answer:** Timestamp when event occurred, distinct from ingestion time.
10. **Expected answer:** Define watermark/correction and update order based on event version.
11. **Expected answer:** Catalog of definitions, ownership, schema and usage.
12. **Expected answer:** Track semantic code/source changes and parity.
13. **Expected answer:** Join historical features using a prediction timestamp cutoff.
14. **Expected answer:** Prevent cross-tenant collision/access in shared storage/cache.
15. **Expected answer:** Freshness, missingness, range, distribution, read/write errors and skew.
16. **Expected answer:** Recompute historical feature values from source events.
17. **Expected answer:** Avoid serving partially rewritten features.
18. **Expected answer:** Remove required data across online/offline/derived copies.
19. **Expected answer:** Silent missingness may shift model behavior and hide source failure.
20. **Expected answer:** It creates unrealistically optimistic evaluation and production failure.
21. **Expected answer:** Open-source feature store project.
22. **Expected answer:** Historical feature source and low-latency serving backend abstractions.
23. **Expected answer:** Difference between training and serving feature distributions/values.
24. **Expected answer:** Based on access pattern, latency, governance, scale and operations.
25. **Expected answer:** No; definitions, timestamps and materialization must be validated.
26. **Expected answer:** Choose stable entity identity and event-time semantics; avoid PII key leakage and hot-key concentration.
27. **Expected answer:** Share transformation definitions or versioned outputs and compare values on identical entity/time samples.
28. **Expected answer:** Join using event/availability time at prediction cutoff and test late-arriving updates.
29. **Expected answer:** Specify update delay, availability, stale behavior and read latency SLO by feature group.
30. **Expected answer:** Balance batch recompute, streaming updates, backfill and consistency with source events.
