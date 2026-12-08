# Data Processing Systems assessment answer key

1. **Expected answer:** Processing a bounded set of records in a job.
2. **Expected answer:** Continuous processing of unbounded events with state/time semantics.
3. **Expected answer:** Time an event occurred at source.
4. **Expected answer:** Time system processes event.
5. **Expected answer:** Progress estimate for event-time completeness.
6. **Expected answer:** Event arriving after expected watermark/window boundary.
7. **Expected answer:** Fixed-size non-overlapping time interval.
8. **Expected answer:** Overlapping intervals advanced at configured step.
9. **Expected answer:** Window grouped by activity gaps.
10. **Expected answer:** Mechanism limiting upstream processing to downstream capacity.
11. **Expected answer:** Persisted progress/state for recovery.
12. **Expected answer:** Atomicity within explicitly coordinated source/framework/sink boundary.
13. **Expected answer:** May replay records, requiring duplicate-safe effects.
14. **Expected answer:** Redistribution of data across workers, often expensive.
15. **Expected answer:** Uneven key/partition workload distribution.
16. **Expected answer:** Extract, transform, load.
17. **Expected answer:** Extract, load, transform in destination.
18. **Expected answer:** Controlled change in record structure across producer/consumer versions.
19. **Expected answer:** Expectation for schema, semantics, quality and ownership.
20. **Expected answer:** Support deduplication/replay identity.
21. **Expected answer:** Retention duration for keyed/windowed streaming state.
22. **Expected answer:** Track source-to-output lag and expected completeness.
23. **Expected answer:** Protect production sinks and capacity while reprocessing history.
24. **Expected answer:** Data architecture combining data lake storage with warehouse-style management/queries.
25. **Expected answer:** Local arithmetic only, not distributed checkpointing or exactly-once.
26. **Expected answer:** Compare freshness, event volume, ordering/state, replay and cost.
27. **Expected answer:** Define window type, timestamp source, watermark, late update/drop/side-output semantics.
28. **Expected answer:** Use deterministic event key/dedup state with retention aligned to retry/replay window.
29. **Expected answer:** Estimate key cardinality, window retention, value size, TTL and checkpoint overhead.
30. **Expected answer:** Measure partition key distribution, hot keys and shuffle; redesign only where order allows.
