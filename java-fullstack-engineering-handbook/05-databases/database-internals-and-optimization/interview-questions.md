# Database internals interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a B-tree? | Balanced ordered index structure. | Equating index lookup with constant time. | Page? |
| 2 | What is a database page? | Storage/buffer unit for records/index entries. | Row equals page. | I/O? |
| 3 | Why can table scan beat index? | Broad selectivity/local sequential access. | Always force index. | Measure? |
| 4 | What is selectivity? | Fraction/uniqueness filtering effect of predicate. | Ignoring distribution. | Stats? |
| 5 | What does WAL do? | Records changes for recovery before data-page persistence. | Same across engines. | Commit durability? |
| 6 | What is MVCC? | Versioned rows/snapshots for concurrent transaction semantics. | Free storage. | Vacuum? |
| 7 | Why are long transactions harmful? | Retain snapshots/locks and delay cleanup. | Only hold app connection. | Observe? |
| 8 | What is a lock vs latch? | Transaction-level logical coordination vs short internal structure synchronization (engine terminology varies). | Universal definitions. | Contention? |
| 9 | What is deadlock? | Cyclic lock wait; engine may abort victim. | Retry only last statement. | Whole txn? |
| 10 | What does EXPLAIN ANALYZE show? | Actual execution plus plan in engines supporting it. | Running safely on writes without care. | Buffers? |
| 11 | Estimated vs actual rows? | Optimizer prediction vs observed cardinality. | Treating estimate exact. | Stats? |
| 12 | What is buffer cache? | Memory holding data/index pages. | Application cache. | Miss? |
| 13 | Why too many DB connections hurt? | More concurrent contention/resource use can lower throughput. | Pool bigger is better. | Queue? |
| 14 | What is write amplification from index? | Each change maintains additional index pages/log. | Free reads. | Drop unused? |
| 15 | What is parameter-sensitive plan? | Plan quality varies by bound value distribution. | One plan always best. | Test binds? |
| 16 | What does conditional update provide? | Atomic predicate and mutation boundary. | Read then write. | Rowcount? |
| 17 | Why keep transaction short? | Reduce locks, snapshots and rollback work. | Remote RPC inside. | Outbox? |
| 18 | What does partitioning cost? | Routing/rebalancing and cross-partition operations. | Free scale. | Key choice? |
| 19 | Why replicas don't replace indexes? | Replication distributes reads/copies but query work remains. | Hide slow scan. | Lag? |
| 20 | What is a spill? | Operation exceeds memory and uses temp storage. | CPU only. | EXPLAIN? |
| 21 | Why parameter selectivity matters? | Rows returned drive access/join plan cost. | Testing only one value. | Distribution? |
| 22 | What is vacuum/cleanup purpose? | Reclaim/reuse obsolete versions and maintain stats/space per engine. | Same implementation everywhere. | Old snapshot? |
| 23 | How prevent remote duplicate in DB retry? | Idempotent operation key/outbox/reconciliation. | Retry side effects blindly. | Transaction boundary? |
| 24 | What does SQLite plan test show? | Named index selected for tiny fixture. | Production performance. | Target engine? |
| 25 | What does database tuning require? | Representative plans, workload, metrics and safe experiments. | Guess index flags. | Rollback? |
