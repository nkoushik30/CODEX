# Spring Cloud Implementation interview questions and answers

1. **Question:** What is Spring Cloud?
   **Answer:** Spring ecosystem integrations for distributed application patterns.

2. **Question:** What is config server?
   **Answer:** Centralized external configuration source/service.

3. **Question:** What is service discovery?
   **Answer:** Registration and lookup of dynamic service instances.

4. **Question:** What is client-side load balancing?
   **Answer:** Client selects among known service instances.

5. **Question:** What is declarative client?
   **Answer:** Interface-based HTTP client abstraction.

6. **Question:** What is gateway?
   **Answer:** Edge routing/policy component for incoming requests.

7. **Question:** Why set client timeouts?
   **Answer:** Bound resource occupation and caller latency.

8. **Question:** What is circuit breaker?
   **Answer:** Limits calls during dependency failure and probes recovery.

9. **Question:** Why retry idempotent calls?
   **Answer:** Repeated operations should not duplicate side effects.

10. **Question:** What is release train?
   **Answer:** Coordinated compatible Spring Cloud dependency version line.

11. **Question:** What is config refresh risk?
   **Answer:** Runtime changes may be inconsistent, unsafe or improperly validated.

12. **Question:** Why secure actuator endpoints?
   **Answer:** They may expose sensitive config/operations.

13. **Question:** What is a fallback?
   **Answer:** Alternate result on failure with explicit business semantics.

14. **Question:** Does framework default guarantee resilience?
   **Answer:** No, configure and validate policy and runtime behavior.

15. **Question:** What is bulkhead?
   **Answer:** Resource pool isolation for failure containment.

16. **Question:** Why trace context?
   **Answer:** Correlates request flow across service boundaries.

17. **Question:** What should discovery health represent?
   **Answer:** Whether instance can safely receive relevant traffic.

18. **Question:** What causes stale discovery?
   **Answer:** Lease/health/network delays or cached endpoint state.

19. **Question:** What is retry amplification?
   **Answer:** Multiple layers multiplying attempts and load.

20. **Question:** What is config version audit?
   **Answer:** Traceable identity of values active for a deployment.

21. **Question:** What test validates API contract?
   **Answer:** Provider/consumer compatibility against agreed request/response schema.

22. **Question:** Why avoid business logic in gateway?
   **Answer:** Creates central coupling and limits service ownership.

23. **Question:** What is service identity?
   **Answer:** Authenticated workload principal used for access control.

24. **Question:** What are low-cardinality metrics?
   **Answer:** Labels with bounded values, avoiding IDs that explode time series.

25. **Question:** How handle framework upgrade?
   **Answer:** Check compatibility, test contracts/runtime, rollout and rollback.
