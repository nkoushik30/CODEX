# Distributed Systems Foundations assessment answer key

1. **Expected answer:** No.
2. **Expected answer:** They can distinguish causal order from concurrency.
3. **Expected answer:** The response was not observed in time; commit/failure may be unknown.
4. **Expected answer:** Idempotency key, deduplication, conditional write or naturally idempotent operation.
5. **Expected answer:** To decorrelate retries and reduce synchronized load.
6. **Expected answer:** Stale former leaders from successfully writing.
7. **Expected answer:** Delay before a replica reflects a committed update.
8. **Expected answer:** Routing or waiting so a session observes its own prior mutation.
9. **Expected answer:** Uneven shard load and bottlenecking.
10. **Expected answer:** A message intent atomically with local database state.
11. **Expected answer:** Updates eventually stop and repair/communication eventually occur.
12. **Expected answer:** Read and write replica sets overlap under configured assumptions.
13. **Expected answer:** Conflict ordering, versions, membership and protocol semantics still matter.
14. **Expected answer:** Some processes or links fail while others continue.
15. **Expected answer:** Preventing overloaded downstreams from accumulating unbounded work.
16. **Expected answer:** It cannot repair the dependency or guarantee recovery; it only controls calls.
17. **Expected answer:** Route the entity’s events through the same ordered partition/sequence authority.
18. **Expected answer:** It requires coordination and can constrain throughput/availability.
19. **Expected answer:** To the logical business operation and retained through the retry/replay window.
20. **Expected answer:** Componentwise maximum across observed versions.
21. **Expected answer:** No; it detects causal relation/concurrency, while domain conflict policy chooses resolution.
22. **Expected answer:** Logical clock increment, merge and causal comparison on local dictionaries.
23. **Expected answer:** No.
24. **Expected answer:** Downstream work avoids spending time after the caller’s useful budget expires.
25. **Expected answer:** To cap amplification and latency under persistent failure.
26. **Expected answer:** A paused owner may resume after lease expiration unless stale writes are fenced.
27. **Expected answer:** A single order consistent with real-time precedence of completed operations.
28. **Expected answer:** A signal that a message reached a defined processing point; semantics depend on broker and transaction scope.
29. **Expected answer:** Measurement window, eligible requests, dependencies and error/latency criteria.
30. **Expected answer:** Workload, invariants, failure model and required consistency/availability behavior.
