# Data Processing Systems interview questions and answers

1. **Question:** What is batch processing?
   **Answer:** Processing a bounded set of records in a job.

2. **Question:** What is stream processing?
   **Answer:** Continuous processing of unbounded events with state/time semantics.

3. **Question:** What is event time?
   **Answer:** Time an event occurred at source.

4. **Question:** What is processing time?
   **Answer:** Time system processes event.

5. **Question:** What is watermark?
   **Answer:** Progress estimate for event-time completeness.

6. **Question:** What is late event?
   **Answer:** Event arriving after expected watermark/window boundary.

7. **Question:** What is tumbling window?
   **Answer:** Fixed-size non-overlapping time interval.

8. **Question:** What is sliding window?
   **Answer:** Overlapping intervals advanced at configured step.

9. **Question:** What is session window?
   **Answer:** Window grouped by activity gaps.

10. **Question:** What is backpressure?
   **Answer:** Mechanism limiting upstream processing to downstream capacity.

11. **Question:** What is checkpoint?
   **Answer:** Persisted progress/state for recovery.

12. **Question:** What is exactly-once scope?
   **Answer:** Atomicity within explicitly coordinated source/framework/sink boundary.

13. **Question:** What is at-least-once?
   **Answer:** May replay records, requiring duplicate-safe effects.

14. **Question:** What is shuffle?
   **Answer:** Redistribution of data across workers, often expensive.

15. **Question:** What is data skew?
   **Answer:** Uneven key/partition workload distribution.

16. **Question:** What is ETL?
   **Answer:** Extract, transform, load.

17. **Question:** What is ELT?
   **Answer:** Extract, load, transform in destination.

18. **Question:** What is schema evolution?
   **Answer:** Controlled change in record structure across producer/consumer versions.

19. **Question:** What is data contract?
   **Answer:** Expectation for schema, semantics, quality and ownership.

20. **Question:** Why stable event IDs?
   **Answer:** Support deduplication/replay identity.

21. **Question:** What is state TTL?
   **Answer:** Retention duration for keyed/windowed streaming state.

22. **Question:** How monitor freshness?
   **Answer:** Track source-to-output lag and expected completeness.

23. **Question:** Why backfill throttling?
   **Answer:** Protect production sinks and capacity while reprocessing history.

24. **Question:** What is lakehouse?
   **Answer:** Data architecture combining data lake storage with warehouse-style management/queries.

25. **Question:** What does toy window lab prove?
   **Answer:** Local arithmetic only, not distributed checkpointing or exactly-once.
