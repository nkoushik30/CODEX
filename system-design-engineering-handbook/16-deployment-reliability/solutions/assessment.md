# Deployment Reliability assessment answer key

1. **Expected answer:** Gradually route limited traffic to candidate while comparing guardrails.
2. **Expected answer:** Run parallel environments and switch traffic between them.
3. **Expected answer:** Evaluate candidate on duplicated traffic without serving its output.
4. **Expected answer:** Restore prior compatible release/configuration or route away from candidate.
5. **Expected answer:** Add compatible schema, migrate consumers/data, then remove obsolete schema later.
6. **Expected answer:** Identify exact deployed artifact independent of mutable tag.
7. **Expected answer:** Indicates instance can receive traffic.
8. **Expected answer:** Indicates process should be restarted when irrecoverably unhealthy.
9. **Expected answer:** Process availability does not prove end-to-end correctness.
10. **Expected answer:** Predefined metrics/thresholds that stop rollout on candidate harm.
11. **Expected answer:** Incremental promotion controlled by automated/manual verification.
12. **Expected answer:** Limit blast radius while learning candidate behavior.
13. **Expected answer:** Whether prior release can operate with current persistent state/config.
14. **Expected answer:** Keep old/new code compatible during staggered deployment.
15. **Expected answer:** Traceable artifact, source, build and approval identity.
16. **Expected answer:** Use representative versioned task/safety cases and sample-size-aware threshold.
17. **Expected answer:** Share of changes causing incident/rollback under defined measurement.
18. **Expected answer:** Some behavior only appears under real workload/cohort.
19. **Expected answer:** Risk from expired toggles/branches that add hidden behavior complexity.
20. **Expected answer:** Stagger start, prewarm and constrain concurrency/admission.
21. **Expected answer:** Temporary restriction on risky changes during high-impact period.
22. **Expected answer:** A documented rollback may fail due schema, data or dependency incompatibility.
23. **Expected answer:** Automated criteria controlling whether release progresses.
24. **Expected answer:** Rolling deployment means versions coexist against shared contracts/state.
25. **Expected answer:** Time to recover service after change-related failure.
26. **Expected answer:** Specify artifact promotion, validation, shadow/canary percentage, observation window and rollback trigger.
27. **Expected answer:** Compare user-facing error, latency, quality/safety and resource/cost by cohort with minimum samples.
28. **Expected answer:** Use expand/migrate/contract with backward-compatible app versions and reversible checkpoints.
29. **Expected answer:** Separate process liveness/readiness from end-to-end synthetic correctness and dependency startup.
30. **Expected answer:** Ensure old/new replicas and migration jobs fit quota and avoid synchronized cold-start overload.
