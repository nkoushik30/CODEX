# MongoDB assessment key

1. Typed binary document representation.
2. Bounded line items read/updated with parent aggregate.
3. Shared profile independently reused and updated.
4. Cardinality/size/retention policy.
5. Single document update atomicity.
6. Replication and primary failover.
7. Write acknowledgment durability versus read visibility level.
8. No; only scoped driver/server eligible retries.
9. Prefix impacts query/sort support.
10. Asynchronous cleanup, not exact deadline.
11. Protects all writers at server boundary.
12. Data distribution and query routing.
13. Skew or hot shard key.
14. Fanout/result multiplication and expensive join.
15. When invariant spans documents and single-document model cannot meet it, accepting cost.
16. More contention/abort/latency/resources.
17. Unique compound index including tenant identifier.
18. Durable idempotency result/lookup and safe replay.
19. Delete/corruption can replicate.
20. Recovery point, elapsed recovery, integrity and application readiness.
21. Subsequent read observes own committed write under chosen policy.
22. Explain actual plan with representative params/data.
23. Increasing document/index write size, limits and update costs.
24. Required fields, types, nonnegative price and bounded tags.
25. BSON, server validator, indexes, concerns, transaction, failover, planner, topology.
26. Features/behavior and driver compatibility change by release.
27. Simultaneous insert and verify unique constraint one winner.
28. Match tenant ID in join predicate and test cross-tenant fixture.
29. Key skew, throughput, routing, cross-shard cost, reshard/failover.
30. Passing contract plus exact-version topology/fault/load/restore evidence. Local Python validation is not MongoDB readiness.
