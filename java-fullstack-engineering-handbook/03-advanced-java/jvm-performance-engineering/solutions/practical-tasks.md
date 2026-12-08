# JVM performance practical answers

1. Define percentile, aggregation window, eligible requests and error handling; monitor sample count.
2. Native memory, stacks, direct buffers, metaspace and other processes also consume container limit.
3. Record JDK/runtime settings and representative traffic; analyze allocation, CPU and pauses without sensitive payloads.
4. Change allocation source, then compare allocation rate, GC and latency under same workload.
5. JMH warmup/forks, parameterized realistic data, consumed results, controlled environment and profilers.
6. Separate classloading/JIT/initialization from warmed requests.
7. Align timestamps and request metrics; GC pause can correlate but does not alone prove causality.
8. Allocation rate measures creation; retention/heap dominators show reachable growth.
9. Profile stacks, thread states, monitor and socket waits.
10. Include key, invalidation, memory cap and stale-response behavior alongside hit/latency metrics.
11. State baseline, isolated change, correctness gate, target metrics, headroom and revert threshold.
12. JDK, flags, hardware/container, OS, load, forks, warmup, distribution and variance.
