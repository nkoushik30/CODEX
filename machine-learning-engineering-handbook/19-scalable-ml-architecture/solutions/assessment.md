# Scalable ML Architecture assessment answer key

1. **Expected answer:** Distribute data, training or inference across multiple workers/instances.
2. **Expected answer:** Workers process different data shards with synchronized parameter updates.
3. **Expected answer:** Split model computation/parameters across devices.
4. **Expected answer:** Speedup relative to resource increase.
5. **Expected answer:** Gradient/activation synchronization can dominate distributed training.
6. **Expected answer:** Target maximum delay between event and available feature.
7. **Expected answer:** Partition with disproportionate data/load.
8. **Expected answer:** Partition by key, replicate read, cache and monitor hot keys/consistency.
9. **Expected answer:** Bound accepted workload to protect latency/capacity.
10. **Expected answer:** Dynamically combine active sequences to improve inference utilization.
11. **Expected answer:** Attention key/value state grows with sequence length and concurrency.
12. **Expected answer:** One tenant consumes shared resources and harms others.
13. **Expected answer:** Version compatible assets, stage regions, capacity-check and rollback.
14. **Expected answer:** Place compute/storage to reduce transfer/latency and control privacy.
15. **Expected answer:** Raw throughput may include invalid/low-quality predictions.
16. **Expected answer:** Delay until new model-serving capacity is usable.
17. **Expected answer:** Persist training state to resume after failure/interruption.
18. **Expected answer:** Service limit specific to account/region.
19. **Expected answer:** Representative workload, headroom, failure and quality monitoring.
20. **Expected answer:** Control flow limiting upstream load.
21. **Expected answer:** Split workload or dedicate capacity where domain semantics allow.
22. **Expected answer:** Collective operation aggregating values across distributed workers.
23. **Expected answer:** Behavior in tested workload/environment, not arbitrary future load.
24. **Expected answer:** Detect resource imbalance and quality/performance isolation issues.
25. **Expected answer:** Trade-off among quality, latency, capacity and spend.
26. **Expected answer:** Estimate event rates/size, partition key and consumer parallelism; include schema evolution, replay and late data.
27. **Expected answer:** Set p99/freshness/availability, cache/store partitioning, hot key strategy, fallback and tenant quotas.
28. **Expected answer:** Choose data/model parallel, sharding, checkpoint frequency, all-reduce/network and failure recovery based on measured scaling efficiency.
29. **Expected answer:** Model QPS/token/context/concurrency, KV/weight memory, batching, autoscaling delay, GPU quotas and admission control.
30. **Expected answer:** Parallelize independent slices safely, version results and retain deterministic aggregate/holdout policy.
