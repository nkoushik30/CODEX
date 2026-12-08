# Messaging Fundamentals practical task solutions

1. **Expected approach:** Queue distributes work among consumers; pub/sub fans events to subscribers, subject to broker semantics.
2. **Expected approach:** Make consumer idempotent or persist dedup key with side effect.
3. **Expected approach:** Ack only after defined durable processing outcome; broker ack may not mean DB commit.
4. **Expected approach:** Bound retries, classify permanent errors and route to dead-letter/manual review.
5. **Expected approach:** Partition/group by key and accept limited parallelism per ordering scope.
6. **Expected approach:** Track oldest age, offset/queue depth, processing rate and redelivery.
7. **Expected approach:** Use additive compatible fields and explicit unknown-version strategy.
8. **Expected approach:** Exponential backoff, jitter, max attempts and retry budget.
9. **Expected approach:** Choose replay need, storage cost and privacy/deletion requirements.
10. **Expected approach:** Carry event/workflow/correlation id and trace context without secrets.
11. **Expected approach:** Deliver same message before ack and verify same identity/payload.
12. **Expected approach:** In-memory queue is not durable/distributed and has no ordering partitions.
