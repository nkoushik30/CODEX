# Scale the Design practical task solutions

1. **Solution:** Add replicas behind healthy load balancer, externalize state and cap dependency concurrency.
2. **Solution:** Compare ceiling, failure isolation, operational overhead and stateful constraints.
3. **Solution:** Identify hot read and explicit freshness/invalidation, authorization and fallback behavior.
4. **Solution:** Use replicas/read model only after checking lag and consistency needs.
5. **Solution:** Choose key based on distribution/order/query and plan hot key/rebalance.
6. **Solution:** Use queue age/concurrency/saturation with bounds, cooldown and downstream cap.
7. **Solution:** Combine admission control/rate limits/load shedding and prioritization.
8. **Solution:** Batch/aggregate/cache or asynchronously process while preserving correctness.
9. **Solution:** Ensure surviving zones can serve required load and avoid correlated scale-out.
10. **Solution:** Use realistic key/tenant payload distribution, not uniform synthetic load only.
11. **Solution:** Measure per-request/storage/transfer cost and idle/failure reserve.
12. **Solution:** State workload, p95/p99, errors, cost, configuration and remaining bottleneck.
