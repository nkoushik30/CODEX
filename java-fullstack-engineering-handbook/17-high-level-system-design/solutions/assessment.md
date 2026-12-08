# High-Level System Design assessment answer key

1. **Expected answer:** Architecture of major components, data flows, deployment and quality behavior.
2. **Expected answer:** Capacity and partition choices depend on workload magnitude.
3. **Expected answer:** Request handling does not rely on local persistent session state.
4. **Expected answer:** Distributes requests across backend instances.
5. **Expected answer:** Mechanism maintaining freshness/correctness of cached data.
6. **Expected answer:** Bounded acceptance/processing to match downstream capacity.
7. **Expected answer:** Delay for replica to reflect primary commit.
8. **Expected answer:** Partitioning data across nodes.
9. **Expected answer:** Key receiving disproportionate traffic.
10. **Expected answer:** Repeated logical action produces one intended effect.
11. **Expected answer:** Preserve critical features while reducing optional capability.
12. **Expected answer:** Limit amplification and protect deadlines/capacity.
13. **Expected answer:** Target time to recover.
14. **Expected answer:** Maximum acceptable data loss window.
15. **Expected answer:** No, errors/deletes can replicate.
16. **Expected answer:** Precompute/feed-copy updates when source publishes.
17. **Expected answer:** Assemble feed when user requests it.
18. **Expected answer:** Handle skewed user popularity with different strategies.
19. **Expected answer:** Rules about when writes become visible to reads.
20. **Expected answer:** Extra resources reserved for peaks, failure and deployment.
21. **Expected answer:** Gradual rollout with measured health and abort controls.
22. **Expected answer:** Partial failures and retries define correctness and user behavior.
23. **Expected answer:** Component authoritative for a specific fact/state.
24. **Expected answer:** Atomic conditional update or reservation/lease with idempotency.
25. **Expected answer:** Explicit assumptions, estimates, tradeoffs and validation.
26. **Expected answer:** Clarify redirects/custom alias/expiry/abuse, estimate read-heavy traffic and define key uniqueness.
27. **Expected answer:** Choose fanout-on-write/read/hybrid based on follower skew, freshness and celebrity workload.
28. **Expected answer:** Specify delivery, ordering, presence, offline sync, group fanout and retention.
29. **Expected answer:** Protect scarce inventory with atomic conditional reservation/idempotency and expiry.
30. **Expected answer:** Define key, TTL, invalidation, stale behavior and authorization isolation.
