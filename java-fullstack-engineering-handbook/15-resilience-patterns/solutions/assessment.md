# Resilience Patterns assessment answer key

1. **Expected answer:** Bounds waiting duration but does not prove remote operation stopped.
2. **Expected answer:** Repeat operation after classified transient failure.
3. **Expected answer:** Grow delay by attempt count subject to cap.
4. **Expected answer:** Desynchronize clients and reduce retry spikes.
5. **Expected answer:** Retries amplify demand during dependency failure/recovery.
6. **Expected answer:** Calls flow normally while failures are tracked.
7. **Expected answer:** Calls rejected/short-circuited for cooldown.
8. **Expected answer:** Limited probe calls test recovery.
9. **Expected answer:** Isolation of resources/capacity by dependency or workload.
10. **Expected answer:** Bound request rate per defined key/time policy.
11. **Expected answer:** Alternative response/behavior when dependency fails.
12. **Expected answer:** When it hides missing/stale critical data as valid.
13. **Expected answer:** Keep high-priority functions while reducing optional capability.
14. **Expected answer:** Bound retry traffic relative to primary requests/capacity.
15. **Expected answer:** Same logical operation does not duplicate side effects.
16. **Expected answer:** Composable Java resilience primitives such as circuit breaker/retry/bulkhead.
17. **Expected answer:** A breaker may measure per attempt or whole retry operation.
18. **Expected answer:** Caller total time available across downstream work.
19. **Expected answer:** No, it limits calls and detects recovery.
20. **Expected answer:** Prevent unbounded memory and wait growth.
21. **Expected answer:** Reject lower-priority load to protect capacity.
22. **Expected answer:** State transitions, failure/slow-call rate and rejected calls.
23. **Expected answer:** Basic state transition with injected time only.
24. **Expected answer:** No.
25. **Expected answer:** Layer responsible for attempts and budget to prevent nested multiplication.
26. **Expected answer:** Propagate remaining deadline and reserve budget for response/cleanup.
27. **Expected answer:** Bound attempts/time and require idempotency or durable operation key.
28. **Expected answer:** Define failure threshold, open duration, limited half-open probe and recovery reset.
29. **Expected answer:** Use separate bounded thread/connection pools and test one dependency saturation.
30. **Expected answer:** Choose tenant/user/service dimension and define rejection response/headers.
