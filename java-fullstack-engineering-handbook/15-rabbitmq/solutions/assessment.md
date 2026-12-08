# RabbitMQ assessment answer key

1. **Expected answer:** Routing resource that directs publishes to queues using exchange type and bindings.
2. **Expected answer:** Rule connecting queue and exchange with key/arguments.
3. **Expected answer:** Pattern routing over dot-separated routing keys.
4. **Expected answer:** Broker accepted publish under configured semantics.
5. **Expected answer:** Request unroutable message return to publisher.
6. **Expected answer:** After durable business effect succeeds.
7. **Expected answer:** Crash before ack may redeliver, requiring idempotent handling.
8. **Expected answer:** Maximum unacknowledged deliveries per consumer/channel semantics.
9. **Expected answer:** Let application align broker deletion with durable processing boundary.
10. **Expected answer:** Exchange to which dead-lettered messages are routed.
11. **Expected answer:** Poison messages create CPU/network hot loops.
12. **Expected answer:** Replicated queue type based on consensus with availability/resource tradeoffs.
13. **Expected answer:** No; durability depends on topology, confirms, replication and recovery design.
14. **Expected answer:** Multiple consumers, redelivery, requeue, priority and failover.
15. **Expected answer:** Broker delivers a message again after it was not acknowledged/was requeued.
16. **Expected answer:** Configured age after which a message expires.
17. **Expected answer:** Notification that mandatory publish was unroutable.
18. **Expected answer:** Publisher confirms plus stable event identity and idempotent consumer; ambiguous retries can duplicate.
19. **Expected answer:** Original identity, routing, headers, failure reason and safe replay metadata.
20. **Expected answer:** Depth alone does not reveal how long work has waited.
21. **Expected answer:** Logical broker namespace for resources and permissions.
22. **Expected answer:** Throughput versus memory, fairness and failure/recovery in-flight size.
23. **Expected answer:** No, it concerns broker acceptance, not downstream processing.
24. **Expected answer:** Only modeled state transitions, not AMQP wire or broker semantics.
25. **Expected answer:** Investigate root cause, throttle replay and rely on idempotent processing.
26. **Expected answer:** Use direct exact key, topic key pattern, fanout broadcast or headers only for header matching.
27. **Expected answer:** Use manual ack after committed side effect and idempotent event ID constraint.
28. **Expected answer:** Set prefetch from memory/processing concurrency and downstream limits; measure latency and throughput.
29. **Expected answer:** Use mandatory return handling plus publisher confirms and correlate outcome by message ID.
30. **Expected answer:** Separate transient/permanent failure, cap attempts, delay retries and retain original metadata.
