# Enterprise Application Patterns interview questions and answers

1. **Question:** What does a Service Layer do?
   **Answer:** Defines application operations and coordinates domain behavior, transaction boundaries and external interfaces.

2. **Question:** When is Transaction Script appropriate?
   **Answer:** For relatively simple use cases with cohesive procedural logic and limited duplicated domain rules.

3. **Question:** What is a Domain Model?
   **Answer:** Objects that represent domain state and behavior while protecting business invariants.

4. **Question:** What does Repository abstract?
   **Answer:** Persistence access in domain terms, while explicit query shape and cost should remain visible.

5. **Question:** What is a Data Mapper?
   **Answer:** A layer that converts between domain objects and persistence representation without coupling their models.

6. **Question:** How should Unit of Work be scoped?
   **Answer:** To a bounded application operation/transaction with explicit commit and rollback.

7. **Question:** What is Identity Map?
   **Answer:** A per-unit-of-work map that ensures one in-memory object identity per database identity.

8. **Question:** Why is Identity Map not a distributed cache?
   **Answer:** It is local and scope-bound, with no cross-process invalidation or durable shared state.

9. **Question:** What is CQRS?
   **Answer:** Separating command/write model from query/read model when differing requirements justify the cost.

10. **Question:** Does CQRS require event sourcing?
   **Answer:** No; separate models can use ordinary persistence and projections.

11. **Question:** What cost does an asynchronous read projection add?
   **Answer:** Consistency lag, rebuild/replay, duplicate handling, schema evolution and additional operational monitoring.

12. **Question:** Why use DTOs at API boundaries?
   **Answer:** They stabilize external contract and avoid leaking persistence entities or sensitive internal fields.

13. **Question:** What does the outbox solve?
   **Answer:** It atomically records a message with a local database state change so publication can be retried after crashes.

14. **Question:** Can a database transaction include a remote HTTP call atomically?
   **Answer:** Usually not; use a workflow/saga, idempotent steps and compensation or reconciliation.

15. **Question:** What is an idempotency key?
   **Answer:** A stable identifier for one logical operation used to deduplicate retries and return its prior outcome.

16. **Question:** Why bound transaction duration?
   **Answer:** Long transactions hold locks/resources and increase contention, timeout and recovery costs.

17. **Question:** What are the risks of a generic Repository?
   **Answer:** It can hide query complexity, unbounded reads and persistence-specific capabilities behind a misleading abstraction.

18. **Question:** How do you avoid a god Service Layer?
   **Answer:** Split use cases by business capability and delegate cohesive invariants/actions to domain objects or focused services.

19. **Question:** Where should transport validation occur?
   **Answer:** At the boundary for syntax/authentication; domain invariants must also be enforced authoritatively.

20. **Question:** How do migrations affect application patterns?
   **Answer:** Schema evolution must support rolling app versions and mapper/model compatibility during staged rollout.

21. **Question:** What is optimistic concurrency?
   **Answer:** A version/condition check detects concurrent modification and rejects or retries stale updates.

22. **Question:** When is CQRS not worth it?
   **Answer:** When read/write needs are similar and operational complexity exceeds demonstrated scalability or model clarity benefit.

23. **Question:** How do you handle duplicate idempotency keys with different payloads?
   **Answer:** Reject the conflict rather than treating a different operation as the original retry.

24. **Question:** What does the in-memory OrderService example validate?
   **Answer:** Basic local input and duplicate behavior only; it proves no database isolation or concurrent uniqueness.

25. **Question:** How do you test application service boundaries?
   **Answer:** Test transaction outcomes, duplicate/concurrent requests, domain invariants and external failures with integration infrastructure.
