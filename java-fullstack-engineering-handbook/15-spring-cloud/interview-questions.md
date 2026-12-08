# Spring Cloud interview questions and answers

1. **Question:** What is service discovery?
   **Answer:** Resolve service identity to changing network instances.

2. **Question:** What is readiness?
   **Answer:** Whether instance should receive traffic now.

3. **Question:** What is liveness?
   **Answer:** Whether process is alive enough to keep running.

4. **Question:** What does API gateway do?
   **Answer:** Entry routing and cross-cutting controls such as auth/rate limits.

5. **Question:** Why not put all business logic in gateway?
   **Answer:** Creates coupling and bottleneck.

6. **Question:** What is circuit breaker?
   **Answer:** Stops repeated dependency calls after failure threshold and probes recovery.

7. **Question:** Why coordinate retry and timeout?
   **Answer:** Avoid exceeding caller deadline and amplifying load.

8. **Question:** What does config management need?
   **Answer:** Versioning, secret protection and safe refresh.

9. **Question:** What is Spring Cloud BOM?
   **Answer:** Dependency version alignment for compatible release train.

10. **Question:** What is trace context?
   **Answer:** Identifiers propagated to connect distributed spans.

11. **Question:** Why protect actuator endpoints?
   **Answer:** They can expose operational data or control functions.

12. **Question:** What is stale service instance?
   **Answer:** Endpoint remains registered after it cannot serve reliably.

13. **Question:** What is bulkhead?
   **Answer:** Resource isolation among dependencies/workloads.

14. **Question:** What is retry amplification?
   **Answer:** Retries multiply demand during failures.

15. **Question:** What should health endpoint avoid?
   **Answer:** Leaking sensitive detail or reporting readiness independent of required dependencies.

16. **Question:** What does Caffeine load balancing helper test?
   **Answer:** Local list selection only.

17. **Question:** Does lab validate Spring Cloud?
   **Answer:** No.

18. **Question:** How test registry outage?
   **Answer:** Control registry response and assert bounded fail behavior.

19. **Question:** What is service identity?
   **Answer:** Authenticated identity of a calling service.

20. **Question:** Why rotate certs?
   **Answer:** Limit credential compromise and support lifecycle.

21. **Question:** What is readiness probe for?
   **Answer:** Remove instance from traffic when not ready.

22. **Question:** What does retry budget constrain?
   **Answer:** Traffic and attempts attributable to retries.

23. **Question:** Why avoid private baggage in trace?
   **Answer:** Trace data propagates widely and can leak secrets/personal info.

24. **Question:** What is health check dependency?
   **Answer:** Dependency required for service to accept work.

25. **Question:** What is graceful drain?
   **Answer:** Stop new traffic while completing bounded inflight work.
