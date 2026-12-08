# Create the Baseline Architecture assessment answer key

1. **Expected answer:** Simplest coherent design meeting stated requirements and assumptions.
2. **Expected answer:** Provides reference and avoids unnecessary failure/operational complexity.
3. **Expected answer:** Roles, state, scaling, failure, owner and SLO summary.
4. **Expected answer:** Canonical owner of state updates.
5. **Expected answer:** Place where identity/permission/data assumptions change.
6. **Expected answer:** Request waits for dependent result before response.
7. **Expected answer:** Work proceeds independently after durable acceptance.
8. **Expected answer:** Need async decoupling, burst buffer or durable background work.
9. **Expected answer:** Measured repeated reads justify latency/load gain under explicit freshness contract.
10. **Expected answer:** No durable request/session state confined to individual instance.
11. **Expected answer:** Security is architectural flow requirement, not late add-on.
12. **Expected answer:** Expected behavior under timeout, unavailable dependency or partial commit.
13. **Expected answer:** Duplicate requests/retries have one intended effect.
14. **Expected answer:** Dimension used to add capacity such as replicas, partitions or shards.
15. **Expected answer:** Replicas do not recover from all deletion/corruption and outage cases.
16. **Expected answer:** SLIs, metrics/logs/traces and diagnosis/alert ownership.
17. **Expected answer:** Candidate improvement with measurable trigger for adoption.
18. **Expected answer:** Match queries, transactions, consistency, scale and operations.
19. **Expected answer:** Bounded repeated attempt rules for classified transient failures.
20. **Expected answer:** Scope of shared fault such as instance, AZ, region or provider.
21. **Expected answer:** Prevent conflicting writers and hidden coupling.
22. **Expected answer:** Trace flows and test riskiest quality attribute with evidence.
23. **Expected answer:** Runtime placement, process, network and topology diagram.
24. **Expected answer:** Check estimated load against component limits/headroom.
25. **Expected answer:** It is not final maximally scaled design; it evolves from evidence.
26. **Expected answer:** Client->ingress->stateless API->key store with redirect path and ownership.
27. **Expected answer:** Use requirements/access/transaction and scale estimates to justify simple authoritative store.
28. **Expected answer:** Keep immediate response path explicit and publish background work with durable intent.
29. **Expected answer:** Mark client, edge, app, data and external provider identities/permissions.
30. **Expected answer:** List role, state, scale axis, failure, owner and SLO for each component.
