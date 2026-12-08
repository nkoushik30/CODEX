# Failure Handling assessment answer key

1. **Expected answer:** Bound on waiting for an operation.
2. **Expected answer:** Absolute end time for end-to-end work across dependencies.
3. **Expected answer:** Prevent downstream work after caller budget has expired.
4. **Expected answer:** Retries amplify load during failure.
5. **Expected answer:** Increasing delay between retries to reduce repeated pressure.
6. **Expected answer:** Desynchronize clients and avoid synchronized retry waves.
7. **Expected answer:** Stable identifier making repeated operation attempts safe.
8. **Expected answer:** Pattern stopping calls to failing dependency and probing recovery.
9. **Expected answer:** Isolation of resources/failure domains to contain impact.
10. **Expected answer:** Rejecting work to protect critical capacity under overload.
11. **Expected answer:** Safe reduced capability during dependency failure.
12. **Expected answer:** Input that repeatedly fails processing.
13. **Expected answer:** Prevent indefinite blockage while preserving diagnostics and replay.
14. **Expected answer:** Multiple nodes believe they are authoritative concurrently.
15. **Expected answer:** Monotonic authority marker preventing stale primary writes.
16. **Expected answer:** Delay between primary and replica state.
17. **Expected answer:** Transfer service responsibility to alternate instance/region.
18. **Expected answer:** Follow-up action to reconcile a previously committed partial effect.
19. **Expected answer:** Some components fail while other parts continue.
20. **Expected answer:** Prevent one request from multiplying downstream load without limit.
21. **Expected answer:** Cap on retries relative to normal requests/time window.
22. **Expected answer:** Nontransient, non-idempotent or expired-deadline operation.
23. **Expected answer:** Reduced completeness/freshness and explicit behavior status.
24. **Expected answer:** Controlled injection with data-integrity, latency, alert and recovery assertions.
25. **Expected answer:** Maximum targeted data-loss interval after recovery.
26. **Expected answer:** Propagate remaining deadline through calls and reserve response time; do not let each layer restart full timeout.
27. **Expected answer:** Retry only transient/idempotent operation within budget; classify validation/auth/business failures as terminal.
28. **Expected answer:** Use bounded exponential delay plus random jitter and cap attempts/total time.
29. **Expected answer:** Use idempotency key and durable result lookup so retries return original outcome.
30. **Expected answer:** Open after defined failure criteria, probe recovery gradually and ensure fallback is safe.
