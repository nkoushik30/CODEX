# Microservices Resilience Patterns assessment answer key

1. **Expected answer:** Ability to maintain acceptable service and recover under faults within objectives.
2. **Expected answer:** Bound on waiting for operation response.
3. **Expected answer:** Not necessarily.
4. **Expected answer:** Bound on retry traffic relative to primary traffic/capacity.
5. **Expected answer:** Desynchronize retries across clients.
6. **Expected answer:** Stateful control that rejects calls during dependency failure and probes recovery.
7. **Expected answer:** Limited probe state after open cooldown.
8. **Expected answer:** Resource isolation to contain exhaustion.
9. **Expected answer:** Reject lower-priority work to preserve critical capacity.
10. **Expected answer:** Alternate behavior when dependency fails.
11. **Expected answer:** Users must know age/completeness and whether it is safe to rely on.
12. **Expected answer:** Bounded acceptance/processing to prevent overload accumulation.
13. **Expected answer:** Process health versus ability to receive traffic safely.
14. **Expected answer:** Prevent unbounded amplification and deadline violations.
15. **Expected answer:** Client timed out but remote operation may have committed.
16. **Expected answer:** Query by idempotency key or compare authoritative state.
17. **Expected answer:** Controls backlog drain to avoid overloading recovered dependency.
18. **Expected answer:** Controlled fault test with hypothesis, limits, abort and measurements.
19. **Expected answer:** Transient dependency fault can trigger restart cascade.
20. **Expected answer:** Targeted service behavior over a defined window.
21. **Expected answer:** Allowed unreliability derived from SLO.
22. **Expected answer:** Repair dependency or undo corrupt effects.
23. **Expected answer:** Protect critical traffic from slow dependency saturation.
24. **Expected answer:** Maintain important functions while limiting optional ones.
25. **Expected answer:** Whether failure is transient and safe to repeat.
26. **Expected answer:** Pass remaining budget and reserve time for response/cleanup.
27. **Expected answer:** Classify transient error, cap attempts/time, jitter and require idempotency.
28. **Expected answer:** Define threshold/window, slow-call criteria, open duration and half-open concurrency.
29. **Expected answer:** Partition worker/connection capacity by dependency and priority.
30. **Expected answer:** Specify stale age/partial completeness or return explicit unavailable.
