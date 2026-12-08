# Relational database practical answers

1. Customer ID and order ID are stable candidate keys; order references customer foreign key.
2. Separate address entity/rows if multi-valued; state which key determines each attribute and preserve lossless join.
3. Enforce integrity at database boundary, including nullability and legal domains.
4. Repeated fact requires multiple updates; partial updates create inconsistent rows.
5. Transaction rolls back prior write when constraint failure aborts transaction under the engine contract.
6. Serializable aims for serial-equivalent execution but may block/abort; read committed allows more interleavings. Verify actual engine semantics.
7. `UPDATE inventory SET stock=stock-? WHERE id=? AND stock>=?` and inspect affected-row count within transaction.
8. Index `(customer_id,status)` matches equality lookup; inspect realistic plan and statistics.
9. Extra storage, write amplification, maintenance and build time versus read benefit.
10. NULL means unknown/not supplied under SQL three-valued logic; distinguish from empty/zero and model semantics explicitly.
11. Expand schema, deploy tolerant readers/writers, backfill, switch, then contract after old versions leave.
12. SQLite validates its own fixture only; repeat migration, constraint, isolation and plan tests on target engines/versions.
