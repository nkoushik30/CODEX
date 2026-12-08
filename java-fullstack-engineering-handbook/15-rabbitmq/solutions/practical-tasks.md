# RabbitMQ practical task solutions

1. **Solution:** Use direct exact key, topic key pattern, fanout broadcast or headers only for header matching.
2. **Solution:** Use manual ack after committed side effect and idempotent event ID constraint.
3. **Solution:** Set prefetch from memory/processing concurrency and downstream limits; measure latency and throughput.
4. **Solution:** Use mandatory return handling plus publisher confirms and correlate outcome by message ID.
5. **Solution:** Separate transient/permanent failure, cap attempts, delay retries and retain original metadata.
6. **Solution:** Route key consistently and constrain active consumers; address redelivery/failure reorder.
7. **Solution:** State durability, failure tolerance, throughput and resource constraints; validate cluster behavior.
8. **Solution:** Version queue arguments and coordinate migrations; incompatible redeclaration fails.
9. **Solution:** Track depth and age alongside consumers, unacked, redelivery, publish confirms, disk and alarms.
10. **Solution:** Rate-limit replay, inspect failure cause, preserve IDs and ensure consumer idempotency.
11. **Solution:** Use delayed retry or DLX path instead of immediate poison-message redelivery.
12. **Solution:** A pure state simulation cannot verify AMQP client, broker persistence or quorum behavior.
