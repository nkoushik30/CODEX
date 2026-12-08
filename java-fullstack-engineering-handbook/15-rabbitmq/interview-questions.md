# RabbitMQ interview questions and answers

1. **Question:** What is exchange?
   **Answer:** Routing resource that directs publishes to queues using exchange type and bindings.

2. **Question:** What is a binding?
   **Answer:** Rule connecting queue and exchange with key/arguments.

3. **Question:** When use topic exchange?
   **Answer:** Pattern routing over dot-separated routing keys.

4. **Question:** What does publisher confirm mean?
   **Answer:** Broker accepted publish under configured semantics.

5. **Question:** What is mandatory publish?
   **Answer:** Request unroutable message return to publisher.

6. **Question:** When ack a message?
   **Answer:** After durable business effect succeeds.

7. **Question:** Why consumer ack after DB commit?
   **Answer:** Crash before ack may redeliver, requiring idempotent handling.

8. **Question:** What does prefetch control?
   **Answer:** Maximum unacknowledged deliveries per consumer/channel semantics.

9. **Question:** Why use manual ack?
   **Answer:** Let application align broker deletion with durable processing boundary.

10. **Question:** What is DLX?
   **Answer:** Exchange to which dead-lettered messages are routed.

11. **Question:** Why immediate requeue risky?
   **Answer:** Poison messages create CPU/network hot loops.

12. **Question:** What is quorum queue?
   **Answer:** Replicated queue type based on consensus with availability/resource tradeoffs.

13. **Question:** Does persistent message guarantee DR?
   **Answer:** No; durability depends on topology, confirms, replication and recovery design.

14. **Question:** What changes ordering?
   **Answer:** Multiple consumers, redelivery, requeue, priority and failover.

15. **Question:** What is redelivery?
   **Answer:** Broker delivers a message again after it was not acknowledged/was requeued.

16. **Question:** What is queue TTL?
   **Answer:** Configured age after which a message expires.

17. **Question:** What is publisher return?
   **Answer:** Notification that mandatory publish was unroutable.

18. **Question:** How protect from duplicate publish?
   **Answer:** Publisher confirms plus stable event identity and idempotent consumer; ambiguous retries can duplicate.

19. **Question:** What should DLQ retain?
   **Answer:** Original identity, routing, headers, failure reason and safe replay metadata.

20. **Question:** Why monitor message age?
   **Answer:** Depth alone does not reveal how long work has waited.

21. **Question:** What is vhost?
   **Answer:** Logical broker namespace for resources and permissions.

22. **Question:** What is consumer prefetch tradeoff?
   **Answer:** Throughput versus memory, fairness and failure/recovery in-flight size.

23. **Question:** Can publisher confirm guarantee consumer commit?
   **Answer:** No, it concerns broker acceptance, not downstream processing.

24. **Question:** What does lab simulation verify?
   **Answer:** Only modeled state transitions, not AMQP wire or broker semantics.

25. **Question:** How replay DLQ safely?
   **Answer:** Investigate root cause, throttle replay and rely on idempotent processing.
