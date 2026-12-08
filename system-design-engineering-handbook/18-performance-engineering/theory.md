# Performance Engineering

Performance engineering starts with a measurable objective and representative workload. Define throughput, latency percentiles, error/quality thresholds, concurrency, payload distribution and environment. Profile before optimizing; a local microbenchmark may not represent end-to-end production behavior.

## Measurement and bottlenecks

Use RED request signals and USE resource signals. Instrument stage latency, queue age, arrival/service rates, CPU/memory, network, storage, locks, DB plans and accelerator wait. Histograms and sample counts expose tail behavior; average latency can hide a harmful p99 regression. Open-loop tests help avoid coordinated omission. Include warmup/cold starts, realistic key skew, data size, writes, retries and failure behavior.

## Optimization method

Find dominant bottleneck and change one factor at a time. Evaluate algorithmic complexity, batching, caching, query plan/index, concurrency, serialization and data movement. More workers may amplify a downstream bottleneck. Cache changes add staleness/invalidation. Confirm correctness and task quality, then compare under same hardware, runtime and workload with repeated runs and uncertainty.

## Capacity and operations

Load/stress/soak tests answer different questions. Test target peak and N-1 headroom, autoscaling delay, overload/backpressure and recovery. Document limits, cost per useful work and rollback threshold. Revisit when workload distribution changes.

## References

- [Google SRE Workbook: Load Testing](https://sre.google/workbook/handling-overload/)
- [wrk2 coordinated omission](https://github.com/giltene/wrk2)
- [USE Method](https://www.brendangregg.com/usemethod.html)
- [Brendan Gregg Systems Performance](https://www.brendangregg.com/systems-performance-2nd-edition-book.html)
