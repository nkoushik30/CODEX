# SQL interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is declarative SQL? | Specify result, optimizer chooses execution. | Assuming one physical plan. | EXPLAIN? |
| 2 | Logical WHERE vs HAVING? | Row filter versus group filter. | Aggregate in WHERE. | Order? |
| 3 | INNER vs LEFT JOIN? | Matched rows versus all left plus matches. | Right filter in WHERE removes null extensions. | Test no match. |
| 4 | Why can joins multiply rows? | One-to-many cardinality combinations. | Assuming keys unique. | Pre-aggregate? |
| 5 | COUNT(*) vs COUNT(col)? | Rows versus non-NULL values. | NULL same. | COUNT distinct? |
| 6 | What is NULL logic? | Unknown state in three-valued logic. | `= NULL`. | IS NULL? |
| 7 | What does GROUP BY do? | Forms groups for aggregate output. | Selecting unrelated columns. | Determinism? |
| 8 | What does a window function preserve? | Row cardinality while computing over partition/frame. | Confusing with group aggregation. | ROW_NUMBER? |
| 9 | Why tie-break window ordering? | Deterministic rank/order. | Nonunique sort. | Key? |
| 10 | What is a CTE? | Named subquery relation for query structure. | Assuming materialization. | Optimizer? |
| 11 | Why parameterize values? | Separate data from SQL syntax, prevent injection. | String concat. | Identifier? |
| 12 | Can parameters bind column names? | Typically no; use allowlist for syntax. | User-controlled identifier. | Safe sort? |
| 13 | What does ORDER BY guarantee? | Explicit order by listed keys. | Assuming table order. | Unique cursor? |
| 14 | What is keyset pagination? | Cursor seek after last ordered key tuple. | Offset deep scan. | Consistency? |
| 15 | What can NOT IN with NULL do? | Yield UNKNOWN and filter unexpectedly. | Ignoring NULL. | NOT EXISTS? |
| 16 | What is N+1 query? | One query per item after a list query. | Ignoring round-trip cost. | Batch? |
| 17 | What does EXPLAIN show? | Planned access/operator strategy. | Actual runtime proof. | Analyze? |
| 18 | Why inspect actual rows? | Estimates/cardinality can differ from production. | Trust estimates alone. | Buffers? |
| 19 | What is RETURNING useful for? | Return affected rows/values where supported. | Assuming portability. | Dialect? |
| 20 | Why check affected-row count? | Detect missing/stale conditional update. | Assuming update succeeded. | Retry? |
| 21 | How avoid double aggregation? | Respect grain and aggregate one-to-many before joins. | Summing duplicated parent. | Fixture? |
| 22 | What is SQL injection? | Untrusted syntax changes query semantics. | Only string values. | Allowlist? |
| 23 | What is transaction? | Unit of statements under commit/rollback semantics. | DB transaction covers remote calls. | Outbox? |
| 24 | Why does dialect matter? | Syntax, NULL/order/planner/locking semantics vary. | Assuming SQLite general. | Target tests? |
| 25 | What do local SQL tests validate? | Selected SQLite joins, aggregate, window and NULL behavior. | Production plan/performance. | More evidence? |
