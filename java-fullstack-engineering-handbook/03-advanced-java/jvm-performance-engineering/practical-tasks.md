# JVM performance practical tasks

1. Define a p99 latency SLI and sampling window.
2. Explain why heap max differs from process/container memory.
3. Capture a JFR recording under a representative request workload.
4. Find an allocation hotspot and test whether reducing it changes GC/latency.
5. Design a JMH benchmark with warmup, forks, stable input and anti-dead-code measures.
6. Compare cold-start and steady-state behavior.
7. Inspect GC logs and correlate pauses with request percentiles.
8. Distinguish allocation pressure from retained-object leak.
9. Profile CPU and distinguish application work from lock/IO wait.
10. Validate a cache change for hit ratio, staleness, memory and tail latency.
11. Propose a one-variable tuning experiment and rollback criteria.
12. Report benchmark environment and uncertainty.
