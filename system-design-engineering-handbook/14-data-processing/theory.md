# Data Processing Systems

Data processing transforms source records into analytical, operational or ML outputs. Choose batch, micro-batch or streaming from freshness, volume, replay, ordering, state, latency and cost. Data lineage, schema, privacy, correctness and recovery are first-class design concerns.

## Batch and streaming

Batch jobs process bounded datasets with schedule, checkpoint, partition and retry behavior. Distributed frameworks such as Spark divide work into stages/shuffles; skew and large joins dominate costs. Streaming systems process unbounded event-time data with state, windows, watermarks and late-event policy. Processing-time differs from event-time. A watermark estimates completeness; events later than threshold may be dropped, side-output or update results. State requires TTL/checkpoint/restore and capacity planning. Backpressure and lag reveal overload.

## Delivery and correctness

At-most-once may lose work, at-least-once can duplicate, and exactly-once is scoped to the framework/source/sink transaction boundary. End-to-end effects across external systems require idempotency, transactional sinks/outbox or reconciliation. Checkpoint intervals trade recovery point and overhead. Deterministic transforms, stable IDs and schema evolution enable replay. Partition keys must balance ordering and skew. Late corrections, dedup windows and out-of-order events need explicit business semantics.

## Data architecture and operations

Lake/lakehouse/warehouse designs require file format, partitioning, catalog, schema evolution, compaction, retention, access controls and deletion policy. ETL transforms before load; ELT transforms in destination, each with governance implications. Track freshness, completeness, distribution, schema, duplicates, nulls, lineage and cost. Validate data contracts at boundaries. Monitor job duration, input/output rate, shuffle, spill, state size, checkpoint age, consumer lag, retries and dead-letter. Design replay/backfill without overwhelming serving systems.

## References

- [Apache Spark Structured Streaming](https://spark.apache.org/docs/latest/structured-streaming-programming-guide.html)
- [Apache Flink event time](https://nightlies.apache.org/flink/flink-docs-stable/docs/concepts/time/)
- [Apache Kafka design](https://kafka.apache.org/documentation/#design)
