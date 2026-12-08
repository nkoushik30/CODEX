# Software Quality and Performance

Quality is fitness for a defined use under functional and operational constraints: correctness, reliability, security, accessibility, maintainability and performance. Make quality attributes measurable through scenarios and service objectives rather than vague adjectives.

## Performance engineering

Start with a workload model and user-facing latency/throughput objective. Measure end-to-end latency and tail percentiles; averages hide queueing and outliers. Profile representative production-like data before optimizing. Distinguish CPU, allocation/GC, lock contention, I/O, database and network costs. Use warmup-aware JVM benchmarks (JMH) for microbenchmarks and production telemetry/load tests for service behavior. Avoid inferring system performance from one local test. Optimize the bottleneck and re-measure under the same workload.

## Reliability and quality controls

Use budgets for latency, error rate, resource use and availability. Load/stress/soak tests answer different questions: capacity, overload behavior and long-run leaks. Test graceful degradation, backpressure, timeouts and recovery. Security and accessibility checks belong in release criteria. Code review/static analysis help but do not replace runtime evidence. Establish baselines and regression thresholds with variance-aware policy.

## JVM measurements

JIT warmup, GC, CPU scaling and environment noise affect measurements. Report JDK/flags/hardware, input distribution, sample count, warmup and measurement method. p95/p99 need enough observations and stable sampling. JFR and profilers can expose allocation and CPU hotspots; profiling itself adds overhead. References: [JMH](https://openjdk.org/projects/code-tools/jmh/), [JFR](https://docs.oracle.com/en/java/javase/21/jfapi/), [Google SRE: monitoring](https://sre.google/sre-book/monitoring-distributed-systems/), [OWASP ASVS](https://owasp.org/www-project-application-security-verification-standard/).

The lab computes nearest-rank percentiles from a supplied sample. It is a statistics helper only and does not measure a JVM, workload or production latency.
