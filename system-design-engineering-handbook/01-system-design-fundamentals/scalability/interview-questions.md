# Scalability interview bank

| # | Question | Short answer and reasoning | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | Define scalability. | Ability to meet service measures as work grows under stated conditions. | Say more hardware alone. | Which workload grows? |
| 2 | Throughput versus offered load? | Completed work versus attempted arrivals. | Report attempted rate as capacity. | How count rejects? |
| 3 | Scale up versus scale out? | Increase resource per instance versus add instances and divide work. | Treat as equivalent under shared state. | Which can help lock saturation? |
| 4 | What is elasticity? | Adjust capacity over time as demand changes. | Assume replica creation is instantaneous. | How handle cold startup? |
| 5 | What is stateless request handling? | Any suitable healthy process can handle request using needed inputs/shared authority. | Assume app has no caches or memory. | What goes into a shared store? |
| 6 | Why can sticky sessions hurt? | They constrain balance and replacement. | Assume global fairness from even host count. | How does failure affect the session? |
| 7 | What is a bottleneck? | A limiting stage/resource under observed workload. | Look only at CPU. | Which metric observes pool waits? |
| 8 | Why can app replication fail to improve throughput? | A shared path stage can already cap work. | Multiply every service rate by replica count. | Give arithmetic example. |
| 9 | How calculate a path bound? | Minimum stage throughput in compatible units across stages. | Mix ops/s and requests/s. | What if two DB calls per request? |
| 10 | Why size DB connection pools globally? | Replica count multiplies aggregate configured sessions. | Fit per-node cap and ignore fan-out. | What happens on failover? |
| 11 | When help read replicas? | Eligible reads can use independent copies with tolerated lag. | Route write validation to stale state. | How implement read-your-writes? |
| 12 | Why does hot storage key remain hot? | Routing concentrates its share under a fixed partition mapping. | Think adding buckets moves one key across many writers. | When can data model split key? |
| 13 | How estimate skewed partition capacity? | For nonzero shares, min `capacity/share`. | Add all capacities unconditionally. | What if routing changes? |
| 14 | What limits group consumer parallelism? | Partition assignments for that consumer group. | Nine workers on three partitions gives nine active fetchers. | What happens to ordering after repartition? |
| 15 | What role does cache scale-out play? | Distributes distinct keys and memory; hot-key and origin limits remain. | Count hit rate alone while eviction floods authority. | Test failure or stampede. |
| 16 | Model a backlog under burst. | Arrival above ready completion accumulates until capacity, deadline or shed. | Count starting instances as available. | When do old queued items drain? |
| 17 | Why put a queue cap? | Bound waiting work and known failure shape. | Guarantee latency solely with cap. | Which age metric would you use? |
| 18 | What is Amdahl's law? | Fixed workload ideal speedup `1/(s+(1-s)/n)`. | Apply to different workload sizes automatically. | Derive limiting speedup. |
| 19 | Amdahl efficiency? | Speedup divided by worker count under fixed work. | Confuse speedup and utilization. | Discuss cost curve. |
| 20 | Why may too many replicas hurt? | Connection, coordination, imbalance and transient load can increase. | Assume no overhead. | What test shows the reversal? |
| 21 | What input makes an autoscaler react? | A selected measured signal and explicit target with bounded scaling policies. | Assume every controller measures the same metric. | Which metrics for queued work? |
| 22 | What is readiness? | Eligibility to receive work now. Desired or running isn't always ready. | Route traffic on container existence. | What about data warmup? |
| 23 | How avoid scaling oscillation? | Use appropriate target, hysteresis/stabilization, rate limits and measured delay. | Immediately undo capacity with transient dips. | How account for load shedding? |
| 24 | What supports a real capacity claim? | Reproducible measured load, environment, work completed, latency and failure counts. | Use a simulation as benchmark evidence. | Include cold and warm runs. |
| 25 | Scale while keeping correctness? | Define authority, freshness, retry and partition transition. Test them alongside load. | Count speed and ignore duplicates. | Test temporary ownership changes. |
