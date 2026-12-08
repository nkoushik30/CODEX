# Explain Trade-offs practical task solutions

1. **Solution:** Quantify latency/hit-rate benefit against staleness, invalidation, operations and cost; record assumptions and rollback trigger.
2. **Solution:** Keep strongly consistent authoritative balance for writes; explicitly label asynchronously updated projections.
3. **Solution:** Score deployment/team boundary benefits against network failure, data ownership, observability and on-call load.
4. **Solution:** State failure modes, quorum/write behavior and acceptable loss; don’t collapse these into one percentage.
5. **Solution:** Use sync for bounded immediate result; async for long work with accepted pending state, retries and idempotency.
6. **Solution:** Map access patterns, transactions, query flexibility, scaling, operational expertise and migration path.
7. **Solution:** Explain why it misses a requirement and the evidence that could make it viable later.
8. **Solution:** List workload, geography, team capability and dependency assumptions with sensitivity ranges.
9. **Solution:** Convert preferences to measurable requirements and expose where constraints conflict.
10. **Solution:** Include context, decision, alternatives, consequences, owners, confidence and revisit conditions.
11. **Solution:** Use p50/p95/p99, throughput and cost per useful operation under same workload.
12. **Solution:** Challenge unmeasured claims with a measurable experiment and an explicit pass/fail threshold.
