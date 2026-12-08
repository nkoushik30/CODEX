# Reliability Fundamentals interview questions and answers

1. **Question:** What is reliability?
   **Answer:** Ability to deliver required service behavior over time under stated conditions.

2. **Question:** What is availability?
   **Answer:** Proportion of time or requests the service is usable under a defined SLI.

3. **Question:** What is durability?
   **Answer:** Likelihood acknowledged data remains intact over time.

4. **Question:** What is an SLI?
   **Answer:** Measured indicator of a user-relevant service property.

5. **Question:** What is an SLO?
   **Answer:** Target for an SLI over an explicit window.

6. **Question:** What is error budget?
   **Answer:** Allowed failure implied by an SLO.

7. **Question:** What is MTTR?
   **Answer:** Mean time to restore/recover under a defined incident measure.

8. **Question:** What is fault domain?
   **Answer:** Set of components that may fail together.

9. **Question:** Why replicas?
   **Answer:** Improve availability/capacity if failure domains and consistency are handled.

10. **Question:** What is correlated failure?
   **Answer:** Multiple components fail from shared dependency or condition.

11. **Question:** What is retry amplification?
   **Answer:** Retries increase load during failure and worsen the outage.

12. **Question:** What is circuit breaker?
   **Answer:** Temporarily stop calls to unhealthy dependency to limit pressure.

13. **Question:** What is load shedding?
   **Answer:** Rejecting/deprioritizing work to preserve critical capacity.

14. **Question:** What is graceful degradation?
   **Answer:** Reduced but safe functionality during partial failure.

15. **Question:** Why use timeouts?
   **Answer:** Bound waiting and release resources when dependency stalls.

16. **Question:** What is idempotency?
   **Answer:** Repeated request has no unintended duplicate effect.

17. **Question:** What is blast radius?
   **Answer:** Scope of users/components impacted by failure.

18. **Question:** Why measure RPO?
   **Answer:** Quantify acceptable loss of data after recovery.

19. **Question:** What is RTO?
   **Answer:** Target restoration time after failure.

20. **Question:** Why test failure modes?
   **Answer:** Validate actual detection, mitigation and recovery rather than design assumptions.

21. **Question:** What is availability arithmetic?
   **Answer:** Successful time/request fraction under defined denominator and measurement window.

22. **Question:** Why separate reliability and security?
   **Answer:** Availability controls can conflict with confidentiality/integrity requirements.

23. **Question:** What is maintenance budget?
   **Answer:** Planned disruption allowance under service objectives/policy.

24. **Question:** What is dependency SLO?
   **Answer:** Reliability target for upstream service used by a caller.

25. **Question:** Why avoid retries at every layer?
   **Answer:** Nested retries multiply load and latency.
