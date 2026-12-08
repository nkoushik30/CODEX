# Distributed Systems Foundations assessment answer key

1. **Expected answer:** Independent processes communicate over network and can fail separately.
2. **Expected answer:** No; it may be delayed or partitioned.
3. **Expected answer:** Pass remaining end-to-end time budget through downstream calls.
4. **Expected answer:** Repeated attempts can duplicate side effects.
5. **Expected answer:** Random delay variation to desynchronize retries.
6. **Expected answer:** Stops repeated calls to failing dependency and permits recovery probes.
7. **Expected answer:** Resource isolation limiting failure/load propagation.
8. **Expected answer:** Constrain upstream work when downstream is saturated.
9. **Expected answer:** Session observes its own committed change.
10. **Expected answer:** Atomic local state update plus durable event intent.
11. **Expected answer:** New business action that semantically counteracts prior completed step.
12. **Expected answer:** Identifier for tracing related operations/events.
13. **Expected answer:** Distributed tracing metadata propagated across service boundaries.
14. **Expected answer:** Failures across transport and external side effects require cooperation/idempotency.
15. **Expected answer:** Stop new work and drain/close resources within bounded time.
16. **Expected answer:** Errors, latency, retries, circuit state, queue depth, dependency saturation.
17. **Expected answer:** Lookup/management of service endpoints.
18. **Expected answer:** Amplification traffic from retries.
19. **Expected answer:** Credentials, secrets and unnecessary personal payload.
20. **Expected answer:** Some nodes/links fail while other system parts continue.
21. **Expected answer:** Consistency/availability behavior when partition prevents coordination.
22. **Expected answer:** Capped exponential delay and jitter arithmetic.
23. **Expected answer:** No.
24. **Expected answer:** Prevent unbounded memory/latency growth.
25. **Expected answer:** Target for a measured service indicator over a defined window.
26. **Expected answer:** Propagate deadline, bound attempts and use jitter only for idempotent/replay-safe operations.
27. **Expected answer:** Open after defined failure signal, cap half-open probes and define recovery behavior.
28. **Expected answer:** Separate pools/limits by dependency or workload and verify saturation isolation.
29. **Expected answer:** Use idempotency key and operation status lookup; timeout does not imply rollback.
30. **Expected answer:** Persist state mutation and message intent atomically; publish/retry and deduplicate.
