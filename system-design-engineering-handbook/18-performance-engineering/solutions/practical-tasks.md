# Performance Engineering practical task solutions

1. **Solution:** Define user-facing throughput/latency/error/quality target and representative workload/capacity conditions.
2. **Solution:** Measure end-to-end and stage breakdown, resource saturation and sample shape to identify bottleneck.
3. **Solution:** Correlate request rate/errors/duration with CPU/memory/queue/network/DB saturation.
4. **Solution:** Create open/closed workload model, ramp, duration, data realism, warmup and stop criteria.
5. **Solution:** Capture histogram with sample counts and cohort under steady and burst load.
6. **Solution:** Compare arrival/service rates and queue age at each stage; avoid only increasing worker count.
7. **Solution:** Inspect execution plan/index, row count and lock/connection pressure before denormalizing.
8. **Solution:** Measure hit rate, freshness, invalidation, backend load and p95/p99 before/after.
9. **Solution:** Estimate input growth/time/memory and use representative maximum-size input.
10. **Solution:** Load test N-1/resource saturation, autoscale delay and failure conditions under target.
11. **Solution:** Run controlled A/B with same hardware/data/request distribution and confidence analysis.
12. **Solution:** Prioritize largest measured bottleneck, test correctness and preserve maintainability.
