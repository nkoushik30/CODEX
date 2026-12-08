# Communication architectures

Communication style determines how components discover work, wait for results, handle failure and evolve contracts. Synchronous request/response is direct and easy to reason about but couples caller latency and availability to dependencies. Asynchronous messaging separates producer and consumer timing and absorbs bursts, but adds broker operations, queue lag, redelivery and eventual consistency. This chapter compares RPC, REST-like resource APIs, event messaging and queues, with reliability, ordering, schema and operational concerns.

## Request/response and RPC

A synchronous call gives the caller a response or error within a deadline. Use it when the caller needs an immediate decision, while bounding fan-out and propagating caller deadlines. REST organizes resource representations and uniform HTTP semantics; RPC exposes operations and may use HTTP/2 or another transport. gRPC commonly uses Protocol Buffers and generated clients, supports streaming and deadlines, and needs explicit compatibility policy. Neither REST nor RPC guarantees the remote operation completed merely because a transport response arrived.

Synchronous dependency chains multiply latency and create correlated failure. If one request calls three services in parallel, its tail depends on the slowest; retries can amplify overload. Use bulkheads, concurrency limits, circuit breaking, deadlines and carefully classified errors. Avoid holding database transactions open across remote calls. Define whether partial results are meaningful and include degraded-state signals.

## Queues, commands and events

A queue carries work to a consumer and can decouple load, but backlog is retained latency and resource consumption. A command asks a particular owner to perform work; an event records a fact that has happened and may have many consumers. Do not publish an event claiming a transaction committed before the durable transaction. The transactional outbox writes business state and an event row in one database transaction; a relay publishes it later. Consumers use an inbox or unique message ID to make repeated delivery idempotent.

At-most-once delivery may lose work; at-least-once delivery may repeat it. “Exactly once” usually refers to a limited broker or transaction scope and does not guarantee a side effect in an external database or API happens once end to end. Design idempotent handlers, deduplication retention, acknowledgement timing, poison-message handling, bounded retries and dead-letter repair. Acknowledge after durable processing; acknowledge-before-commit can lose work on crash, while commit-before-ack can cause redelivery.

Ordering is scoped: partition or ordering key can preserve order within a partition, while global order limits concurrency. Retries and multiple consumers can alter observed order. Select partition keys to balance hot-key pressure with aggregate ordering requirements. Queue visibility leases and consumer heartbeats reduce simultaneous work but do not replace idempotency.

## Contracts and operations

Version messages additively where possible: consumers should tolerate unknown optional fields; producers should not silently change meaning or units. Schema registries can enforce compatibility modes, but compatibility still depends on defaults, enum evolution, validation and deployed producer/consumer versions. Include message ID, correlation/trace ID, schema version, occurred-at time, aggregate key and causation metadata where needed. Avoid placing secrets or excessive personal data in long-lived queues.

Measure publish failures, queue depth and age, oldest message, delivery attempts, processing latency, redrive rates and consumer saturation. A growing queue signals throughput or downstream pressure even if publish succeeds. Plan replay controls and poison-message isolation. The [SQLite fixture](lab/README.md) validates atomic business-row/outbox writes, consumer inbox deduplication, transaction rollback and a redelivery window after effect commit but before publisher acknowledgement. It models durability only within one local SQLite database; it does not implement broker delivery, concurrent multi-host claims, distributed transactions, cross-region ordering or exactly-once side effects across external systems. [RabbitMQ reliability guide](https://www.rabbitmq.com/docs/reliability), [Apache Kafka design](https://kafka.apache.org/documentation/#design), [gRPC deadlines](https://grpc.io/docs/guides/deadlines/), [CloudEvents specification](https://cloudevents.io/).
