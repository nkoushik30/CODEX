# Scalability assessment solutions

1. Scalability meets a goal as demand grows; elasticity changes capacity over time in response to demand.
2. Up increases resources per unit, out increases units and distributes work.
3. Stateless servicing need not require durable local request state; optional local cache may still be present.
4. Replica loss or route change can hide or lose its local session. Define restore or share authoritative state.
5. The app limit moves above a fixed shared DB, session or external quota limit.
6. Offered is submitted; admitted accepted; completed finished and classified. Rejected and pending matter separately.
7. Replication delay can yield stale data, including immediately after a primary write.
8. Loss or expiry raises misses, sending work to authority that can saturate without bounded admission.
9. Assignment and order requirements limit parallel work. Separate independent keys may help if partitioned safely.
10. One partition or key receives disproportionate traffic or operation cost.
11. Requested capacity does not process work until healthy and ready, with startup and routing delay.
12. Serial work in fixed problem, plus coordination in real systems. For positive fraction s, ideal bound 1/s.
13. Percentiles describe quantiles; a mean hides slow minority and cannot substitute for the distribution.
14. It caps concurrent resources; account for fleet sum and reserved work.
15. Throughput can rise while consistency or replay correctness degrades.
16. App 330/s, DB 120/s, path upper bound 120/s under the stated model.
17. `60/.75=80/s` from the hot first partition.
18. Runtime `.2+.8/8=.3`, speedup about 3.333×, efficiency about 41.67%.
19. First second waits 60. The second arrives with 60 pending, finishes 30 of 150, retains 60 and rejects 60. After two seconds: backlog 60 and cumulative shed 60.
20. New work equals completions so old backlog count does not decrease until spare capacity appears or work is removed under policy.
21. Stateless ingress replicas with shared durable mutation authority and scoped operation identities. Confirm only committed outcome.
22. Route strict status to primary or wait for documented replication/revision evidence. Allow stale browse only by contract.
23. More routing partitions spread independently located keys. A single key needs separate placement, safe fan-out or coalescing design.
24. Use queue oldest age, offered and completion rates with explicit cap and dependency budget; include startup and bounded work wait.
25. Record warmup and data equivalence, measure CPU and operations under controlled steady load, then test spike and dependency paths separately.
26. Check pool multiplication, waits, query mix, locks and downstream capacity. Set fleet limits or improve the measured bottleneck.
27. Investigate idle consumers, partition assignment, hot keys, per-partition lag and shared DB interactions.
28. Compare metric interval, signal and ready delay with offered work. Pre-scale known surges and protect with bounded admission.
29. Label modeled arithmetic as estimates and perform safe reproducible measurements before capacity promises.
30. Rebalance consumes resources and stale ownership can misroute. Reserve headroom, pace transfers and verify versioned routing and rollback.
31. Prewarm capacity according to expected work, keep admission below dependency limits, and verify readiness and status behavior with representative clocks and observed throughput.
32. Same data and workload, independent interventions, measured confidence, state correctness, queue age, error and recovery. Include cold and warm runs.
33. Bound pending age/length and reject explicitly before mutation if not admitted. Avoid retries with a fresh identity for unknown committed work.
34. Only split where domain admits independent work or re-establish order with documented coordination cost. Test duplicates, restarts, failover and recovery.
35. Put record and stock mutation in durable transactional authority, retain scope/key and result across migrations with enough retention, and test retry through another replica after failure.
