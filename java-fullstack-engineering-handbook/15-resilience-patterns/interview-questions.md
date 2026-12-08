# Resilience Patterns interview questions and answers

1. **Question:** What does timeout do?
   **Answer:** Bounds waiting duration but does not prove remote operation stopped.

2. **Question:** What is retry?
   **Answer:** Repeat operation after classified transient failure.

3. **Question:** What is exponential backoff?
   **Answer:** Grow delay by attempt count subject to cap.

4. **Question:** Why add jitter?
   **Answer:** Desynchronize clients and reduce retry spikes.

5. **Question:** What is retry storm?
   **Answer:** Retries amplify demand during dependency failure/recovery.

6. **Question:** What is circuit breaker closed?
   **Answer:** Calls flow normally while failures are tracked.

7. **Question:** What is open state?
   **Answer:** Calls rejected/short-circuited for cooldown.

8. **Question:** What is half-open?
   **Answer:** Limited probe calls test recovery.

9. **Question:** What is bulkhead?
   **Answer:** Isolation of resources/capacity by dependency or workload.

10. **Question:** What is rate limit?
   **Answer:** Bound request rate per defined key/time policy.

11. **Question:** What is fallback?
   **Answer:** Alternative response/behavior when dependency fails.

12. **Question:** When is fallback dangerous?
   **Answer:** When it hides missing/stale critical data as valid.

13. **Question:** What is graceful degradation?
   **Answer:** Keep high-priority functions while reducing optional capability.

14. **Question:** What is retry budget?
   **Answer:** Bound retry traffic relative to primary requests/capacity.

15. **Question:** Why idempotency for retries?
   **Answer:** Same logical operation does not duplicate side effects.

16. **Question:** What does Resilience4j provide?
   **Answer:** Composable Java resilience primitives such as circuit breaker/retry/bulkhead.

17. **Question:** Why decorator order matters?
   **Answer:** A breaker may measure per attempt or whole retry operation.

18. **Question:** What is timeout budget?
   **Answer:** Caller total time available across downstream work.

19. **Question:** Can a circuit breaker repair service?
   **Answer:** No, it limits calls and detects recovery.

20. **Question:** Why bound queues?
   **Answer:** Prevent unbounded memory and wait growth.

21. **Question:** What is load shedding?
   **Answer:** Reject lower-priority load to protect capacity.

22. **Question:** What should breaker metrics expose?
   **Answer:** State transitions, failure/slow-call rate and rejected calls.

23. **Question:** What does local breaker lab show?
   **Answer:** Basic state transition with injected time only.

24. **Question:** Does it test concurrency safety?
   **Answer:** No.

25. **Question:** What is retry owner?
   **Answer:** Layer responsible for attempts and budget to prevent nested multiplication.
