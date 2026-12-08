# Scalability across computation, state and load

**Prerequisites:** [performance and capacity vocabulary](../phase-study.md) and [requirements engineering](../requirements-engineering/theory.md). **Outcome:** connect a change in workload to a capacity limit and scale the limiting resource without losing the system's correctness or recovery promises. All rates in this chapter are fictional inputs or model outputs. Real sizing requires measured traffic, resource ceilings, failure behavior and costs.

## What does it mean to scale?

Scalability asks how a system continues meeting a defined objective as work grows. More users, larger objects, more distinct keys and a tighter latency target can demand different changes. Throughput measures completed work per unit time; offered load includes what clients attempt. A service can finish more work while allowing its percentiles to degrade or dropping requests. Decide whether the target is admission capacity, completed requests, latency, quality or a combination. Record conditions such as request mix, peak window, cache hit rate and failure budget. Without them a scaling ratio cannot be compared across systems.

Vertical scaling, or scale-up, increases resources for a machine or process, such as CPU, memory or disk throughput. It suits workloads with a large shared state component or a useful resource upgrade path. It faces maximum sizes, cost curves and potential bigger failure impact per instance. Horizontal scaling, or scale-out, adds instances and distributes work. It can improve throughput and failure isolation when requests split cleanly. It adds routing, coordination, data movement and failure modes. Elasticity is the ability to adjust capacity over time in response to demand, rather than a guarantee that scaling is instant. Warm-up, image pull, readiness and connection establishment create delay between changing desired replicas and receiving throughput. Downscaling also needs time for drain and a policy against oscillation.

## Stateless and stateful roles

An application replica is stateless with respect to a request if any healthy instance can handle it using authoritative shared state or request context. It still has process memory, local metrics and caches. Do not confuse those with durable business context. Sticky sessions can reduce some shared reads but create imbalance and failover behavior. Moving sessions to a shared store makes app replicas easier to replace but can move the bottleneck to the session store. State needs explicit ownership: primary or leader, partition, replicas and the mutation policy. App scale-out cannot safely replace an atomic state boundary. If two reservation replicas independently reserve the final copy using separate mutable caches, more app capacity makes the race easier to hit.

In a distributed application, requests cross failure and latency boundaries. A shared DB can remain a bottleneck while independent edge calls increase. Timeouts without retry policy can multiply offered work, and synchronization across partitions can dominate coordination. Split traffic only where data and product contracts allow. Service granularity, replica placement and consistency must fit the same request path and failure domain. Add observability at the boundary that decides admission and at the boundary that confirms state.

## Scale the stages in order of evidence

| Stage | Useful approach | Verify the moved bottleneck and correctness cost |
|---|---|---|
| App servers | Stateless replicas, measured worker and connection limits, readiness, balanced routing. | Compare completed throughput, CPU, queued work and downstream connections under same offer. Uniform request count can still be uneven work. |
| Database | Query and index improvements, larger robust instance, read replicas where freshness allows, partitioned writes when warranted. | Inspect lock waits, pool exhaustion, per-query costs, replication lag and read-after-write behavior. A replica is not another writable leader by default. |
| Storage | Split objects or tenants across partitions, use tiering, parallel transfers or bandwidth upgrades. | Measure bytes, IOPS, tail delay, skew and recovery. Test movement, retention and low remaining headroom. |
| Message queue | Partition ordered work by key, add consumers within parallel limits, cap outstanding or poison-message retry load. | Watch oldest pending age and lag by partition. In Kafka consumer groups, parallel work per group is bounded by its partitions for assigned processing. Adding consumers cannot split one hot partition safely by itself. |
| Cache | Distribute keys, add memory where eviction hurts, tune TTL and prevent hot item rebuild storms. | Check hit/miss and memory per shard, hot-key QPS, freshness and origin load during eviction or failure. Scale-out distributes distinct keys, not one key automatically. |
| Ingress and external calls | Enforce quotas, deadlines and overload responses at a stable edge. | Record success, rejection, latency and retry overhead separately. Upstream capacity does not enlarge quotas or dependency pools. |

Suppose two app replicas each complete 55 requests/s under a specific representative workload, and a database path can sustain 240 operations/s. Each incoming request needs two operations, so the modeled upper limits are app 110 and DB 120 requests/s. Six replicas raise the app model to 330, but the path remains limited to 120, just 9.1% better than 110. That is planning arithmetic. Real behavior can be lower because of locks, skew, pool waiting, scheduling, caches and request mix. If replicas start 20 database connections each against a shared budget of 100, six replicas may attempt 120 connections. Choose shared budgets and verify pool admission; otherwise app scale-up can actively reduce availability.

For evenly loaded independent partitions, total planned throughput can approach the sum. If a partition can serve `c_i` requests/s and gets share `f_i`, a workload `R` requires `R × f_i <= c_i`. Thus the modeled bound is `min(c_i/f_i)` over nonzero shares. With three 60/s partitions receiving 75%, 12.5% and 12.5%, the first saturates at `60/.75 = 80/s`, far below the sum of 180/s. Sharding a collection of keys can help distribute many independent signals, but one entity with a 75% share needs a policy such as single-writer admission, read caching with explicit staleness, a data model allowing subdivided work, or altered workload allocation. Preserving order, transactions and replica repair can restrict the options.

