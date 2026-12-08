# Distributed Caching

A distributed cache shares data across processes and can reduce origin load, but it introduces network failures, replication lag, routing, serialization and consistency choices. This chapter covers partitioning, consistent hashing, replication, cluster failover, multi-region topology, hot keys, client behavior and cache/source-of-truth boundaries.

## Partitioning and replication

Partitioning spreads keys across nodes; hash slots or consistent hashing reduce remapping when membership changes. Virtual nodes can smooth distribution but do not eliminate skew or hot keys. Replication improves availability/read scale but may be asynchronous and stale. Failover can lose acknowledged writes depending on topology and acknowledgement policy. Multi-key operations may require co-location and therefore constrain key design.

## Failure behavior and client design

Set connection/command timeouts, bounded retries with jitter, circuit-breaking/load shedding and safe fallback. A cache outage can stampede the source; coalesce misses and cap origin concurrency. Define stale-read tolerance per data. Cache data is usually reconstructible, but cache loss must not violate durable business invariants. Monitor per-node memory, latency, evictions, replication lag, slot imbalance, failover events and client pool saturation.

## Security and consistency

Use network isolation, TLS, ACLs, key namespaces and carefully scoped credentials. Protect against cross-tenant keys and serialization risks. Define invalidation/rebuild strategy and source-of-truth behavior. The local consistent-hash ring helper shows deterministic routing only; it is not a cluster client and does not model replication or failover. References: [Redis Cluster specification](https://redis.io/docs/latest/operate/oss_and_stack/reference/cluster-spec/), [AWS caching strategies](https://docs.aws.amazon.com/whitepapers/latest/database-caching-strategies-using-redis/caching-patterns.html).
