# Deployment Architectures assessment answer key

1. **Expected answer:** Placement and interaction of runtime units, data and traffic.
2. **Expected answer:** Workload distributed across availability zones in one region.
3. **Expected answer:** Multiple locations serve traffic concurrently.
4. **Expected answer:** Standby location takes traffic after failover.
5. **Expected answer:** Gradual replacement of instances while service continues.
6. **Expected answer:** Traffic shift between parallel old and new environments.
7. **Expected answer:** Small controlled exposure to new version before wider rollout.
8. **Expected answer:** Duplicate requests to new version without using its response or effects.
9. **Expected answer:** Old/new versions coexist during rollout and rollback.
10. **Expected answer:** Whether instance can receive production traffic.
11. **Expected answer:** Whether process should remain running.
12. **Expected answer:** Allows slow initialization before liveness checks.
13. **Expected answer:** Avoid dropping in-flight work during replacement.
14. **Expected answer:** Constraint on voluntary simultaneous availability loss.
15. **Expected answer:** Amplifying load on shared dependency or scaling from noisy metrics.
16. **Expected answer:** Stale conditions/options increase complexity and risk.
17. **Expected answer:** Target time to restore service.
18. **Expected answer:** Target maximum time window of lost data.
19. **Expected answer:** Control plane configuration alone does not prove application recovery.
20. **Expected answer:** Stale, private or incorrect content can be served.
21. **Expected answer:** Build output identified and promoted without mutation.
22. **Expected answer:** Technical health can pass while user transactions fail.
23. **Expected answer:** Placement distribution across failure zones/nodes.
24. **Expected answer:** Disable writes or route to isolated sink.
25. **Expected answer:** Only rollout-policy arithmetic, not platform availability.
26. **Expected answer:** Compare RTO/RPO, latency, write conflicts, cost and tested failover complexity.
27. **Expected answer:** Set max surge/unavailable, backward compatibility, readiness and rollback.
28. **Expected answer:** Keep schema compatible across both environments and prevent duplicate job effects.
29. **Expected answer:** Compare cohort error/latency/saturation/business outcomes with thresholds/window.
30. **Expected answer:** Disable writes/external effects and protect/redact sensitive payloads.
