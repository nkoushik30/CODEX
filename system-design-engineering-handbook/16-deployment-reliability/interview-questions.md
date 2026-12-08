# Deployment Reliability interview questions and answers

1. **Question:** What is canary deployment?
   **Answer:** Gradually route limited traffic to candidate while comparing guardrails.

2. **Question:** What is blue-green deployment?
   **Answer:** Run parallel environments and switch traffic between them.

3. **Question:** What is shadow deployment?
   **Answer:** Evaluate candidate on duplicated traffic without serving its output.

4. **Question:** What is rollback?
   **Answer:** Restore prior compatible release/configuration or route away from candidate.

5. **Question:** What is expand-contract migration?
   **Answer:** Add compatible schema, migrate consumers/data, then remove obsolete schema later.

6. **Question:** Why immutable image digest?
   **Answer:** Identify exact deployed artifact independent of mutable tag.

7. **Question:** What is readiness probe?
   **Answer:** Indicates instance can receive traffic.

8. **Question:** What is liveness probe?
   **Answer:** Indicates process should be restarted when irrecoverably unhealthy.

9. **Question:** Why separate synthetic health?
   **Answer:** Process availability does not prove end-to-end correctness.

10. **Question:** What are canary guardrails?
   **Answer:** Predefined metrics/thresholds that stop rollout on candidate harm.

11. **Question:** What is progressive delivery?
   **Answer:** Incremental promotion controlled by automated/manual verification.

12. **Question:** Why stage rollout?
   **Answer:** Limit blast radius while learning candidate behavior.

13. **Question:** What is rollback safety?
   **Answer:** Whether prior release can operate with current persistent state/config.

14. **Question:** Why expand-contract?
   **Answer:** Keep old/new code compatible during staggered deployment.

15. **Question:** What is deployment provenance?
   **Answer:** Traceable artifact, source, build and approval identity.

16. **Question:** How handle model quality gate?
   **Answer:** Use representative versioned task/safety cases and sample-size-aware threshold.

17. **Question:** What is change failure rate?
   **Answer:** Share of changes causing incident/rollback under defined measurement.

18. **Question:** Why monitor after release?
   **Answer:** Some behavior only appears under real workload/cohort.

19. **Question:** What is feature flag debt?
   **Answer:** Risk from expired toggles/branches that add hidden behavior complexity.

20. **Question:** How avoid cold-start overload?
   **Answer:** Stagger start, prewarm and constrain concurrency/admission.

21. **Question:** What is a release freeze?
   **Answer:** Temporary restriction on risky changes during high-impact period.

22. **Question:** Why test rollback?
   **Answer:** A documented rollback may fail due schema, data or dependency incompatibility.

23. **Question:** What is deployment health gate?
   **Answer:** Automated criteria controlling whether release progresses.

24. **Question:** Why include old/new compatibility?
   **Answer:** Rolling deployment means versions coexist against shared contracts/state.

25. **Question:** What is time to restore?
   **Answer:** Time to recover service after change-related failure.
