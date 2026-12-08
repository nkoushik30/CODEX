# Deployment Architectures interview questions and answers

1. **Question:** What is deployment architecture?
   **Answer:** Placement and interaction of runtime units, data and traffic.

2. **Question:** What is multi-AZ?
   **Answer:** Workload distributed across availability zones in one region.

3. **Question:** What is active-active?
   **Answer:** Multiple locations serve traffic concurrently.

4. **Question:** What is active-passive?
   **Answer:** Standby location takes traffic after failover.

5. **Question:** What is rolling update?
   **Answer:** Gradual replacement of instances while service continues.

6. **Question:** What is blue-green?
   **Answer:** Traffic shift between parallel old and new environments.

7. **Question:** What is canary?
   **Answer:** Small controlled exposure to new version before wider rollout.

8. **Question:** What is shadow traffic?
   **Answer:** Duplicate requests to new version without using its response or effects.

9. **Question:** Why backward compatibility?
   **Answer:** Old/new versions coexist during rollout and rollback.

10. **Question:** What is readiness?
   **Answer:** Whether instance can receive production traffic.

11. **Question:** What is liveness?
   **Answer:** Whether process should remain running.

12. **Question:** What is startup probe?
   **Answer:** Allows slow initialization before liveness checks.

13. **Question:** Why graceful shutdown?
   **Answer:** Avoid dropping in-flight work during replacement.

14. **Question:** What is disruption budget?
   **Answer:** Constraint on voluntary simultaneous availability loss.

15. **Question:** What does autoscaling risk?
   **Answer:** Amplifying load on shared dependency or scaling from noisy metrics.

16. **Question:** What is feature flag debt?
   **Answer:** Stale conditions/options increase complexity and risk.

17. **Question:** What is RTO?
   **Answer:** Target time to restore service.

18. **Question:** What is RPO?
   **Answer:** Target maximum time window of lost data.

19. **Question:** Why test failover?
   **Answer:** Control plane configuration alone does not prove application recovery.

20. **Question:** What is edge cache risk?
   **Answer:** Stale, private or incorrect content can be served.

21. **Question:** What is immutable artifact?
   **Answer:** Build output identified and promoted without mutation.

22. **Question:** Why monitor business outcome in canary?
   **Answer:** Technical health can pass while user transactions fail.

23. **Question:** What is topology spread?
   **Answer:** Placement distribution across failure zones/nodes.

24. **Question:** How avoid duplicate side effect in shadow?
   **Answer:** Disable writes or route to isolated sink.

25. **Question:** What does lab prove?
   **Answer:** Only rollout-policy arithmetic, not platform availability.
