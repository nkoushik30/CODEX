# AWS Messaging practical task solutions

1. **Expected approach:** Standard for high-throughput at-least-once/best-effort order; FIFO for per-group order/dedupe scope.
2. **Expected approach:** Exceed expected processing time and extend for long work; failed ack permits redelivery.
3. **Expected approach:** Set max receive count, inspect failures, rate-limit redrive and preserve idempotency.
4. **Expected approach:** Subscribe SQS queues with source-ARN-restricted queue policy.
5. **Expected approach:** Use structured event pattern/rules and target retry/DLQ policy.
6. **Expected approach:** Model durable states, timeouts, retries/catches/compensation and idempotent tasks.
7. **Expected approach:** Partition by key for shard ordering; monitor shard throughput/lag and retention.
8. **Expected approach:** Use when Kafka APIs/ecosystem are needed; design partitioning, offsets, security and capacity.
9. **Expected approach:** Persist unique event id atomically with business state transition.
10. **Expected approach:** Assume event can republish after SNS success before outbox update; dedupe downstream.
11. **Expected approach:** Fail processing, leave message for visibility/redrive and ensure DLQ path/alerts.
12. **Expected approach:** No credentials/account/dependencies available; Spring AWS source is not compiled/cloud-run.
