# System Design capacity estimation assessment answer key

Compare answers with the [assessment](../assessment.md). Give equivalent answers credit when the reasoning and assumptions are sound.

## Concepts

1. One distinct user completing the specified eligible activity in the defined day.
2. A distinct monthly population deduplicates people who participate on multiple days.
3. Session concurrency counts active sessions at once, while throughput is requests served per unit time.
4. Stable matching boundaries and consistent units, with comparable observations of arrival and residence time.
5. A single daily mean hides elevated rates and burst durations that determine queues and limits.
6. Only clearly defined calls at their boundary, plus separate fan-out, retries and internal operations where applicable.
7. Only qualifying writes create the modeled persisted records.
8. Increase effective retention window or measure expiry lag and add expected replay or cleanup headroom.
9. They can constrain different paths, directions and costs.
10. Key, value, metadata, serialized layout and allocator overhead under the actual implementation.
11. More reads miss and fill traffic can amplify demand.
12. The selected maximum fraction of modeled capacity that should be occupied in the planning condition.
13. Units or capacity that allow the required demand after the chosen failure event.
14. Behavior such as activity, sessions, request frequency and seasonal mix can change independently.
15. Pool limits control maximum reservations and connections; modeled active mean measures occupancy within a chosen window.

## Calculations

16. 12 requests/s.
17. 50 reads and 10 writes. 10 missed reads and 10 writes give 20 origin requests/s.
18. 3 × 86,400 × 10 × 500 = 1,296,000,000 B.
19. 108,000 B/s and 0.864 Mbit/s before headers or other traffic.
20. Each survivor contributes 9 RPS. Round 33/9 up to four, provision five.

## Architecture analysis

21. Use endpoint-specific fan-out, count writes separately, and plan origin versus database demand at their distinct boundaries.
22. Datastore write availability, capacity of dependencies, reachability, recovery/data objectives and end-to-end SLI.
23. Measure actual resident and peak usage including allocator and overhead, and budget supported free space and eviction headroom.
24. Simultaneous network ingress/egress, storage free space, write or compaction I/O, CPU, memory and business impact on the live service.
25. Steady workers, rollout surge, autoscaling maximum, background jobs, failover placement and explicitly reserved clients.

## Debugging

26. 864,000/1,440 gives per minute. Divide by 60 again for 10/s.
27. Use four copies when three replicas are in addition to the original.
28. Apply 1−0.75 to the eligible read rate and keep unaffected writes separate.
29. Active mean and allocated/open connections answer distinct questions. Inspect pool allocation, active holders, waits and surge periods.
30. Use 1.2² = 1.44 for two annual periods.

## Scenario design

31. Start with a plausible scope and bounded DAU, sessions and traffic profile. Capture units and assumptions, then replace high-impact guesses with representative telemetry.
32. Calculate baseline and cold origin rates. Evaluate survivor capacity, cache recovery and controlled admission, then rehearse deterministic failures or representative load.
33. Estimate rate by periods or integrate against a sliding retention window, include indexes, copies, logs and cleanup lag, and use observed data footprints.
34. Test representative request rate, mix, latencies and saturation on known resources. Include warmed and cold conditions and record target constraints and throughput.
35. Estimate compounded demand across regions, compare active and allocated pools under surge and outage, and document queue, occupancy and reserved administrative access conditions.
