# Data Distribution

Data distribution maps records and requests across storage or compute nodes. A good strategy balances load, preserves the needed ordering/locality, bounds movement during membership changes and supports recovery. Partitioning is not the same as replication: partitions divide keyspace, replicas copy partitions.

## Partitioning strategies

Range partitioning preserves order and supports range scans but can create hot ranges when keys/time are skewed. Hash partitioning spreads keys but weakens range locality; modulo hashing remaps many keys when node count changes. Consistent hashing places nodes and keys on a ring; virtual nodes smooth imbalance but add metadata and migration complexity. Rendezvous hashing selects the highest-scoring node per key and can minimize reassignment when membership changes.

## Key choice and operations

Choose partition keys from access patterns and transaction boundaries. Avoid monotonically increasing keys on one range, low-cardinality keys and single hot tenants. Monitor per-partition bytes, QPS, latency, queue depth and skew. Splitting/rebalancing moves state and requires routing/version coordination. Cross-partition joins and transactions cost more; locality is a tradeoff, not a universal optimization.

## Safety and migration

During resharding, define ownership epochs, dual-read/write behavior, copy verification and rollback. Ensure writes during copy are captured and deletes are not resurrected. Replication/backup strategy applies per partition. References: [Dynamo paper](https://www.allthingsdistributed.com/files/amazon-dynamo-sosp2007.pdf), [Cassandra partitioning](https://cassandra.apache.org/doc/latest/cassandra/architecture/dynamo.html), [Redis Cluster specification](https://redis.io/docs/latest/operate/oss_and_stack/reference/cluster-spec/), [Google Spanner paper](https://research.google/pubs/spanner-googles-globally-distributed-database/).

The fixture uses rendezvous hashing over a supplied node list and stable BLAKE2 scores. It demonstrates deterministic assignment and membership behavior only; it does not migrate or store records.
