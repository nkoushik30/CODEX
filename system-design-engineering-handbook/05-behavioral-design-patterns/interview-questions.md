# Behavioral Design Patterns interview questions and answers

1. **Question:** When is Strategy clearer than a conditional?
   **Answer:** Strategy isolates a behavior that changes behind one contract and makes policy choice explicit.

2. **Question:** What failure semantics should Observer define?
   **Answer:** Define whether delivery is synchronous, timeout/error handling, listener isolation, ordering and whether events can be lost.

3. **Question:** Why is an in-process Observer not a broker?
   **Answer:** No. An in-process observer has no durable log, broker, cross-process delivery or retry guarantee by default.

4. **Question:** What makes Command retry-safe?
   **Answer:** Stable operation identity plus idempotent effects and explicit retry/result lifecycle make command replay safe.

5. **Question:** How can State prevent invalid transitions?
   **Answer:** A state model enumerates legal transitions and can reject invalid requests at the domain boundary.

6. **Question:** What can make Chain of Responsibility order-sensitive?
   **Answer:** Handler order and stop/continue rules affect results; specify and test them.

7. **Question:** What is the risk of a god Mediator?
   **Answer:** It centralizes unrelated responsibilities, creating coupling and making changes/testing difficult.

8. **Question:** When is Template Method a poor fit?
   **Answer:** It is a poor fit when behaviors vary independently or inheritance makes composition and testing awkward.

9. **Question:** What should Iterator hide?
   **Answer:** Iterator hides storage representation while providing a defined traversal contract.

10. **Question:** Why does Visitor make new element types expensive?
   **Answer:** Visitor makes each new element type require changes to the visitor interface/implementations.

11. **Question:** What should a Memento retain?
   **Answer:** Only the state required for restore; define ownership, retention bounds and treatment of sensitive data.

12. **Question:** How does backpressure affect observers?
   **Answer:** Slow consumers can accumulate work or block producers; bound buffers, apply backpressure and expose lag.

13. **Question:** Why is exactly-once side effect difficult?
   **Answer:** A distributed side effect may happen while its acknowledgement is lost; retries can duplicate it without idempotency/reconciliation.

14. **Question:** What belongs in an idempotency key?
   **Answer:** Use a stable identifier for one logical operation, scoped so retries of that operation deduplicate without merging distinct requests.

15. **Question:** How should unknown Strategy names be handled?
   **Answer:** Reject unsupported names and map public options through an allowlist; don't use arbitrary reflection/class loading.

16. **Question:** Can a domain State pattern enforce database atomicity?
   **Answer:** No. Persisted transitions need a database transaction/version check or another atomic compare-and-set mechanism.

17. **Question:** What happens if a listener mutates shared state?
   **Answer:** It creates races and hidden coupling; publish immutable event data and define listener ownership/isolation.

18. **Question:** How do you test an asynchronous observer?
   **Answer:** Use deterministic executors/fakes, assert delivery order and failures, test backpressure/cancellation, then add integration checks for durability if async.

19. **Question:** What is an outbox used for?
   **Answer:** It atomically records an event with a database state change so another process can publish it reliably.

20. **Question:** How can commands be audited?
   **Answer:** Record operation identity, actor, command type, outcome and safe metadata with retention/access policy.

21. **Question:** What makes a state transition concurrent-safe?
   **Answer:** Perform a conditional update on prior version/state and handle conflict as retry/reject; test concurrent callers.

22. **Question:** When should a chain stop processing?
   **Answer:** Stop on a terminal result or when contract says the request is handled; make aggregation behavior explicit.

23. **Question:** What metrics indicate observer overload?
   **Answer:** Track queue depth/age, listener latency/error rate, dropped/cancelled events and producer backpressure.

24. **Question:** How do you keep behavior objects immutable?
   **Answer:** Use immutable inputs/state and avoid shared mutable captures; define thread-safety if objects are shared.

25. **Question:** What determines whether a pattern is justified?
   **Answer:** Apply it when it reduces expected change cost while keeping ownership, failures and tests clear.
