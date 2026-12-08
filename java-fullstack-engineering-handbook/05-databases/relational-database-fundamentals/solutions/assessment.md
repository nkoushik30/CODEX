# Relational database assessment key

1. Structured relation, row/tuple, named column/attribute.
2. Unique non-null row key; reference to another table key.
3. Disallows duplicate values under engine rules.
4. Row-level predicate.
5. X values determine Y values.
6. Insert/update/delete anomalies from duplicated dependencies.
7. Normalization consistency; denormalization read efficiency with sync cost.
8. Atomicity, consistency, isolation, durability.
9. Reads see committed state under engine semantics, with concurrent changes possible between statements.
10. Competing stale read-modify-write overwrites update.
11. Predicate query sees newly matching rows on repeat.
12. Result equivalent to serial transaction order.
13. Detect conflicts that cannot safely serialize; caller may retry whole transaction.
14. Conditional update/constraint in one transaction and inspect affected row count.
15. Ordered key lookup/ranges and sort access.
16. Prefix/order controls which predicates and sort can use it.
17. Planned operations and access strategy.
18. Estimates may differ; measure data, buffers, actual rows and latency.
19. Unknown/missing with three-valued logic; use IS NULL.
20. Race between precheck and insert; DB constraint arbitrates.
21. Add compatible schema, migrate/backfill, switch app, then remove old path.
22. Remote call may commit even if local transaction rolls back/retries.
23. Durable idempotency key/result lookup and safe replay.
24. Page using stable last-seen key rather than large offset.
25. Additional structures consume storage and maintenance per mutation.
26. Selected SQLite constraints, lookup and rollback.
27. Engine-specific isolation, concurrent race, constraints, migration, plan and failure recovery.
28. Historical order snapshot preserves state then; customer row stores current profile.
29. Enforces invariant for all writers at durable shared boundary.
30. SQLite unit evidence plus production-engine integration/load/failure tests. The fixture does not validate engine-specific production behavior.
