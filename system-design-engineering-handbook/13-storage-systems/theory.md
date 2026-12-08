# Storage Systems

Storage selection is an access-pattern, durability, consistency and operations decision. Distinguish interface (object/block/file/database), failure domain, replication, durability, availability and backup. Replication can preserve availability while also replicating deletion/corruption; backups and point-in-time recovery are separate protections.

## Storage models

Block storage exposes addressable blocks to a host filesystem/database and needs attachment, filesystem, snapshots and consistency management. File storage provides hierarchical names and shared filesystem operations with locking/metadata semantics. Object storage offers key/metadata/value operations, scalable namespace and lifecycle but no ordinary mutable file/directory semantics. Relational systems enforce structured schemas/transactions and query flexibility; key-value/wide-column/document stores trade query patterns and consistency differently. Log-structured storage writes append/segments and compacts; LSM trees trade write throughput for read/compaction amplification. B-trees support ordered lookup and update patterns with page writes.

## Capacity and reliability

Estimate raw and usable capacity: logical data, replication/erasure overhead, metadata, indexes, compaction/headroom, snapshots, retention and growth. Model IOPS, throughput, latency distribution, queue depth, concurrency, object size, hot-key skew and network transfer. Define durability/availability target, write acknowledgment, consistency, failure domains, repair behavior and recovery time. Encryption, access control, lifecycle, versioning, retention/legal hold and deletion semantics matter.

## Operations and tradeoffs

Monitor capacity trend, latency, errors, queue/compaction backlog, repair/rebuild time, stale replicas, restore tests and cost. Hot/cold tiers reduce expense but change retrieval latency and restore behavior. Cross-region copies, snapshots and replication need lifecycle and access controls. Test failure, restore, corruption, throttling and rebalancing. Choose the storage primitive that aligns with workload; don't force file operations onto object APIs or assume replica equals backup.

## References

- [AWS storage services](https://aws.amazon.com/products/storage/)
- [Google SRE storage](https://sre.google/sre-book/handling-overload/)
- [PostgreSQL storage documentation](https://www.postgresql.org/docs/current/storage.html)
