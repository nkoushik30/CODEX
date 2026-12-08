# Software Quality and Performance practical task solutions

1. **Expected approach:** Name workload, percentile, time window, hardware and latency/throughput target.
2. **Expected approach:** Profile representative trace and separate CPU, allocation/GC, lock, IO, DB and network costs.
3. **Expected approach:** Use JMH for JVM microbenchmarks and load/production telemetry for service outcomes.
4. **Expected approach:** Use enough samples and stable workload; report window/count and tail distribution.
5. **Expected approach:** Load checks expected capacity; stress explores saturation/failure behavior.
6. **Expected approach:** Run sustained workload and watch memory, threads, queues and GC for leaks.
7. **Expected approach:** Compare repeated baseline under same environment with variance-aware tolerance.
8. **Expected approach:** Use JFR/profiler and allocation rate evidence before optimizing object creation.
9. **Expected approach:** Bound queues, apply backpressure/timeouts and verify recovery after load falls.
10. **Expected approach:** Record JDK build/flags/GC/hardware and warmup for reproducibility.
11. **Expected approach:** Include automated/static plus manual/targeted boundary checks in release criteria.
12. **Expected approach:** Percentile helper uses provided numbers; it does not benchmark code or service.
