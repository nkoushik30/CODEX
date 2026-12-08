# AWS Messaging assessment answer key

1. **Expected answer:** At-least-once with best-effort ordering.
2. **Expected answer:** Ordering/parallelism scope for message group.
3. **Expected answer:** Period delivered message is hidden until ack/delete or redelivery.
4. **Expected answer:** Moves repeatedly received message to DLQ after threshold.
5. **Expected answer:** Pub/sub fanout service.
6. **Expected answer:** Event bus with rule-based routing to targets.
7. **Expected answer:** Managed state-machine workflow orchestration.
8. **Expected answer:** Sharded ordered event stream with retention/replay.
9. **Expected answer:** Managed Apache Kafka service.
10. **Expected answer:** No, scope is limited and consumer side effects need idempotency.
11. **Expected answer:** Atomic local DB state plus event intent.
12. **Expected answer:** Deduplicate event processing durably.
13. **Expected answer:** After durable processing transaction commits.
14. **Expected answer:** Subscriber gets payload without SNS envelope.
15. **Expected answer:** Prevent unintended publishers from sending to queue.
16. **Expected answer:** Maps record to shard and defines per-shard ordering.
17. **Expected answer:** Non-idempotent task duplicate side effects.
18. **Expected answer:** Number of receives used by redrive threshold.
19. **Expected answer:** Inspect, rate-limit and process idempotently.
20. **Expected answer:** Order API -> DB outbox -> SNS -> SQS -> transactional inbox/status update.
21. **Expected answer:** No, no AWS account/SDK dependencies available.
22. **Expected answer:** Duplicate outbox publish and consumer dedupe flow.
23. **Expected answer:** Least privilege for exact topic/queue actions.
24. **Expected answer:** It approximates customer processing delay better than depth alone.
25. **Expected answer:** Direct body delivery with envelope disabled.
26. **Expected answer:** Standard for high-throughput at-least-once/best-effort order; FIFO for per-group order/dedupe scope.
27. **Expected answer:** Exceed expected processing time and extend for long work; failed ack permits redelivery.
28. **Expected answer:** Set max receive count, inspect failures, rate-limit redrive and preserve idempotency.
29. **Expected answer:** Subscribe SQS queues with source-ARN-restricted queue policy.
30. **Expected answer:** Use structured event pattern/rules and target retry/DLQ policy.
