# Distributed Transactions interview questions and answers

1. **Question:** What is 2PC?
   **Answer:** Prepare participants then commit/abort through coordinator.

2. **Question:** Why can 2PC block?
   **Answer:** Participants may hold prepared state while coordinator/communication is unavailable.

3. **Question:** What is a saga?
   **Answer:** Sequence of local transactions with compensating actions on failure.

4. **Question:** Is compensation rollback?
   **Answer:** No, it is a new business action that may fail.

5. **Question:** What is transactional outbox?
   **Answer:** Atomically persists local business change and message intent.

6. **Question:** Why is message delivery often at-least-once?
   **Answer:** Publisher retry after ambiguous acknowledgment can duplicate send.

7. **Question:** What is inbox dedup?
   **Answer:** Durable record preventing repeated message side effect.

8. **Question:** What is idempotent consumer?
   **Answer:** Processing duplicate logical message produces one business effect.

9. **Question:** What should saga persist?
   **Answer:** Workflow id, step state, attempts, outcomes and compensation status.

10. **Question:** What is orchestration?
   **Answer:** Central workflow component directs saga steps.

11. **Question:** What is choreography?
   **Answer:** Services advance workflow through events without central coordinator.

12. **Question:** Why can choreography be hard?
   **Answer:** End-to-end state and failure paths become distributed/less visible.

13. **Question:** What is manual recovery state?
   **Answer:** Workflow needs operator or business intervention after automated actions fail.

14. **Question:** Why set deadline?
   **Answer:** Bound time/attempts and provide user-visible pending status.

15. **Question:** What does exactly-once delivery mean?
   **Answer:** Broker/transport semantics only; not enough to guarantee end-to-end business effect.

16. **Question:** How handle duplicate payment request?
   **Answer:** Stable idempotency key and durable prior result lookup.

17. **Question:** Why reverse compensation order?
   **Answer:** Undo dependencies in reverse sequence where applicable.

18. **Question:** What is reconciliation?
   **Answer:** Process that compares intended/current state and repairs inconsistencies.

19. **Question:** What is workflow correlation id?
   **Answer:** Identifier linking step events/logs for one business process.

20. **Question:** When choose 2PC?
   **Answer:** Participants support protocol and blocking/coordination costs fit requirements.

21. **Question:** Can every action be compensated?
   **Answer:** No; irreversible actions need alternative business remedy/manual handling.

22. **Question:** What does in-memory saga fixture omit?
   **Answer:** Durable state, crash recovery, network and distributed atomicity.

23. **Question:** What is outbox publisher responsibility?
   **Answer:** Retry delivery and mark progress while tolerating duplicates.

24. **Question:** How prevent duplicate consumer effect?
   **Answer:** Atomic inbox/dedupe with business side effect or idempotent operation key.

25. **Question:** What is saga terminal failure?
   **Answer:** Automated forward/compensating actions exhausted and intervention/reconciliation needed.
