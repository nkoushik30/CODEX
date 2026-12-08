# JVM performance engineering

JVM performance work starts with a user-visible symptom and evidence, not speculative tuning. Latency, throughput, allocation, memory retention, CPU, I/O and tail behavior are related but distinct. This Java 21 chapter explains heap and native memory, garbage collection, JIT compilation, warmup, profiling, JFR, benchmarking, latency distributions and safe optimization workflow. The fixture calculates nearest-rank percentiles from synthetic timings; it does not measure a JVM.

## Runtime and memory behavior

Java objects are allocated on heap conceptually, but escape analysis and JIT optimization can change physical allocation behavior. Garbage collectors reclaim unreachable objects; collection pauses and concurrent work depend on collector, heap, allocation rate and workload. A memory leak is retained reachable data, not merely high allocation. Process memory also includes metaspace, thread stacks, direct buffers, code cache and native libraries. Heap max is not a container memory budget.

JIT compilers profile and optimize hot code, so startup and steady-state behavior differ. Warmup, tiered compilation, deoptimization and class loading make short timing runs misleading. A microbenchmark must avoid dead-code elimination and constant folding, use JMH forks/warmup and realistic inputs, and report environment and variance. Do not infer whole-service throughput from one method's nanoseconds.

## Measure before changing

Define the SLI and baseline: percentile latency, throughput, CPU, allocations/op, GC pauses, queueing, error rate and resource limits. Use Java Flight Recorder and an appropriate profiler to attribute CPU and allocation; correlate with thread dumps, GC logs and OS/container metrics. Sampling profiles are estimates, not exact accounting. Measure under representative load, including warm and cold paths and realistic data distributions.

Reduce algorithmic complexity and unnecessary work before low-level tuning. Pooling may increase retention or contention. Caching requires invalidation and bounded memory. GC flags depend on JDK and workload. Change one variable at a time, retain rollback, and verify correctness, p95/p99, resource headroom and failure behavior. Benchmark on the deployed JDK and container limits.

The percentile fixture sorts synthetic finite observations and applies nearest-rank indexing. Three checks cover boundaries and invalid input. It is a statistics helper, not a measurement of JVM or production behavior. [JMH](https://openjdk.org/projects/code-tools/jmh/), [JFR](https://docs.oracle.com/en/java/javase/21/jfapi/), [Java GC tuning guide](https://docs.oracle.com/en/java/javase/21/gctuning/).
