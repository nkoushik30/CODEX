# Microservices Resilience Patterns interview questions and answers

1. **Question:** What is resilience?
   **Answer:** Ability to maintain acceptable service and recover under faults within objectives.

2. **Question:** What is timeout?
   **Answer:** Bound on waiting for operation response.

3. **Question:** Does timeout cancel remote work?
   **Answer:** Not necessarily.

4. **Question:** What is retry budget?
   **Answer:** Bound on retry traffic relative to primary traffic/capacity.

5. **Question:** Why add jitter?
   **Answer:** Desynchronize retries across clients.

6. **Question:** What is circuit breaker?
   **Answer:** Stateful control that rejects calls during dependency failure and probes recovery.

7. **Question:** What is half-open?
   **Answer:** Limited probe state after open cooldown.

8. **Question:** What is bulkhead?
   **Answer:** Resource isolation to contain exhaustion.

9. **Question:** What is load shedding?
   **Answer:** Reject lower-priority work to preserve critical capacity.

10. **Question:** What is fallback?
   **Answer:** Alternate behavior when dependency fails.

11. **Question:** Why stale fallback needs semantics?
   **Answer:** Users must know age/completeness and whether it is safe to rely on.

12. **Question:** What is queue backpressure?
   **Answer:** Bounded acceptance/processing to prevent overload accumulation.

13. **Question:** What are liveness and readiness?
   **Answer:** Process health versus ability to receive traffic safely.

14. **Question:** Why bound retry attempts?
   **Answer:** Prevent unbounded amplification and deadline violations.

15. **Question:** What is ambiguous outcome?
   **Answer:** Client timed out but remote operation may have committed.

16. **Question:** How reconcile ambiguous action?
   **Answer:** Query by idempotency key or compare authoritative state.

17. **Question:** What is recovery rate limit?
   **Answer:** Controls backlog drain to avoid overloading recovered dependency.

18. **Question:** What is chaos experiment?
   **Answer:** Controlled fault test with hypothesis, limits, abort and measurements.

19. **Question:** Why not check every dependency in liveness?
   **Answer:** Transient dependency fault can trigger restart cascade.

20. **Question:** What is SLO?
   **Answer:** Targeted service behavior over a defined window.

21. **Question:** What is error budget?
   **Answer:** Allowed unreliability derived from SLO.

22. **Question:** What can breaker not do?
   **Answer:** Repair dependency or undo corrupt effects.

23. **Question:** Why separate pools?
   **Answer:** Protect critical traffic from slow dependency saturation.

24. **Question:** What is graceful degradation?
   **Answer:** Maintain important functions while limiting optional ones.

25. **Question:** What is retry classification?
   **Answer:** Whether failure is transient and safe to repeat.
