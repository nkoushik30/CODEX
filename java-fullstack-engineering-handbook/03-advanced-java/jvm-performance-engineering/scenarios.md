# JVM performance scenarios

## JVM-01 · P99 spike after deploy
Throughput is unchanged but p99 rises. Compare compilation, allocation, GC, locks and dependency timing.

## JVM-02 · Container OOM under healthy heap
Heap graphs look stable but process restarts at memory limit. Enumerate native and cgroup contributors.

## JVM-03 · Faster microbenchmark, slower service
A microbenchmark improves while end-to-end latency worsens. Find measurement and contention gaps.

## JVM-04 · Allocation optimization regresses behavior
Object pooling lowers allocations but increases retained heap and contention. Define decision evidence.

## JVM-05 · Startup regression
Cold-start latency regresses after adding classpath scanning and JIT warmup. Measure components and deployment requirements.
