# RabbitMQ assessment answer key

1. **Expected answer:** Routes published messages to queues using bindings.
2. **Expected answer:** Routes exact routing-key match.
3. **Expected answer:** Routes using wildcard routing-key patterns.
4. **Expected answer:** Broadcasts to bound queues ignoring routing key.
5. **Expected answer:** Broker acknowledgment of publish handling under configured semantics.
6. **Expected answer:** Consumer confirms processing point so broker can remove delivery.
7. **Expected answer:** No, opposite message-flow directions.
8. **Expected answer:** Unacknowledged in-flight deliveries.
9. **Expected answer:** Routes rejected/expired/overflow messages according to policy.
10. **Expected answer:** Replicated queue type with consensus-based durability/availability tradeoffs.
11. **Expected answer:** Survive broker restart under configuration, not absolute failure guarantee.
12. **Expected answer:** Broker sends a previously delivered unacknowledged/requeued message again.
13. **Expected answer:** Duplicates may occur after processing/ack ambiguity.
14. **Expected answer:** Immediate redelivery of a poison message.
15. **Expected answer:** Number pending, but age/processing delay also matters.
16. **Expected answer:** Throughput against memory/fairness/ack latency.
17. **Expected answer:** Rule connecting exchange route to queue.
18. **Expected answer:** Configured expiration age for message.
19. **Expected answer:** Broker estimate of how effectively consumer handles deliveries.
20. **Expected answer:** Local outstanding delivery cap until ack.
21. **Expected answer:** No.
22. **Expected answer:** Duplicate publish after ambiguous confirmation.
23. **Expected answer:** Rate, idempotency and operator visibility.
24. **Expected answer:** Multiple consumers, requeue, redelivery and failover.
25. **Expected answer:** Broker persistence, routing, replication and AMQP semantics.
26. **Expected answer:** Direct for exact routing key, topic for patterns, fanout broadcast, headers by header match.
27. **Expected answer:** Wait for broker confirm under documented durability/replication configuration.
28. **Expected answer:** Commit side effect then ack; tolerate redelivery through idempotency.
29. **Expected answer:** Bound unacked messages to control in-flight memory and downstream pressure.
30. **Expected answer:** Route rejected/expired/overflow messages and monitor retention/redrive.
