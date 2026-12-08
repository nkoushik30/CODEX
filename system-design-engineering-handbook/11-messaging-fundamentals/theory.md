# Messaging Fundamentals

Messaging decouples producers and consumers in time, but introduces delivery, ordering, retry, retention and operational contracts. Choose queue, pub/sub, log or request-response based on fanout, replay, ordering, latency and coupling.

## Delivery and acknowledgment

At-most-once may lose messages; at-least-once can redeliver; exactly-once claims are scoped to a broker/transaction boundary and do not automatically guarantee one external business effect. Acknowledge only after the defined processing point. Visibility timeout/lease expiry can make a slow consumer process a message twice. Consumers should be idempotent or use durable deduplication. Poison messages need bounded retry and a dead-letter/review policy.

## Ordering, durability and flow control

Ordering is usually scoped to a partition/key and reduces parallelism. Durable brokers persist according to configured replication/ack policy; broker acknowledgment is not necessarily downstream database commit. Retention and replay affect storage/cost and privacy. Backpressure, consumer lag, queue depth, publish failures and age of oldest message are operational signals. Retries need jitter/backoff and a retry budget; rapid redelivery can amplify an outage.

## Schema and operations

Version message schemas compatibly; consumers should tolerate additive fields and unknown versions deliberately. Include message id, correlation id, event time and trace context without sensitive payload. Monitor dead letters, lag, redelivery and processing latency. References: [RabbitMQ acknowledgements](https://www.rabbitmq.com/docs/confirms), [Kafka delivery semantics](https://kafka.apache.org/documentation/#semantics), [AWS SQS visibility timeout](https://docs.aws.amazon.com/AWSSimpleQueueService/latest/SQSDeveloperGuide/sqs-visibility-timeout.html), [CloudEvents spec](https://cloudevents.io/).

The lab models an in-memory at-least-once queue: delivery is retained until acknowledgment and can be redelivered. It does not persist across process failure or implement broker ordering/replication.
