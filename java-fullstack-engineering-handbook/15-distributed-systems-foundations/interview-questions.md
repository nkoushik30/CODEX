# Distributed Systems Foundations interview questions and answers

1. **Question:** What is a distributed system?
   **Answer:** Independent processes communicate over network and can fail separately.

2. **Question:** Does timeout prove failure?
   **Answer:** No; it may be delayed or partitioned.

3. **Question:** What is deadline propagation?
   **Answer:** Pass remaining end-to-end time budget through downstream calls.

4. **Question:** Why retry only idempotent actions?
   **Answer:** Repeated attempts can duplicate side effects.

5. **Question:** What is jitter?
   **Answer:** Random delay variation to desynchronize retries.

6. **Question:** What is circuit breaker?
   **Answer:** Stops repeated calls to failing dependency and permits recovery probes.

7. **Question:** What is bulkhead?
   **Answer:** Resource isolation limiting failure/load propagation.

8. **Question:** What is backpressure?
   **Answer:** Constrain upstream work when downstream is saturated.

9. **Question:** What is read-your-writes?
   **Answer:** Session observes its own committed change.

10. **Question:** What is transactional outbox?
   **Answer:** Atomic local state update plus durable event intent.

11. **Question:** What is saga compensation?
   **Answer:** New business action that semantically counteracts prior completed step.

12. **Question:** What is a correlation id?
   **Answer:** Identifier for tracing related operations/events.

13. **Question:** What is trace context?
   **Answer:** Distributed tracing metadata propagated across service boundaries.

14. **Question:** Why is exactly-once difficult?
   **Answer:** Failures across transport and external side effects require cooperation/idempotency.

15. **Question:** What is graceful shutdown?
   **Answer:** Stop new work and drain/close resources within bounded time.

16. **Question:** How monitor resilience?
   **Answer:** Errors, latency, retries, circuit state, queue depth, dependency saturation.

17. **Question:** What is service discovery?
   **Answer:** Lookup/management of service endpoints.

18. **Question:** What does retry budget constrain?
   **Answer:** Amplification traffic from retries.

19. **Question:** What should error logs omit?
   **Answer:** Credentials, secrets and unnecessary personal payload.

20. **Question:** What is partial failure?
   **Answer:** Some nodes/links fail while other system parts continue.

21. **Question:** What is CAP relevant to?
   **Answer:** Consistency/availability behavior when partition prevents coordination.

22. **Question:** What does this lab validate?
   **Answer:** Capped exponential delay and jitter arithmetic.

23. **Question:** Does it call a real service?
   **Answer:** No.

24. **Question:** Why bound queues?
   **Answer:** Prevent unbounded memory/latency growth.

25. **Question:** What is SLO?
   **Answer:** Target for a measured service indicator over a defined window.
