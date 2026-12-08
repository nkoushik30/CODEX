# AWS messaging service selection

| Service | Use it for | Key guarantees and limits |
|---|---|---|
| SQS Standard | Decoupled work queue, competing workers | At-least-once, best-effort ordering; idempotent consumer and visibility/redrive policy required |
| SQS FIFO | Per-message-group order and deduplication window | Throughput/order scoped by group; deduplication is not end-to-end exactly-once business effect |
| SNS | Fanout notifications to SQS/Lambda/HTTP endpoints | Subscription delivery/retry policy; subscribers own idempotency |
| EventBridge | Event routing/filtering across producers/consumers | Event bus rules and targets decouple routing; retries/DLQ and schema evolution still need design |
| Step Functions | Durable orchestration of multi-step workflow | State machine retries/catches do not make side effects idempotent; use task tokens/timeouts deliberately |
| Kinesis Data Streams | Ordered per-shard event stream and replay | Ordering is per shard; partition-key skew, shard capacity and retention matter |
| Amazon MSK | Managed Kafka when Kafka APIs/ecosystem are required | Kafka partitions, consumer offsets and broker/client operations remain relevant |

## Workflow guidance

The included Spring sample uses a PostgreSQL outbox, SNS fanout, SQS Standard consumption and an inbox table. The outbox makes local order creation plus event intent atomic. Publish can duplicate after a crash between SNS confirmation and marking the row; event id and consumer uniqueness make the local effect idempotent. The consumer commits its database transaction before deleting the SQS message. If delete fails, redelivery is safe. The CloudFormation file configures queue redrive after five receives; an operator workflow must inspect and redrive DLQ events deliberately.

Use FIFO only when order is required and define a message group key (for example order id). SQS visibility timeout must exceed normal processing duration; extend it for long work. SNS-to-SQS policy should constrain source ARN. EventBridge is a routing bus, not a durable work queue substitute in every use case. Step Functions is useful when a business workflow needs visible persisted state, waits, compensation and operator recovery. Kinesis/MSK suit ordered high-throughput streams and replay; they are not interchangeable with task queues.
