# RabbitMQ practical task solutions

1. **Expected approach:** Direct for exact routing key, topic for patterns, fanout broadcast, headers by header match.
2. **Expected approach:** Wait for broker confirm under documented durability/replication configuration.
3. **Expected approach:** Commit side effect then ack; tolerate redelivery through idempotency.
4. **Expected approach:** Bound unacked messages to control in-flight memory and downstream pressure.
5. **Expected approach:** Route rejected/expired/overflow messages and monitor retention/redrive.
6. **Expected approach:** Use delayed bounded retry topology and dead-letter permanent failures.
7. **Expected approach:** Trade replication/durability for resource and availability behavior; validate requirements.
8. **Expected approach:** Use single consumer/queue/key routing and account for requeue/failover reorder.
9. **Expected approach:** Track depth, age, unacked, redelivery, consumers, disk and quorum health.
10. **Expected approach:** Publisher confirmation and consumer acknowledgment are independent directions.
11. **Expected approach:** Fill in-flight window, assert no extra delivery before ack, then verify release.
12. **Expected approach:** In-memory window does not test AMQP, broker persistence or quorum replication.
