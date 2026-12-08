# SQL assessment key

1. State desired result independent of physical execution.
2. Filter rows, group/aggregate, filter groups, order results; optimizer can transform execution.
3. Matching rows versus preserve left rows without matches.
4. Multiple child rows repeat parent measures.
5. All rows versus non-null values.
6. IS NULL / IS NOT NULL.
7. TRUE/FALSE/UNKNOWN values for predicates.
8. Row filtering versus aggregated group filtering.
9. Computes across partition/frame without collapsing rows.
10. Resolve ties deterministically.
11. No; optimizer/materialization depends on engine/query.
12. Separate untrusted data from SQL grammar.
13. Map requested option through fixed allowlist.
14. Relational result is unordered absent explicit order.
15. UNKNOWN can make NOT IN filter unexpectedly.
16. Per-row follow-up query pattern.
17. Plan/access choices, not actual performance alone.
18. Continue from last-seen ordered key instead of offset.
19. Statistics/selectivity may diverge; actual plan controls observed cost.
20. Know whether invariant update matched/changed expected row.
21. Return modified data in dialects supporting it; test target engine.
22. SQL syntax injection can alter query structure.
23. Use explicit transaction with bounded work and no slow external calls.
24. Isolation, planner, type, locking and SQL syntax differences.
25. Compare parent IDs/counts before/after join and aggregate at correct grain.
26. Parameterized left join aggregate, window ranking and NULL predicate in SQLite.
27. Other dialect semantics, query plans, indexes at scale, concurrency and latency.
28. Compare query count, round trips, total latency, result correctness and plan under load.
29. Unique ordering columns included in cursor.
30. Passing fixture plus target-engine integration and representative EXPLAIN/runtime evidence. SQLite results alone do not validate production SQL.
