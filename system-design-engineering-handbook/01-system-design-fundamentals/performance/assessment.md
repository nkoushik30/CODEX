# System performance assessment

Attempt all sections before checking the [reference answers](solutions/assessment.md). Label estimates and model outputs so they cannot be confused with measurements.

## Concepts

1. Define latency within a measurement boundary.
2. Separate offered, admitted, finished and successful work.
3. Explain difference between payload and link bits/s.
4. Explain why RPS, QPS, and TPS differ.
5. Distinguish response time, processing time and CPU time.
6. Why can't arbitrary host timestamps be subtracted to get network latency?
7. Distinguish disk service time and disk caller elapsed latency.
8. What does p50 measure under nearest-rank convention?
9. Why can p95 and p99 equal for four samples?
10. Why is averaging p99 across servers wrong?
11. Define utilization and saturation.
12. Why track queue age and count together?
13. State Little's Law and its stable-population assumptions.
14. Explain how timed-out requests affect a success-latency cohort.
15. Describe coordinated omission when measuring a stall.

## Calculations

16. 12 MB at 24 Mbit/s with no overhead: serialization time.
17. In 0.01 s, 4 finished requests each carry 1,000 bytes: payload bitrate.
18. Compute p50, p95 and mean of `[2200,3100,5500,7200]` µs.
19. At 320 requests/s with 20 ms mean queue wait: expected mean queue occupancy in stable flow.
20. For independent calls with 2% chance of exceeding threshold, probability any of five exceeds it.

## Architecture and testing

21. Mark measurement boundaries for client, ingress, queue, app, store and reply.
22. Propose metrics to distinguish slow dependency and saturated app worker pool.
23. Separate offered and actual query counts with retries.
24. Specify a half-open window policy and treatment of a request outliving the window.
25. Design percentile telemetry near a latency target across autoscaled replicas.

## Troubleshooting

26. Success p99 improves during an outage.
27. Disk caller elapsed grows while CPU is not busy.
28. Dashboard treats payload bytes as Mbit/s without unit conversion.
29. Method multiplies per-second arrivals by p99 and claims mean concurrency.
30. A deterministic model result is presented as a service benchmark.

## Design application

31. State workload schedule, warmup and safety criteria for safe local performance validation.
32. Calculate observability fields that prove whether pool utilization and queue saturation diverge.
33. Design instrumentation for timed out requests with a potential late server completion.
34. Design an experiment proving whether tail latency comes from cold setup rather than large transfers.
35. Describe what changes when one dependency is shared by many fan-out requests.

## Practical evidence

Run `performance_lab.py`, then use a partial window and a completed timeout fixture. Explain exact latency units, counts and overlap, showing why no successes does not imply zero latency.
