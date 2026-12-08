# MongoDB interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is BSON? | Binary-encoded document representation with typed values. | Plain JSON equivalence. | Size? |
| 2 | When embed documents? | Bounded related data read/updated with parent. | Embed unbounded history. | Atomicity? |
| 3 | When reference? | Shared/high-cardinality independently managed entity. | Join cost ignored. | `$lookup`? |
| 4 | What is document atomicity? | Single-document write atomicity. | Multi-document assumed. | Transaction? |
| 5 | What is a replica set? | Replicated group with primary election/failover. | Backup substitute. | RPO? |
| 6 | What is write concern? | Acknowledgment durability/replication requirement. | Write always persisted same way. | Majority? |
| 7 | What is read concern? | Visibility/consistency guarantee for reads. | Read preference equivalent. | Causal? |
| 8 | What are retryable writes? | Driver/server-defined retry support for eligible operations. | End-to-end business exactly once. | Idempotency key? |
| 9 | Why compound index order matters? | Prefix determines supported query/sort. | Add every field indiscriminately. | Explain? |
| 10 | What is TTL index? | Asynchronous expiry cleanup by date. | Exact timer. | Use case? |
| 11 | What is schema validation? | Server-side document shape/type/constraint rule. | App validation only. | Migration? |
| 12 | What is shard key? | Key determining distribution/routing. | Ignore cardinality/skew. | Hot key? |
| 13 | What is `$lookup` risk? | Join fanout/expense and tenant isolation errors. | Assume relational optimizer. | Cardinality? |
| 14 | What is a hot shard? | Uneven operation load on one partition. | Add shard without key change. | Measure? |
| 15 | What is transaction cost? | Coordination/latency/abort and topology requirements. | Use for every write. | Single doc? |
| 16 | Why are unbounded arrays risky? | Document growth/size and update cost. | Infinite embedded history. | Archive? |
| 17 | What is aggregation pipeline? | Staged document transformation/grouping. | Ignore spill/memory. | Explain? |
| 18 | Why test exact server version? | Planner/feature/transaction behavior evolves. | Docs latest only. | CI? |
| 19 | How handle duplicate key error? | Database unique index and stable application mapping. | Pre-check race. | Tenant index? |
| 20 | What is ambiguous write outcome? | Client loses response after possible commit. | Assume abort. | Reconcile? |
| 21 | Why is replication not backup? | Logical deletion/corruption may replicate. | Recovery copy. | Restore drill? |
| 22 | What does shard key design trade? | Distribution, query targeting, uniqueness and migration. | Hash everything. | Multi-tenant? |
| 23 | How bound embedded activity? | Recent bounded window plus external history collection. | Grow forever. | Retention? |
| 24 | What does local fixture validate? | Application-side product document field/range contract. | MongoDB server behavior. | Next test? |
| 25 | What proves database readiness? | Versioned server tests, topology/failover/restore/load evidence. | Schema unit test. | Operations? |
