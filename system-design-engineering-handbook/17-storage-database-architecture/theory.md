# Storage and Database Architecture

Choose storage from access patterns, invariants and operational requirements rather than product fashion. Define source of truth, row/document grain, read/write volume, growth, latency, consistency, recovery, data sensitivity and owner. SQL, key-value, document, time-series, search and object stores have different guarantees and query models.

## Data design and performance

Model access/query patterns before schema and partition key. Transactions and isolation determine which anomalies are possible. Indexes speed selected reads while adding storage/write cost. Partition/shard keys must distribute load and support locality; test skew/hot keys and rebalancing. Query plans, cardinality and saturation guide tuning. Replicas may serve stale reads; route invariant-sensitive reads appropriately and monitor lag.

## Change and resilience

Use backward-compatible expand/migrate/contract schema changes with measured backfill and checkpoints. Define cache source-of-truth, invalidation, tenant scope, TTL and stampede behavior. Set backups, point-in-time restore, encryption/key recovery, immutable copies and tested RTO/RPO. Multi-region design names write authority, replication/conflict behavior, partition trade-offs, fencing and failback.

## Security and lifecycle

Classify/minimize data, restrict service/admin roles, audit access, encrypt, and propagate retention/deletion policy through replicas, indexes, caches and backups. Monitor transaction success, latency, saturation, storage growth, replication lag, backup status and restore evidence.

## References

- [AWS Database Blog](https://aws.amazon.com/blogs/database/)
- [PostgreSQL documentation](https://www.postgresql.org/docs/current/)
- [DynamoDB best practices](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/best-practices.html)
- [Designing Data-Intensive Applications](https://dataintensive.net/)
