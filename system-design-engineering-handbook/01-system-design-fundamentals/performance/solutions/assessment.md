# System performance assessment answers

1. An elapsed interval between specified events and clocks, such as start of client request to end of receipt.
2. Offered attempts arrive, admitted work is accepted, finished has recorded final outcomes, successful satisfies outcome policy.
3. Payload goodput is meaningful delivered data. Link bits include headers, setup and sometimes retransmitted bytes.
4. The counts cover separate boundaries. A request can invoke multiple queries and zero or more transactions.
5. Response includes queue and post-work. Processing elapsed can include waits. CPU time only tracks on-CPU execution.
6. Unaligned clocks and instrumentation scope can create inaccurate or negative differences. Use same-clock observations or scoped tracing with understood offsets.
7. Device service is a component. Caller includes queue, filesystem/network, decoding, locking and related work.
8. With nearest rank, the `ceil(.5n)`th sorted sample. Use convention explicitly when n is even.
9. Both ceil ranks can equal n, providing no additional resolution for a tiny cohort.
10. Rank of pooled population depends on all observations/distributions and weights, not per-instance percentile values.
11. Busy capacity fraction vs work held up or throttled on unavailable capacity.
12. One aged work item can already violate a deadline. A large count can also reflect many plausible short waits.
13. `L=λW` for consistent stable flow, observed population and time boundary with finite long-run averages.
14. Keep timed out outcomes and error/exclusion counts separate; do not imply a fast success-only percentile vindicates the service.
15. Client waits for completion before issuing further work, under-sampling arrivals during stalls relative to an independent schedule.
16. 4 seconds for 96 Mbit / 24 Mbit/s.
17. `4×1000×8/0.01 = 3,200,000` bits/s or 3.2 decimal Mbit/s.
18. 3,100 µs, 7,200 µs and 4,500 µs.
19. `320×.020=6.4` mean waiting items, assuming matching steady boundaries.
20. `1−.98^5≈0.09608`, about 9.61% under independence.
21. Use caller elapsed, admission and enqueue, worker wait and service, dependency spans then caller receipt with same-event definition per source.
22. Compare queue time, pool wait, dependency duration, completion rate, CPU and resource pressure, with correlation across stages.
23. Count original requests and attempts separately, count actual queries at the DB timeline, attach retry/correlation fields under low-cardinality metric design.
24. `[start,end)` includes start and excludes end; clipped overlap still contributes occupancy even if arrival or receipt not counted.
25. Use compatible buckets per replica, merge counts with stable latency and request definitions, retain warm/cold context and error cohort sizes.
26. Check timeouts/rejects, denominator and route scope. Success cohort may omit slowed users precisely because they time out.
27. Inspect disk and storage latency, I/O wait/pressure, kernel and connection/lock waits, and per-operation queue lengths.
28. Multiply bytes by 8 and divide bits by elapsed seconds and decimal million for Mbit/s, document payload layer.
29. Use mean elapsed in consistent steady-flow relationship. P99 estimates a tail rank, not W in Little's Law.
30. Report the model with assumptions and run a measured safe local benchmark before making deployment claims.
31. Seed data and offered schedule, bound total rate/window, warmup separately, cap concurrency, record timeouts and abort when resource or integrity safety fails.
32. Record busy workers and configured ready capacity, queue length and oldest age, cycle time, throughput, and pool wait. Check hot partition not hidden by mean.
33. Correlate a stable attempt and outcome identity; observe client timeout and server late completion separately to avoid accidental double-counting while preserving correctness.
34. Compare new versus reused connection with same payload under cold and warm conditions. Time handshake and first byte separately from payload transfer.
35. Tail probabilities are no longer independent by default. One slow dependency can delay many branches and cause correlated outage; measure and bound the shared resource path.