## Amdahl's law and diminishing returns

For a fixed-size computation, approximate original runtime as 1. If `s` is serial and `1−s` divides evenly among `n` workers without overhead, runtime is `s + (1−s)/n`, and speedup is `S(n) = 1 / (s + (1−s)/n)`. For `s=0.2`, four workers give `1/(.2+.8/4)=2.5×` and eight give `1/(.2+.8/8)=3.33×`. Infinite ideal workers approach `1/s=5×`. Efficiency at eight is approximately `3.33/8 = 41.7%`. Adding real coordination can lower speedup, even below a smaller configuration. For `s=0` the ideal becomes `n`, and for `s=1` no improvement is predicted.

This is a fixed-work model. Applying it directly to a horizontally scaled web request fleet is wrong when throughput consists of many parallel independent requests or when data volumes and request mix change with worker count. Use fixed-work Amdahl for a well-defined job, then identify request path capacity, partition share, queueing and overhead separately for multi-request operations. Compare marginal benefit to cost. Moving a bottleneck can be the right decision if growth continues, but scale changes should have measured goals and rollback signals.

## Elasticity and backlog under a burst

```mermaid
flowchart LR
  I[Offered traffic] --> Q[Bounded admission and queue]
  Q --> A[Ready app replicas]
  A --> D[Database and shard quotas]
  I --> C[Metric sampling and scaling controller]
  C --> P[Starting replicas]
  P -->|Readiness after a delay| A
  Q -->|Overflow| S[Explicit shedding]
```

A controller compares a current signal with a target, subject to minimum and maximum scale, update interval, tolerance and policy. Kubernetes HPA commonly uses a relation such as `ceil(current replicas × current metric / target metric)` for a particular metric arrangement, with special handling for missing metrics and not-ready pods. This chapter's [scale lab](lab/scale_lab.py) is deliberately simpler. It requests enough replicas for current offered ingress under a stated constant per-replica rate, counts already-starting replicas, admits queue entries and skips scale-down. It is a discrete one-second model with no network or database. It cannot predict queue wait distribution, retry loops, scheduling failures or real percentiles.

At t=0 with 50 arrivals and one ready 50/s replica, all 50 finish. At t=1 arrivals jump to 150 and two more replicas begin starting with two seconds of delay. 50 finish and 100 wait. At t=2, 150 additional arrivals and 100 previous waiters compete for 50 completions. A 120 item queue retains 120 and sheds 80. At t=3 three ready replicas can complete 150 but a sustained 150/s arrival does not erase the prior queue. Only spare capacity drains it. The test proves conservation: `Σarrivals = Σcompleted + Σshed + final backlog` when starting backlog is zero. If the user contract requires fast response, waiting behind a long queue may already violate it. Define overflow response, deadline, admission fairness and client retry rule together. Pre-scale for planned peaks, or reduce startup time and use a bounded queue and headroom where possible.

## Verify with staged experiments

Begin with a baseline mix. Run representative offers from below capacity through increasing load until failures, bounded queues or tail delays reveal the knee. Record warm-up, test duration, lower-layer protection and hosted environment. Examine throughput, end-to-end percentiles, saturation, wait age, error rate and downstream load. Keep repeatability and fresh instance startup separate from steady-state measurements. Check correctness while scaling and exercise one dependency failure or unavailable replica. Compare cost per useful completed operation and recovery. Never claim a benchmark from the Python outputs.

In `lab`, run `python scale_lab.py` and `python -m unittest discover -s tests -v`. Then try the [guided and independent exercises](practical-tasks.md) and [engineering scenarios](scenarios.md).

## KEY NOTES FOR REVISION

- Scale the constrained work, not just the visible front end. Read throughput, latency and errors together.
- Elasticity involves startup, metric and drain time. Requested replicas are not ready capacity.
- Use an explicit authority for state and test the consequences of replication or partitioning.
- Calculate per-stage and per-partition limits with stated units and routing assumptions.
- Amdahl describes fixed-work ideal speedup and diminishing returns, not a server benchmark.
- A bounded queue changes what is admitted, and backlogs drain only when the completion rate exceeds new arrivals.

## Sources

Verified on 2026-12-08 with [Kubernetes HPA algorithm and stabilization](https://github.com/kubernetes/website/blob/release-1.34/content/en/docs/tasks/run-application/horizontal-pod-autoscale.md), [PostgreSQL high availability and replication](https://github.com/postgres/postgres/blob/REL_17_STABLE/doc/src/sgml/high-availability.sgml), [Kafka consumer groups and assignment](https://github.com/apache/kafka/blob/3.9.1/clients/src/main/java/org/apache/kafka/clients/consumer/KafkaConsumer.java), and [Redis Cluster specification](https://github.com/redis/redis-doc/blob/master/docs/reference/cluster-spec.md). Direct AWS EC2 Auto Scaling documentation returned HTTP tunnel 403. The Amdahl calculation was derived and verified locally against its fixed-work assumptions. [Original Amdahl publication](https://doi.org/10.1145/1465482.1465560)
