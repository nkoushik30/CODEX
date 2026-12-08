# System Design Step 7: Scale the Design

Scale incrementally against measured bottleneck and workload shape. Vertical scaling increases resources on a node; horizontal scaling adds instances/partitions. Stateless compute can often scale horizontally, while data state, hot keys, coordination and downstream quotas constrain throughput. Design for graceful overload and recovery, not only peak benchmark.

## Compute and traffic

Use load balancing with health, draining, zone awareness and connection behavior. Autoscaling signals should reflect useful demand/saturation and include warmup/cooldown, min/max and downstream caps. Queueing buffers bursts only for bounded time/storage. Admission control, rate limits and load shedding protect capacity. Cache repeated reads with explicit freshness, tenant key and invalidation; CDN for eligible edge content. Batch requests/DB writes where semantics permit. Avoid unbounded fanout and retry multiplication.

## Data scale

Read replicas increase read capacity but add replication lag. Partition/shard by access pattern and distributed key; account for hot partition, cross-shard query/transaction, rebalancing and recovery. Denormalized/read models reduce joins at synchronization cost. Consistent hashing may reduce movement but does not solve skew by itself. Separate hot/cold/archive tiers based on access and retrieval objectives. Precompute heavy aggregations only with freshness and rebuild strategy.

## Validation

Model bottleneck with QPS, concurrency, storage, bandwidth, resource utilization and queue wait. Load test production-like distribution, key skew, cache hit, payload and failure. Test scaling behavior, not only maximum throughput: p95/p99, errors, cost, recovery and data consistency under node/AZ loss. Add capacity headroom and failure reserve. Record what moved as scaling changed and revisit architecture when evidence changes.

## References

- [Google SRE: handling overload](https://sre.google/sre-book/handling-overload/)
- [AWS Well-Architected Performance Efficiency](https://docs.aws.amazon.com/wellarchitected/latest/performance-efficiency-pillar/welcome.html)
- [Consistent hashing paper](https://www.cs.princeton.edu/courses/archive/fall09/cos518/papers/chash.pdf)
