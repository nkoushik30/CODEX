# ML Data Engineering interview questions and answers

1. **Question:** What is event time?
   **Answer:** The time the source event occurred, distinct from when the pipeline processed it.

2. **Question:** Why is a stable event ID useful?
   **Answer:** It supports deduplication and idempotent replay when delivery or execution retries.

3. **Question:** Does checkpointing guarantee exactly-once side effects?
   **Answer:** No. External effects still need idempotency, transactional coordination or reconciliation.

4. **Question:** What is a watermark?
   **Answer:** A progress estimate that helps bound waiting for late event-time data; it does not prove no later events will arrive.

5. **Question:** How should late data be handled?
   **Answer:** Specify a lateness policy, correction/retraction behavior and recomputation scope from measured source delays.

6. **Question:** Why preserve raw immutable events?
   **Answer:** It enables audit, transformation fixes and replay without reconstructing from lossy curated outputs.

7. **Question:** What belongs in a data contract?
   **Answer:** Schema, identity, units, timestamps, nullability, compatibility, ownership and quality expectations.

8. **Question:** Why can partitioning hurt?
   **Answer:** Too many tiny files or skewed hot partitions increase metadata and processing overhead.

9. **Question:** What makes a backfill risky?
   **Answer:** It may overload live systems, rewrite historical data inconsistently or publish partial results.

10. **Question:** What is point-in-time feature correctness?
   **Answer:** Every feature value used for a prediction was available no later than that prediction time.

11. **Question:** Which pipeline checks go beyond schema?
   **Answer:** Freshness, volume, uniqueness, nulls, ranges, duplicates, labels and cohort coverage.

12. **Question:** How should schema evolution be rolled out?
   **Answer:** Use compatibility rules, dual support and staged consumer/producer deployment before deleting old fields.

13. **Question:** What is an idempotent write?
   **Answer:** Repeating the same logical operation yields the same state rather than applying its effect multiple times.

14. **Question:** How can a partial batch failure be recovered?
   **Answer:** Persist checkpoints/partition identity, validate outputs and replay only deterministic safe work.

15. **Question:** Why quarantine bad rows?
   **Answer:** It preserves diagnosability while preventing invalid records from silently contaminating downstream training.

16. **Question:** What does lineage record?
   **Answer:** Source snapshots, transformation/query versions, parameters and output identity needed for provenance/rebuild.

17. **Question:** Why monitor lag and freshness separately from job success?
   **Answer:** A job can succeed while source delay or backlog makes its output stale.

18. **Question:** How does sensitive data minimization help?
   **Answer:** It reduces exposure, access burden, retention risk and unnecessary processing.

19. **Question:** What is a hot key?
   **Answer:** A skewed key that concentrates work on a limited partition/worker and constrains throughput.

20. **Question:** How can data quality create model risk?
   **Answer:** Silent schema, labeling or cohort changes alter the training distribution and invalidate metrics.

21. **Question:** Why should raw and curated layers differ?
   **Answer:** Raw preserves source evidence; curated layers encode validated, documented transformations.

22. **Question:** What is processing time?
   **Answer:** When the pipeline observes or handles a record, not necessarily when the event happened.

23. **Question:** What should happen before publishing a backfill?
   **Answer:** Reconcile counts/keys, verify quality and temporal constraints, and publish atomically or by validated partition.

24. **Question:** What does the local test fixture prove?
   **Answer:** Basic validation, deterministic aggregation and duplicate suppression within one process only.

25. **Question:** How should online/offline feature parity be checked?
   **Answer:** Compare transformations and point-in-time outputs on shared examples and monitor serving/training drift.
