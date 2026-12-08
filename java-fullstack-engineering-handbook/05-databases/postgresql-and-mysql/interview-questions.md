# PostgreSQL and MySQL interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Are PostgreSQL and MySQL interchangeable? | No; versioned syntax/semantics/operations differ. | Assuming common SQL means same behavior. | Matrix? |
| 2 | What is MVCC? | Versioned row snapshots for concurrent transaction behavior. | Same implementation. | Cleanup? |
| 3 | What is a serialization failure? | Transaction schedule cannot satisfy serializable contract and is aborted. | Retry last query only. | Whole txn? |
| 4 | What is a gap/next-key lock? | InnoDB locking range/adjacent index gaps under relevant operations/levels. | Universal lock rule. | Index path? |
| 5 | What is PostgreSQL vacuum? | Cleanup/reuse obsolete row versions and related maintenance. | Equivalent to InnoDB purge. | Long snapshot? |
| 6 | What is partial index? | Index only rows matching predicate. | Portable syntax. | MySQL option? |
| 7 | How emulate partial availability index in MySQL? | Engine-specific generated-column/index strategy where supported. | Assume identical planner. | Test? |
| 8 | Why state engine version? | Features and optimizer/locking change across releases. | Latest-doc assumption. | CI matrix? |
| 9 | Why set timezone explicitly? | Avoid session/host-dependent temporal interpretation. | Local time implicit. | UTC? |
| 10 | How test unique constraints under race? | Concurrent insert same key and verify one winner/stable conflict. | Application precheck. | Error mapping? |
| 11 | What is JDBC connection pool? | Reuse/bound DB connections for application work. | Pool unlimited. | Size? |
| 12 | Why larger pool can hurt? | More concurrent DB work increases contention. | More threads is always faster. | Wait metrics? |
| 13 | What is online index build? | Engine/version-specific process reducing blocking during index creation. | No locks or cost. | Replica impact? |
| 14 | Is replication a backup? | No; deletes/corruption may replicate. | Disaster recovery assumption. | Restore? |
| 15 | What is point-in-time recovery? | Restore backup plus logs to target moment. | Backup existence only. | RTO? |
| 16 | What is failover ambiguity? | Commit may occur while client loses connection. | Assume rollback. | Idempotency? |
| 17 | What does RPO describe? | Acceptable data-loss interval/amount. | Recovery duration. | RTO? |
| 18 | What does RTO describe? | Target recovery time. | Data-loss window. | Drill? |
| 19 | What is collation? | Text comparison/sort rules. | Same case handling. | Unique keys? |
| 20 | Why JSON storage differs? | Types, operators, index and planner behavior vary. | Portable query assumption. | Version? |
| 21 | Why not rely on SQLite for production locking? | Different engine, concurrency and storage semantics. | Same SQL fixture. | Target tests? |
| 22 | How retry deadlock safely? | Bounded full transaction replay with idempotent external boundary. | Repeat side effect. | Outbox? |
| 23 | What is expand-contract migration? | Compatible staged schema/app rollout and cleanup. | All-at-once breaking change. | Backfill? |
| 24 | What does the SQL script test? | Nothing until executed on target database. | Treating file as pass. | Evidence? |
| 25 | What is required before claiming portability? | CI contract tests across exact engine versions plus ops/failure checks. | Syntax-only compile. | Plans? |
