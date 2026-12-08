# Explain Trade-offs assessment answer key

1. **Expected answer:** A benefit in one property with cost or risk in another.
2. **Expected answer:** Same workload, assumptions, metrics and failure model across alternatives.
3. **Expected answer:** Serving requests and preserving acknowledged data are different guarantees.
4. **Expected answer:** Measure representative end-to-end workload and report distribution with throughput and errors.
5. **Expected answer:** A concise record of architecture context, decision, alternatives and consequences.
6. **Expected answer:** They shape conclusions and provide triggers when reality changes.
7. **Expected answer:** Give ranges, confidence and a plan to test the most sensitive assumption.
8. **Expected answer:** When work is long-running or decoupling helps and callers can accept pending state.
9. **Expected answer:** Network failures, deployment, observability, data consistency and on-call/platform work.
10. **Expected answer:** Freshness/coordination guarantees weighed against latency, availability and complexity.
11. **Expected answer:** Expected service-success proportion over a defined window and scope.
12. **Expected answer:** Target time to restore service after disruption.
13. **Expected answer:** Maximum targeted data loss measured in time.
14. **Expected answer:** Clarifies alternatives and avoids repeating settled debates.
15. **Expected answer:** Test how decision changes as uncertain inputs vary.
16. **Expected answer:** Resource spend divided by useful completed workload, under stated accounting.
17. **Expected answer:** Stale or inconsistent values after source state changes.
18. **Expected answer:** Map required transactions and query patterns before comparing scale and latency.
19. **Expected answer:** Performance for its measured workload/environment only.
20. **Expected answer:** Make conflict explicit and ask decision owners to choose scoped priorities.
21. **Expected answer:** Measurable condition that justifies reconsidering the recorded decision.
22. **Expected answer:** It reveals tail latency affecting slow requests, hidden by averages.
23. **Expected answer:** Operational, security, data, cost and migration impacts of the choice.
24. **Expected answer:** A choice that can be changed with bounded cost and risk.
25. **Expected answer:** Run a controlled experiment with representative workload and explicit thresholds.
26. **Expected answer:** Quantify latency/hit-rate benefit against staleness, invalidation, operations and cost; record assumptions and rollback trigger.
27. **Expected answer:** Keep strongly consistent authoritative balance for writes; explicitly label asynchronously updated projections.
28. **Expected answer:** Score deployment/team boundary benefits against network failure, data ownership, observability and on-call load.
29. **Expected answer:** State failure modes, quorum/write behavior and acceptable loss; don’t collapse these into one percentage.
30. **Expected answer:** Use sync for bounded immediate result; async for long work with accepted pending state, retries and idempotency.
