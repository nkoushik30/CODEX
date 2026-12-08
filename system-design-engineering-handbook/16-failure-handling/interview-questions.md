# Failure Handling interview questions and answers

1. **Question:** What is a timeout?
   **Answer:** Bound on waiting for an operation.

2. **Question:** What is a deadline?
   **Answer:** Absolute end time for end-to-end work across dependencies.

3. **Question:** Why propagate deadlines?
   **Answer:** Prevent downstream work after caller budget has expired.

4. **Question:** What is retry storm?
   **Answer:** Retries amplify load during failure.

5. **Question:** What is exponential backoff?
   **Answer:** Increasing delay between retries to reduce repeated pressure.

6. **Question:** Why add jitter?
   **Answer:** Desynchronize clients and avoid synchronized retry waves.

7. **Question:** What is idempotency key?
   **Answer:** Stable identifier making repeated operation attempts safe.

8. **Question:** What is circuit breaker?
   **Answer:** Pattern stopping calls to failing dependency and probing recovery.

9. **Question:** What is bulkhead?
   **Answer:** Isolation of resources/failure domains to contain impact.

10. **Question:** What is load shedding?
   **Answer:** Rejecting work to protect critical capacity under overload.

11. **Question:** What is graceful degradation?
   **Answer:** Safe reduced capability during dependency failure.

12. **Question:** What is poison message?
   **Answer:** Input that repeatedly fails processing.

13. **Question:** Why quarantine poison message?
   **Answer:** Prevent indefinite blockage while preserving diagnostics and replay.

14. **Question:** What is split brain?
   **Answer:** Multiple nodes believe they are authoritative concurrently.

15. **Question:** What is fencing token?
   **Answer:** Monotonic authority marker preventing stale primary writes.

16. **Question:** What is replication lag?
   **Answer:** Delay between primary and replica state.

17. **Question:** What is failover?
   **Answer:** Transfer service responsibility to alternate instance/region.

18. **Question:** What is compensating transaction?
   **Answer:** Follow-up action to reconcile a previously committed partial effect.

19. **Question:** What is partial failure?
   **Answer:** Some components fail while other parts continue.

20. **Question:** Why bounded fanout?
   **Answer:** Prevent one request from multiplying downstream load without limit.

21. **Question:** What is retry budget?
   **Answer:** Cap on retries relative to normal requests/time window.

22. **Question:** When not retry?
   **Answer:** Nontransient, non-idempotent or expired-deadline operation.

23. **Question:** What should a fallback expose?
   **Answer:** Reduced completeness/freshness and explicit behavior status.

24. **Question:** How test failover?
   **Answer:** Controlled injection with data-integrity, latency, alert and recovery assertions.

25. **Question:** What is recovery point objective?
   **Answer:** Maximum targeted data-loss interval after recovery.
