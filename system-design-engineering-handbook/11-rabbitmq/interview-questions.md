# RabbitMQ interview questions and answers

1. **Question:** What is exchange?
   **Answer:** Routes published messages to queues using bindings.

2. **Question:** What is direct exchange?
   **Answer:** Routes exact routing-key match.

3. **Question:** What is topic exchange?
   **Answer:** Routes using wildcard routing-key patterns.

4. **Question:** What is fanout exchange?
   **Answer:** Broadcasts to bound queues ignoring routing key.

5. **Question:** What is publisher confirm?
   **Answer:** Broker acknowledgment of publish handling under configured semantics.

6. **Question:** What is consumer ack?
   **Answer:** Consumer confirms processing point so broker can remove delivery.

7. **Question:** Are confirms and acks same?
   **Answer:** No, opposite message-flow directions.

8. **Question:** What does prefetch limit?
   **Answer:** Unacknowledged in-flight deliveries.

9. **Question:** What is dead-letter exchange?
   **Answer:** Routes rejected/expired/overflow messages according to policy.

10. **Question:** What is quorum queue?
   **Answer:** Replicated queue type with consensus-based durability/availability tradeoffs.

11. **Question:** Why persist messages and durable queue?
   **Answer:** Survive broker restart under configuration, not absolute failure guarantee.

12. **Question:** What is redelivery?
   **Answer:** Broker sends a previously delivered unacknowledged/requeued message again.

13. **Question:** Why idempotent consumer?
   **Answer:** Duplicates may occur after processing/ack ambiguity.

14. **Question:** What creates requeue hot loop?
   **Answer:** Immediate redelivery of a poison message.

15. **Question:** What does queue depth show?
   **Answer:** Number pending, but age/processing delay also matters.

16. **Question:** What does consumer prefetch trade?
   **Answer:** Throughput against memory/fairness/ack latency.

17. **Question:** What is binding?
   **Answer:** Rule connecting exchange route to queue.

18. **Question:** What is message TTL?
   **Answer:** Configured expiration age for message.

19. **Question:** What is consumer capacity?
   **Answer:** Broker estimate of how effectively consumer handles deliveries.

20. **Question:** What does the lab test?
   **Answer:** Local outstanding delivery cap until ack.

21. **Question:** Does it connect to RabbitMQ?
   **Answer:** No.

22. **Question:** What is publisher-side retry risk?
   **Answer:** Duplicate publish after ambiguous confirmation.

23. **Question:** What should DLQ redrive control?
   **Answer:** Rate, idempotency and operator visibility.

24. **Question:** What can affect ordering?
   **Answer:** Multiple consumers, requeue, redelivery and failover.

25. **Question:** What remains unverified?
   **Answer:** Broker persistence, routing, replication and AMQP semantics.
