# Design Data Models assessment answer key

1. **Expected answer:** Organizing relational data to reduce redundancy/update anomalies.
2. **Expected answer:** Duplicating/combining data for read performance with consistency cost.
3. **Expected answer:** Unique identifier for row/entity in a table/model.
4. **Expected answer:** Index over multiple ordered fields.
5. **Expected answer:** Each mutation must maintain index storage/structure.
6. **Expected answer:** Attribute determining data distribution across partitions.
7. **Expected answer:** Partition receiving disproportionate traffic/storage.
8. **Expected answer:** Storing related fields/documents together in one aggregate.
9. **Expected answer:** When related entity is large, independently updated/shared or queried separately.
10. **Expected answer:** Compatible schema transition before removing old representation.
11. **Expected answer:** Marking logical deletion while retaining data per policy.
12. **Expected answer:** Owner responsible for canonical state updates.
13. **Expected answer:** Query-optimized projection derived from authoritative data/events.
14. **Expected answer:** Comparing/reparing divergent copies or migration results.
15. **Expected answer:** Preventing cross-customer data access and interference.
16. **Expected answer:** Rules ensuring relationships reference valid records.
17. **Expected answer:** Automatic expiration after configured duration.
18. **Expected answer:** Physical design and indexes depend on query shape.
19. **Expected answer:** Store-enforced rule preventing duplicate key/value scope.
20. **Expected answer:** Durable mapping from request key to operation result.
21. **Expected answer:** Rules for creation, retention, update, deletion and archival.
22. **Expected answer:** Recorded history of changes/actors for traceability.
23. **Expected answer:** Determines usable prefix/range query patterns.
24. **Expected answer:** Controlled changes to stored representation and consumers.
25. **Expected answer:** Production database performance or concurrency correctness.
26. **Expected answer:** Choose aggregate/key, item snapshot/pricing invariant and query indexes.
27. **Expected answer:** Identify update anomalies versus read path and consistency/duplication cost.
28. **Expected answer:** Order columns by equality/range/sort query and validate with actual plan.
29. **Expected answer:** Estimate cardinality/skew, access patterns, ordering and reshard path.
30. **Expected answer:** Enforce key constraint and transactionally store operation outcome.
