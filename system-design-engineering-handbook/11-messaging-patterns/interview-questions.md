# Messaging Patterns interview questions and answers

1. **Question:** What is an outbox?
   **Answer:** Local transaction records message intent with state change.

2. **Question:** What is a dead-letter queue?
   **Answer:** Destination for messages that cannot be processed after policy/review.

3. **Question:** What is request/reply?
   **Answer:** Producer sends request and awaits correlated response on a reply path.

4. **Question:** What is correlation id?
   **Answer:** Identifier connecting request and asynchronous reply/workflow.

5. **Question:** What is exponential backoff?
   **Answer:** Delay grows multiplicatively with attempt count up to cap.

6. **Question:** Why jitter?
   **Answer:** Desynchronize clients and reduce load spikes.

7. **Question:** What is DLQ redrive?
   **Answer:** Controlled replay of quarantined messages.

8. **Question:** Why throttle redrive?
   **Answer:** Prevent overload of recovered/downstream systems.

9. **Question:** What is event sourcing?
   **Answer:** Persist state transitions as events and derive projections.

10. **Question:** What is choreography?
   **Answer:** Services react to events to advance workflow without central orchestrator.

11. **Question:** What is retry budget?
   **Answer:** Cap retry volume relative to original load/capacity.

12. **Question:** What is poison message?
   **Answer:** Payload/operation repeatedly fails processing.

13. **Question:** Why preserve original event id?
   **Answer:** Deduplication and trace/replay identity.

14. **Question:** What does per-key order cost?
   **Answer:** Limits parallelism for messages sharing the key.

15. **Question:** What is consumer group?
   **Answer:** Set of workers sharing partitioned work under broker semantics.

16. **Question:** What is circuit breaker?
   **Answer:** Temporarily stop calls to failing dependency and probe recovery.

17. **Question:** Why classify errors?
   **Answer:** Transient errors may retry; permanent errors should not loop.

18. **Question:** What is schema registry?
   **Answer:** Service/catalog enforcing or documenting event schema versions.

19. **Question:** What does outbox not guarantee alone?
   **Answer:** Exactly-once external side effect.

20. **Question:** Why keep payload PII minimal?
   **Answer:** Reduce privacy exposure/retention burden.

21. **Question:** What is delayed retry?
   **Answer:** Schedule retry later, potentially affecting order/age.

22. **Question:** What is DLQ retention?
   **Answer:** Time messages remain available for diagnosis/redrive.

23. **Question:** What does retry_delay fixture return?
   **Answer:** Capped exponential delay with supplied deterministic jitter.

24. **Question:** Does it schedule retries?
   **Answer:** No.

25. **Question:** What should a messaging SLO track?
   **Answer:** Delivery/processing age, success and backlog under defined workload.
