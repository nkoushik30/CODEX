# Load Testing

Load testing measures system behavior under a specified offered workload. Test conclusions are conditional on generator, environment, data, request mix, warm/cold state and duration. Distinguish expected-load validation from stress, spike, soak and failover experiments.

## Workload design

Define users/concurrency or arrival-rate model, request mix, payload sizes/skew, think time, retries, cache state and peak/burst. Open-loop generators maintain scheduled demand; closed-loop clients reduce offered load as latency grows and can exhibit coordinated omission. Record offered and achieved rates. Warm up separately and ensure generator is not the bottleneck.

## Measurement and safety

Capture latency distributions with sample counts, throughput of successful useful work, errors, queue depth/age, CPU/memory/network/DB/GPU saturation and cost. Test cold/warm cache, writes, long payloads, N-1 failure and recovery. Set ramp/sustain/spike/stop conditions and protect data/production with isolated scope, approval, on-call and abort criteria.

## Analysis

Check histogram/clock/sample validity, client bottlenecks, queue drain and autoscaling delay. Report exact environment, version, offered load, confidence and exclusions. Optimize measured bottleneck and rerun same workload; synthetic test does not exactly predict production.

## References

- [k6 load testing](https://grafana.com/docs/k6/latest/)
- [wrk2 coordinated omission](https://github.com/giltene/wrk2)
- [Locust](https://docs.locust.io/)
- [Google SRE Workbook: Load Testing](https://sre.google/workbook/handling-overload/)
