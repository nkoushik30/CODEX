# Apache Kafka

Kafka is a distributed event log organized into topics and partitions. Records within a partition have an ordered offset; ordering across partitions is not guaranteed. Partition count, key choice, replication, retention and consumer-group assignment shape throughput and behavior.

## Producers and durability

A key selects a partition under the configured partitioner and preserves per-key order while routed to one partition. Idempotent producer settings reduce duplicate log entries from retry under supported conditions. `acks`, replication factor and minimum in-sync replicas define acknowledgment/durability tradeoffs. Producer acknowledgment is not the same as a downstream database transaction.

## Consumers and offsets

A consumer group shares partitions among members; one partition is assigned to one group member at a time. More consumers than partitions do not add parallelism. Offsets track progress. Committing before processing can lose work; committing after processing can redeliver after crash. Consumers need idempotent effects or a carefully bounded transaction pattern. Rebalances pause/reassign work and require clean shutdown/commit discipline.

## Retention and operations

Retention by time/size is distinct from compaction, which keeps latest values per key under policy. Monitor partition/replica health, ISR, under-replicated partitions, consumer lag, rebalance rate, request latency and disk. Schema compatibility and event evolution are application responsibilities. References: [Kafka documentation](https://kafka.apache.org/documentation/), [Kafka delivery semantics](https://kafka.apache.org/documentation/#semantics), [Kafka design](https://kafka.apache.org/documentation/#design), [Confluent consumer offsets](https://docs.confluent.io/platform/current/clients/consumer.html).

The lab demonstrates a deterministic partition assignment helper and local offset commit ordering. It is not Kafka and models no broker, replication, group rebalance or transaction.
