# Apache Kafka

Kafka is a replicated append-only log partitioned for parallelism. A topic is a logical stream; a partition is an ordered log with monotonically increasing offsets. Ordering is per partition, not global. A record key selects a partition (commonly by a stable hash), so choose the key around the order invariant: `account_id` preserves per-account order while allowing different accounts to proceed concurrently.

## Producers and durability

A producer batches by partition and can compress batches. Idempotent producer mode uses producer IDs and sequence numbers to suppress retry duplicates within Kafka's producer protocol. `acks=all` waits for the in-sync replica set; `min.insync.replicas` determines whether a write can proceed under replica loss. These settings trade availability for durability and must be paired with replication factor and failure-domain placement. A successful produce result means broker acceptance under configured semantics, not that a downstream database transaction committed.

## Consumer groups and offsets

Within one consumer group, each partition is assigned to one consumer at a time. Adding consumers beyond partition count does not increase parallelism. Consumers poll, process, and commit offsets. Auto-commit can advance beyond effects that were not durably recorded. For at-least-once processing, commit after idempotent durable effect; a crash between effect and commit causes redelivery. Kafka transactions can atomically publish output records and commit consumed offsets for Kafka-to-Kafka pipelines; they do not automatically include an arbitrary SQL database.

## Retention, compaction, and operations

Time/size retention removes old log segments regardless of consumption; consumers that fall behind may lose access. Compaction retains the latest value per key (and tombstones for delete propagation) but is asynchronous and does not imply a compacted view is instantly complete. Track consumer lag in records and time, under-replicated partitions, ISR changes, produce/consume errors, request latency, disk headroom, and rebalance frequency. A hot key can bottleneck one partition even when cluster-wide capacity appears idle.

## Design exercise

For order events, define key, partition count, schema evolution policy, retention, replication, `acks`, ISR floor, consumer group ownership, retry/DLQ policy, and replay behavior. State which ordering scope is required and how a poison event is isolated without silently skipping required state. Validate with a broker or clearly label local models as protocol illustrations only.

## References

- [Kafka documentation: design](https://kafka.apache.org/documentation/#design)
- [Kafka producer configs](https://kafka.apache.org/documentation/#producerconfigs)
- [Kafka consumer configs](https://kafka.apache.org/documentation/#consumerconfigs)
- [Kafka operations](https://kafka.apache.org/documentation/#operations)

