# Microservices Architecture assessment answer key

1. **Expected answer:** Independently deployable, bounded service around capability/data ownership.
2. **Expected answer:** Ability to change/deploy without coordinated releases, within compatible contracts.
3. **Expected answer:** Prevent shared table coupling and maintain clear authority/invariants.
4. **Expected answer:** Combining service responses at request time for a cross-context view.
5. **Expected answer:** Asynchronous read model derived from events/changes.
6. **Expected answer:** Workflow of local transactions with explicit compensation/recovery.
7. **Expected answer:** Atomic store of business change and event intent for reliable relay.
8. **Expected answer:** Mapping logical service names to dynamic endpoints.
9. **Expected answer:** Infrastructure layer managing service-to-service traffic concerns.
10. **Expected answer:** No, it does not choose ownership, consistency or business contracts.
11. **Expected answer:** Compounded latency, failure probability and capacity coupling.
12. **Expected answer:** Compatible migration sequence allowing old and new clients during rollout.
13. **Expected answer:** Targeted service-level objective measured over a defined window.
14. **Expected answer:** Resource isolation preventing one failure from exhausting others.
15. **Expected answer:** Preserving core capability while optional behavior is reduced.
16. **Expected answer:** Owner allowed to commit canonical state for a fact.
17. **Expected answer:** Composition, projection or analytical store based on freshness/latency needs.
18. **Expected answer:** Safe release/rollback without synchronized other-service deployment.
19. **Expected answer:** Protect shared downstream and avoid overload amplification.
20. **Expected answer:** Team, SLO, runbook, dependencies, data, escalation and release responsibility.
21. **Expected answer:** Automated verification of provider/consumer interface expectations.
22. **Expected answer:** When independent deployment benefit is lower than distributed system overhead.
23. **Expected answer:** Frequent coordinated changes, shared data writes or remote chatty calls.
24. **Expected answer:** Latency, traffic, errors and saturation.
25. **Expected answer:** Authenticated workload identity, least privilege, secret management and audit.
26. **Expected answer:** Use domain rules, change ownership, scaling/security need and transaction boundary.
27. **Expected answer:** Set one authoritative writer and expose APIs/events; prohibit hidden cross-service writes.
28. **Expected answer:** Choose composition/projection/warehouse from freshness, latency, volume and coupling needs.
29. **Expected answer:** Propagate deadline, bound retries, bulkhead and define partial/degraded response.
30. **Expected answer:** Expand schema, tolerate old/new versions, migrate consumers then contract.
