# SQL for Machine Learning Data Work interview questions and answers

1. **Question:** What is row grain?
   **Answer:** Grain is what one row represents; state entity/time grain before joins and assert its key.

2. **Question:** How does one-to-many joining change sample weighting?
   **Answer:** It duplicates examples and can overweight entities, including changing class proportions; quantify and fix the join cardinality.

3. **Question:** Why does NULL = NULL not evaluate to true in SQL?
   **Answer:** In SQL three-valued logic, NULL is unknown, so even NULL = NULL is not true; use IS NULL or explicit null-safe operators.

4. **Question:** What turns a left join into effective inner filtering?
   **Answer:** A predicate on the right table in WHERE filters out its NULL-extended rows; move the match filter into ON when retaining unmatched rows.

5. **Question:** What is point-in-time correctness?
   **Answer:** Features for a prediction timestamp must use only data available by that timestamp.

6. **Question:** Why is current dimension state unsafe for historical training?
   **Answer:** Current state may include future updates; use effective-time intervals or a point-in-time snapshot.

7. **Question:** What does a window frame control?
   **Answer:** A window frame defines which ordered rows contribute to the function for each current row.

8. **Question:** How can ties make rankings unstable?
   **Answer:** Rows tied on sort columns can change order; add a stable unique tie-breaker.

9. **Question:** Why bind query parameters?
   **Answer:** Binding prevents values from changing SQL syntax and handles quoting/types safely.

10. **Question:** Why is `SELECT *` risky in feature pipelines?
   **Answer:** Schema additions can silently alter feature meanings, collide names and inflate scanned data; project explicit fields.

11. **Question:** What is data leakage?
   **Answer:** Leakage uses information unavailable at decision time or otherwise contaminates evaluation, inflating offline estimates.

12. **Question:** How can row-count checks expose a bad join?
   **Answer:** Compare expected and actual row counts, key uniqueness and unmatched rates at every join boundary.

13. **Question:** What is the difference between event time and processing time?
   **Answer:** Event time is when the event occurred; processing time is when a system observed/handled it.

14. **Question:** How should a training split be respected in SQL extracts?
   **Answer:** The extraction must preserve split membership and avoid using validation/test labels to construct training features.

15. **Question:** How do you make random sampling reproducible?
   **Answer:** Use a fixed snapshot and deterministic sampling key/seed; record both and verify repeated output identity.

16. **Question:** What metadata makes a dataset rebuildable?
   **Answer:** Record query/version, source snapshots, schema, parameters, time window, transformations and output counts/checksum.

17. **Question:** Why can aggregates leak labels?
   **Answer:** An aggregate can include post-outcome information or mix label-derived values across examples; inspect availability and group boundaries.

18. **Question:** How can missingness itself be informative?
   **Answer:** Missingness may encode source/process behavior; measure it and test whether missing indicators are useful and stable.

19. **Question:** What should be measured for warehouse cost?
   **Answer:** Measure bytes scanned, slot/compute cost, latency and concurrency on representative data using the actual warehouse.

20. **Question:** Why can SQLite plans not predict warehouse performance?
   **Answer:** SQLite has different optimizer, storage, parallelism and scale characteristics; it cannot predict warehouse plans or cost.

21. **Question:** How would you test a temporal boundary?
   **Answer:** Test records exactly before, at and after the validity boundary and assert no future timestamp matches.

22. **Question:** What does a uniqueness assertion protect?
   **Answer:** Uniqueness checks catch duplicate entity keys that can multiply join rows or make labels ambiguous.

23. **Question:** When is a LEFT JOIN appropriate?
   **Answer:** Use LEFT JOIN when unmatched left entities must remain, while explicitly deciding how null-side values are handled.

24. **Question:** How should cohort counts be reported?
   **Answer:** Report denominator and missingness with each cohort metric so low-sample groups are not overstated.

25. **Question:** What evidence supports a claim that a feature is leakage-free?
   **Answer:** Trace source timestamps and transformations, enforce a point-in-time invariant, and test it on historical examples.
