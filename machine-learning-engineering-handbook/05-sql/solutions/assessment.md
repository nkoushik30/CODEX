# SQL for Machine Learning Data Work assessment answer key

1. **Expected answer:** Grain is what one row represents; state entity/time grain before joins and assert its key.
2. **Expected answer:** It duplicates examples and can overweight entities, including changing class proportions; quantify and fix the join cardinality.
3. **Expected answer:** In SQL three-valued logic, NULL is unknown, so even NULL = NULL is not true; use IS NULL or explicit null-safe operators.
4. **Expected answer:** A predicate on the right table in WHERE filters out its NULL-extended rows; move the match filter into ON when retaining unmatched rows.
5. **Expected answer:** Features for a prediction timestamp must use only data available by that timestamp.
6. **Expected answer:** Current state may include future updates; use effective-time intervals or a point-in-time snapshot.
7. **Expected answer:** A window frame defines which ordered rows contribute to the function for each current row.
8. **Expected answer:** Rows tied on sort columns can change order; add a stable unique tie-breaker.
9. **Expected answer:** Binding prevents values from changing SQL syntax and handles quoting/types safely.
10. **Expected answer:** Schema additions can silently alter feature meanings, collide names and inflate scanned data; project explicit fields.
11. **Expected answer:** Leakage uses information unavailable at decision time or otherwise contaminates evaluation, inflating offline estimates.
12. **Expected answer:** Compare expected and actual row counts, key uniqueness and unmatched rates at every join boundary.
13. **Expected answer:** Event time is when the event occurred; processing time is when a system observed/handled it.
14. **Expected answer:** The extraction must preserve split membership and avoid using validation/test labels to construct training features.
15. **Expected answer:** Use a fixed snapshot and deterministic sampling key/seed; record both and verify repeated output identity.
16. **Expected answer:** Record query/version, source snapshots, schema, parameters, time window, transformations and output counts/checksum.
17. **Expected answer:** An aggregate can include post-outcome information or mix label-derived values across examples; inspect availability and group boundaries.
18. **Expected answer:** Missingness may encode source/process behavior; measure it and test whether missing indicators are useful and stable.
19. **Expected answer:** Measure bytes scanned, slot/compute cost, latency and concurrency on representative data using the actual warehouse.
20. **Expected answer:** SQLite has different optimizer, storage, parallelism and scale characteristics; it cannot predict warehouse plans or cost.
21. **Expected answer:** Test records exactly before, at and after the validity boundary and assert no future timestamp matches.
22. **Expected answer:** Uniqueness checks catch duplicate entity keys that can multiply join rows or make labels ambiguous.
23. **Expected answer:** Use LEFT JOIN when unmatched left entities must remain, while explicitly deciding how null-side values are handled.
24. **Expected answer:** Report denominator and missingness with each cohort metric so low-sample groups are not overstated.
25. **Expected answer:** Trace source timestamps and transformations, enforce a point-in-time invariant, and test it on historical examples.
26. **Expected answer:** **Solution outline:** Deliver a data contract with entity/time grain, key uniqueness assertion, null policy and expected multiplicity for every join.
27. **Expected answer:** **Solution outline:** Report input/output row counts, duplicate keys, unmatched rows and a reasoned expected cardinality; fail the build on unexplained multiplication.
28. **Expected answer:** **Solution outline:** Place intended match restrictions in the join predicate or express null inclusion explicitly; test matched and unmatched entities.
29. **Expected answer:** **Solution outline:** Join on entity and `valid_from <= prediction_time < valid_to`; resolve overlaps and verify no source record after prediction time is used.
30. **Expected answer:** **Solution outline:** Add cases with null, zero, empty string and unknown category; use explicit `IS NULL` and documented missing-data treatment.
