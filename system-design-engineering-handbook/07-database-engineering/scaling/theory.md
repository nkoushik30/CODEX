# Database Scaling

Scale databases by matching architecture to measured bottlenecks and correctness needs. First optimize schema, indexes, query shape, connection use and caching; then consider read replicas, partitioning, sharding or specialized stores. Every scale-out step adds consistency, routing, migration, failover and operational complexity.

## Vertical, read scaling and partitioning

Vertical scaling increases resources but has hardware/cost limits. Read replicas can offload stale-tolerant reads; define read-your-write paths and monitor lag. Partitioning splits a table within a database to improve manageability or prune scans; select keys aligned to access patterns and watch skew. Partitioning is not automatically horizontal scaling.

## Sharding and routing

Sharding distributes data across independent nodes. Choose a shard key that balances load while co-locating common transactions/queries. Range keys simplify range scans but can hotspot; hash keys distribute writes but make range queries harder. Routing metadata and shard map versions must be consistent. Rebalancing requires migration, dual-read/write or controlled cutover and reconciliation. Cross-shard transactions are expensive and may require sagas or redesign.

## Hot keys, resilience and operations

A hot tenant/key can overload one shard even when aggregate capacity is available. Mitigate with key salting, subshards, caching or workload isolation while preserving merge semantics. Plan backups, failover, shard loss, schema rollout and capacity. Track per-shard CPU/IO/latency/queue, key skew, replica lag, rebalance progress and error rates. The fixture maps keys deterministically to a shard count; it does not simulate distribution or rebalance. References: [AWS sharding pattern](https://docs.aws.amazon.com/prescriptive-guidance/latest/modernization-data-persistence/sharding.html), [PostgreSQL partitioning](https://www.postgresql.org/docs/current/ddl-partitioning.html), [Citus sharding concepts](https://docs.citusdata.com/en/stable/get_started/concepts.html).
