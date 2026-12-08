# Advanced Microservices Patterns interview questions and answers

1. **Question:** What does transactional outbox solve?
   **Answer:** Atomically stores state change and event intent in one database transaction.

2. **Question:** Why can outbox publish duplicate?
   **Answer:** Crash after broker publish but before marking row delivered.

3. **Question:** What is inbox pattern?
   **Answer:** Durable consumer event ID record used to deduplicate side effects.

4. **Question:** What is saga?
   **Answer:** Sequence of local transactions coordinated with compensations/recovery.

5. **Question:** What is compensation?
   **Answer:** New business action attempting to counter prior effect, not true rollback.

6. **Question:** Choreography versus orchestration?
   **Answer:** Event reactions distributed across services versus central workflow coordinator.

7. **Question:** What is strangler pattern?
   **Answer:** Incrementally replace legacy capability by routing bounded functions to new system.

8. **Question:** What is expand-contract?
   **Answer:** Compatible schema/API rollout then remove old form after consumers migrate.

9. **Question:** Why shared retry budget?
   **Answer:** Prevent multiplicative retries across layers and protect capacity.

10. **Question:** What does circuit breaker do?
   **Answer:** Short-circuits calls after failure policy to limit pressure and detect recovery.

11. **Question:** What is bulkhead?
   **Answer:** Isolates resource pools so one dependency/workload cannot exhaust all capacity.

12. **Question:** What is service discovery?
   **Answer:** Maps logical service identity to changing network endpoints.

13. **Question:** Does service mesh remove app retries?
   **Answer:** No; business idempotency and workflow semantics remain application concerns.

14. **Question:** What should saga persist?
   **Answer:** Current step, IDs, deadlines, attempts, outcomes and compensation/reconciliation state.

15. **Question:** Why use idempotency key?
   **Answer:** Make repeated logical request produce one business effect.

16. **Question:** What is API gateway?
   **Answer:** Edge component for routing and shared ingress policy.

17. **Question:** Why can retries worsen outage?
   **Answer:** They add load when dependency is already saturated.

18. **Question:** What is trace context?
   **Answer:** Metadata linking spans across synchronous and asynchronous work.

19. **Question:** What is cache invalidation contract?
   **Answer:** Rules that define freshness and how changed source data reaches cached view.

20. **Question:** What does CDC do for outbox?
   **Answer:** Relays database changes from a change stream instead of polling rows.

21. **Question:** What is load shedding?
   **Answer:** Rejecting lower-priority load to preserve critical capacity.

22. **Question:** What is retry classification?
   **Answer:** Decision whether error can plausibly succeed on bounded later attempt.

23. **Question:** Why reconcile saga?
   **Answer:** Resolve ambiguous/late external outcomes and repair drift.

24. **Question:** What is a service contract?
   **Answer:** Versioned interface with semantics, errors, limits and compatibility expectations.

25. **Question:** What is pattern selection based on?
   **Answer:** Concrete failure/consistency need weighed against operational complexity.
