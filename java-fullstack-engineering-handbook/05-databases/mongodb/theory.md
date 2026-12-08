# MongoDB for Java application engineers

MongoDB stores BSON documents in collections and supports flexible document shapes, indexes, aggregation, replication and sharding. Flexible schema shifts validation and evolution responsibilities; it does not remove data modeling. Choose embedding or references based on access patterns, update atomicity, cardinality, document growth and duplication policy. The fixture validates a small document contract in Python; it does not connect to MongoDB or validate server behavior.

## Document modeling and atomicity

Embedding related data can serve one read efficiently and allow atomic updates within a document, but unbounded arrays and duplicated mutable facts can grow or diverge. References normalize shared/high-cardinality entities but add round trips or `$lookup` work. MongoDB atomicity is document-scoped for single-document writes; multi-document transactions exist with topology/operational costs. Model around bounded aggregates and common reads, not relational table shapes alone.

## Indexes and aggregation

Indexes accelerate supported query patterns with memory/storage/write costs. Compound index order matters. Unique, partial, sparse and TTL indexes have different semantics; test null/missing behavior. Query plans and explain output vary by server version. Aggregation pipelines can transform/group data, but memory, disk spill and stage ordering affect cost. Validate `$lookup` cardinality and tenant filters.

## Consistency, replication and sharding

Replica sets provide failover and configurable read/write concerns; stale reads and ambiguous write outcomes need policy. Retryable writes have defined constraints but are not blanket exactly-once business operations. Transactions depend on replica-set/sharded topology and can add latency. Sharding requires shard-key distribution and routing analysis; hot keys, resharding and cross-shard transactions complicate operations. Backups and restore drills remain necessary.

The local validator checks required fields, types and bounded arrays for synthetic documents. It does not model BSON encoding, server validators, write concerns, transactions, failover, indexes or query plans. Validate on the exact supported MongoDB version and topology. [MongoDB data modeling](https://www.mongodb.com/docs/manual/data-modeling/), [Atomicity and transactions](https://www.mongodb.com/docs/manual/core/transactions/), [Index properties](https://www.mongodb.com/docs/manual/indexes/).
