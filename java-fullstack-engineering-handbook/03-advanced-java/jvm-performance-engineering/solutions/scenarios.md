# JVM performance scenario responses

## JVM-01
Compare same-route trace timing, JFR profiles, compilation/deoptimization, allocations, GC and lock contention between versions. Segment cold/warm and workload; revert if SLO breaches while isolating one change.

## JVM-02
Inspect RSS/cgroup memory, direct buffers, thread stacks, metaspace, code cache, mapped files and page cache; correlate OOM events and native-memory tracking. Heap max excludes these components.

## JVM-03
Microbenchmark omits service queueing, serialization, pools and contention. Validate with representative end-to-end load under deployment limits and tail metrics.

## JVM-04
Compare allocation rate, retained heap, GC, lock waits and p99 across representative concurrency. Pool only if net production objective improves and lifecycle remains bounded.

## JVM-05
Measure classloading, dependency scanning, initialization and compilation separately. Consider build-time indexing/AOT or classpath changes if compatible; balance startup with steady-state throughput and operational target.
