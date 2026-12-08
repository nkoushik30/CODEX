# System concurrency assessment

1. Define a race condition.
2. Define atomicity relative to an invariant.
3. Show a lost-update interleaving.
4. Compare pessimistic and optimistic concurrency.
5. Define idempotency for a logical request.
6. Why atomically persist dedupe and effect?
7. What ambiguity remains after response loss?
8. What is a lease and why can it be insufficient?
9. What does a fencing token prevent?
10. State Little's Law and assumptions.
11. Explain latency near saturation.
12. Define backpressure.
13. Why bound in-flight operations?
14. Why avoid holding DB locks over network calls?
15. What is a version check?
16. How can conflict retries overload a hot key?
17. What does serializable isolation attempt to guarantee?
18. Define eventual consistency.
19. Why can't timestamp alone establish global order?
20. How test a race deterministically?
21. What should a fault-injection test cover?
22. What is a hot key?
23. How measure contention?
24. What is the scope of an in-process mutex?
25. What happens to its state on process crash?
26. How define behavior during a regional partition?
27. What does load shedding protect?
28. What does the local ledger lab validate?
29. Name a limitation of its concurrency test.
30. What evidence is required to validate this design?

## Completion check
Run the unit tests and outline a durable multi-process test with crash injection and invariant reconciliation.
