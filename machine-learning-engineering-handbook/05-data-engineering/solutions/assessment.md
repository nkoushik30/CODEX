# ML Data Engineering assessment answer key

1. **Expected answer:** The time the source event occurred, distinct from when the pipeline processed it.
2. **Expected answer:** It supports deduplication and idempotent replay when delivery or execution retries.
3. **Expected answer:** No. External effects still need idempotency, transactional coordination or reconciliation.
4. **Expected answer:** A progress estimate that helps bound waiting for late event-time data; it does not prove no later events will arrive.
5. **Expected answer:** Specify a lateness policy, correction/retraction behavior and recomputation scope from measured source delays.
6. **Expected answer:** It enables audit, transformation fixes and replay without reconstructing from lossy curated outputs.
7. **Expected answer:** Schema, identity, units, timestamps, nullability, compatibility, ownership and quality expectations.
8. **Expected answer:** Too many tiny files or skewed hot partitions increase metadata and processing overhead.
9. **Expected answer:** It may overload live systems, rewrite historical data inconsistently or publish partial results.
10. **Expected answer:** Every feature value used for a prediction was available no later than that prediction time.
11. **Expected answer:** Freshness, volume, uniqueness, nulls, ranges, duplicates, labels and cohort coverage.
12. **Expected answer:** Use compatibility rules, dual support and staged consumer/producer deployment before deleting old fields.
13. **Expected answer:** Repeating the same logical operation yields the same state rather than applying its effect multiple times.
14. **Expected answer:** Persist checkpoints/partition identity, validate outputs and replay only deterministic safe work.
15. **Expected answer:** It preserves diagnosability while preventing invalid records from silently contaminating downstream training.
16. **Expected answer:** Source snapshots, transformation/query versions, parameters and output identity needed for provenance/rebuild.
17. **Expected answer:** A job can succeed while source delay or backlog makes its output stale.
18. **Expected answer:** It reduces exposure, access burden, retention risk and unnecessary processing.
19. **Expected answer:** A skewed key that concentrates work on a limited partition/worker and constrains throughput.
20. **Expected answer:** Silent schema, labeling or cohort changes alter the training distribution and invalidate metrics.
21. **Expected answer:** Raw preserves source evidence; curated layers encode validated, documented transformations.
22. **Expected answer:** When the pipeline observes or handles a record, not necessarily when the event happened.
23. **Expected answer:** Reconcile counts/keys, verify quality and temporal constraints, and publish atomically or by validated partition.
24. **Expected answer:** Basic validation, deterministic aggregation and duplicate suppression within one process only.
25. **Expected answer:** Compare transformations and point-in-time outputs on shared examples and monitor serving/training drift.
26. **Expected answer:** Version the schema; specify required fields, stable event key, entity key, units, timezone, event/processing time and compatibility policy.
27. **Expected answer:** Use a stable event identity and deterministic upsert/deduplication rule; test duplicate delivery and ensure downstream totals do not double-count.
28. **Expected answer:** Choose a lateness window from source delay evidence, define correction/retraction handling and monitor late-event distribution.
29. **Expected answer:** Use a bounded isolated job, snapshot/watermark, idempotent writes, concurrency budget and reconciliation before exposing results.
30. **Expected answer:** Use common filter/time access patterns, validate partition sizes and avoid high-cardinality tiny files or a single hot partition.
