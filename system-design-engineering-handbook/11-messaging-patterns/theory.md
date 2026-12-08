# Messaging Patterns

Messaging patterns define how producers, brokers and consumers coordinate work and events. Select based on consistency, ordering, fanout, replay, latency and operational ownership.

## Core patterns

Competing consumers distribute queue work for parallel processing; message grouping may preserve per-key order. Publish/subscribe fans events to independent subscribers. Request/reply uses a correlation id and bounded reply deadline but often couples caller to response latency. Outbox/inbox handles database-to-broker and duplicate-consumer boundaries. Event sourcing stores state changes as an append-only event log and requires schema evolution, replay safety and projection management; it is not simply “use a broker.”

## Retry and dead-letter patterns

Retry transient failures with bounded exponential backoff and jitter; classify permanent failures and avoid retrying malformed payloads forever. Dead-letter queues need retention, alerting, redrive controls and idempotent replay. Circuit breakers and retry budgets prevent amplification. Delayed retries can affect ordering and throughput; keep original sequence/id and make consumers idempotent. Poison messages should be inspectable without exposing secrets.

## Operational design

Monitor queue/partition lag, oldest age, redelivery, publish confirms, consumer concurrency, DLQ growth and schema rejection. Backpressure upstream when downstream capacity is exceeded. Ensure replay cannot duplicate side effects and that trace/correlation context crosses async boundaries. References: [Transactional Outbox](https://microservices.io/patterns/data/transactional-outbox.html), [AWS retry with backoff](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/retry-backoff.html), [Kafka design](https://kafka.apache.org/documentation/#design), [RabbitMQ dead lettering](https://www.rabbitmq.com/docs/dlx).

The lab computes bounded retry delays with deterministic jitter input. It does not implement broker redelivery, queue ordering or DLQ persistence.
