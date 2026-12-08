# Advanced Architectural Patterns assessment answer key

1. **Expected answer:** Separate command and query models/paths.
2. **Expected answer:** Persist domain events as canonical change history.
3. **Expected answer:** Commit business state and event intent atomically.
4. **Expected answer:** Sequence of local commits with recovery/compensation.
5. **Expected answer:** Partition system into isolated deployment units limiting fault blast radius.
6. **Expected answer:** Distributing data across partitions by key.
7. **Expected answer:** Uneven key/load concentration on a shard or cell.
8. **Expected answer:** Application reads cache then source and populates cache on miss.
9. **Expected answer:** Writes update cache and backing store through coordinated path.
10. **Expected answer:** Bound/shape incoming work before resource saturation.
11. **Expected answer:** Signal or mechanism limiting upstream work to downstream capacity.
12. **Expected answer:** Reject work to protect critical capacity.
13. **Expected answer:** Precomputed query-oriented projection.
14. **Expected answer:** Delay for derived view to reflect committed source changes.
15. **Expected answer:** Incremental migration by routing bounded functions to replacement.
16. **Expected answer:** Concurrent independent regional writes require deterministic or business resolution.
17. **Expected answer:** Monotonic ownership token preventing stale actor writes.
18. **Expected answer:** May repeat external effects or encounter old schemas.
19. **Expected answer:** Include dimensions such as tenant/auth that affect result validity.
20. **Expected answer:** Data movement, ownership cutover, consistency and cross-shard requests.
21. **Expected answer:** Context, decision, alternatives, consequences and revisit trigger.
22. **Expected answer:** When a defined force/invariant justifies added complexity.
23. **Expected answer:** Repeated operation yields one intended business effect.
24. **Expected answer:** Pattern failures often create partial state requiring replay/reconciliation.
25. **Expected answer:** Combined behaviors can create new consistency, retry or recovery risks.
26. **Expected answer:** Show materially different command/query needs and define projection lag/rebuild.
27. **Expected answer:** Specify append correction event, privacy/retention handling, version migration and replay-safe side effects.
28. **Expected answer:** Partition by routing key/tenant and account for shared dependencies, skew and cell failure isolation.
29. **Expected answer:** Define online movement, dual ownership cutover, backfill and consistency verification.
30. **Expected answer:** Specify cache key, TTL, invalidation, stale response and privacy boundary.
