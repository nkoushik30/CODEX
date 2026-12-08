# Relational database interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is a relation? | Set-like structured collection of tuples/attributes. | Assuming SQL NULL behaves as ordinary value. | Three-valued logic? |
| 2 | What is a primary key? | Non-null unique row identity constraint. | Mutable business label. | Surrogate? |
| 3 | What is a foreign key? | Referential integrity relation to another key. | App-only check. | Delete behavior? |
| 4 | What is normalization? | Organize relations to reduce dependency anomalies. | Always minimize joins. | Denormalize? |
| 5 | What is a functional dependency? | X determines Y in relation. | Inferring from current sample only. | Candidate key? |
| 6 | What is 1NF? | Attributes have atomic values under chosen model. | Assuming all JSON forbidden. | Repeating group? |
| 7 | What does ACID mean? | Atomicity, consistency, isolation, durability. | Assuming one isolation level. | Durability boundary? |
| 8 | What is a lost update? | Concurrent write overwrites another based on stale value. | Treating as read-only anomaly. | Prevent? |
| 9 | What is a phantom? | Repeated predicate query sees changed matching rows. | Same as non-repeatable row. | Isolation? |
| 10 | What is serializable isolation? | Outcome equivalent to some serial ordering. | No abort/cost. | Retry? |
| 11 | What is a B-tree index good for? | Equality/range/order access patterns. | Every query. | Composite order? |
| 12 | Composite leading-column rule? | Prefix often matters for lookup paths. | Ignoring actual optimizer. | EXPLAIN? |
| 13 | What is a query plan? | Optimizer execution strategy estimate/choice. | Guarantee of actual runtime. | Runtime stats? |
| 14 | What is a unique constraint? | Prevent duplicate key values under engine semantics. | App precheck race. | Null behavior? |
| 15 | Why use CHECK? | Enforce row predicate at durable boundary. | UI-only validation. | Cross-row rule? |
| 16 | What is denormalization cost? | Duplicated facts require consistency updates/storage. | Read speed free. | Snapshot semantics? |
| 17 | How enforce stock decrement? | Conditional update/constraint transaction; check affected count. | Read then write unguarded. | Isolation? |
| 18 | What does NULL mean? | Missing/unknown value with three-valued logic. | Equals comparisons. | `IS NULL`? |
| 19 | What is migration expand-contract? | Backward-compatible staged schema/application transition. | One deploy requiring all versions. | Backfill? |
| 20 | Why can transaction retry duplicate external effect? | DB rollback cannot undo remote API call. | Retry whole method blindly. | Outbox? |
| 21 | What does SQLite test prove? | SQLite fixture constraints and rollback behavior. | PostgreSQL equivalence. | Target engine? |
| 22 | What does EXPLAIN not prove? | Runtime under production data/load by itself. | Trusting estimates alone. | Buffers? |
| 23 | Why indexes slow writes? | Maintain additional structures and logs. | Index free lookup. | Remove unused? |
| 24 | What is keyset pagination? | Continue by last key rather than offset scan. | No stable ordering. | Tie-break? |
| 25 | Why preserve transaction scope? | Keep invariant writes atomic and isolation explicit. | Remote call inside transaction. | Deadlock? |
