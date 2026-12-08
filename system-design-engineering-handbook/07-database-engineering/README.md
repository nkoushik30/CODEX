# Database design, transactions and internals

Relational tables represent facts under keys and constraints. Normalization reduces redundant updates, while deliberate denormalization serves known query shapes at the cost of maintenance. A B-tree supports equality and ordered range lookups. Composite index order matters for predicates and sorting. Evaluate selectivity and observe planner decisions with representative parameters and table statistics. For `orders(customer_id, created_at DESC)`, a combined index can avoid a sort for a customer's recent rows. An index adds write, storage and cache cost. `EXPLAIN ANALYZE` actually executes the statement, so use a safe environment and understand its effects.

A transaction groups operations at a consistency boundary. PostgreSQL MVCC gives database snapshots under the chosen isolation level. Its default Read Committed can observe newer committed data on a later statement. Concurrent updates can still violate an aggregate constraint when all writers update different rows. Use declarative constraints for simple invariants and a deliberately chosen serialized or locked boundary for wider ones. Higher isolation can abort transactions, which needs a bounded retry of the whole transaction. Replicas can serve stale reads, and sharding adds cross-shard query and transaction costs.

## Interview and revision

Explain why an index cannot repair a data integrity invariant and why an apparently isolated read can still be stale relative to the writer.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [PostgreSQL 17 query plan analysis](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/perform.sgml)
