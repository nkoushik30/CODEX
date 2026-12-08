# Identify Bottlenecks practical task solutions

1. **Solution:** Break down spans/queues by component and correlate with saturation, then profile top contributor.
2. **Solution:** For each resource inspect utilization, saturation and errors.
3. **Solution:** Measure request rate, errors and duration by service/operation.
4. **Solution:** Measure active/idle/waiters, query plan, lock contention, connection limit and downstream.
5. **Solution:** Compare arrival and service rate, lag age, key skew, poison retries and consumer capacity.
6. **Solution:** Profile representative hot path and distinguish CPU work from lock/I/O wait.
7. **Solution:** Measure hit/miss and stale correctness, key skew, capacity and request latency effect.
8. **Solution:** Fix workload, warmup, hardware, data and one variable; record percentiles and errors.
9. **Solution:** Watch next bottleneck and downstream headroom while increasing capacity.
10. **Solution:** Segment metrics by bounded tenant cohort/key hash, avoiding metric cardinality explosion.
11. **Solution:** Run experiment or trace causal path before optimizing.
12. **Solution:** Record baseline, changed resource, measured outcome and remaining constraint.
