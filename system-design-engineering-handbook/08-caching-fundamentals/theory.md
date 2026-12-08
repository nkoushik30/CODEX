# Caching Fundamentals

A cache stores derived or duplicated data to reduce latency, load or cost. Cache design is a consistency and failure decision, not only a speed optimization. This chapter covers cache-aside, read-through, write-through, write-behind, TTL, invalidation, eviction, stampede control, negative caching, key design, cache hierarchy and observability.

## Placement and consistency

Local in-process caches are fast but isolated per instance and reset on restart. Distributed caches share entries but add network, serialization, availability and consistency concerns. Cache-aside leaves the application responsible for misses and invalidation; write-through updates cache with the source; write-behind delays source persistence and risks loss unless durable. Choose from source-of-truth and staleness requirements.

## Lifecycle and failure

TTL bounds staleness only when source changes are reconciled; expiration is not exact scheduling. Invalidation after writes can fail or reorder. Versioned keys, outbox invalidation, bounded stale windows and fallback policies reduce risk. Stampedes occur when many misses recompute the same key; use request coalescing, jittered TTLs, stale-while-revalidate or bounded refresh locks. Negative caching needs short TTL and explicit behavior for newly created values.

## Security and observability

Namespace keys, bound entry size/cardinality and prevent user-controlled key injection. Do not cache sensitive responses without identity-aware keys and appropriate encryption/access policy. Track hit/miss ratio, latency, evictions, stale/invalidation failures, memory and origin load. A high hit rate does not prove correct values. The local TTL helper models expiration only; it is not a distributed cache. References: [AWS caching strategies](https://docs.aws.amazon.com/whitepapers/latest/database-caching-strategies-using-redis/caching-patterns.html), [Redis eviction](https://redis.io/docs/latest/develop/reference/eviction/).
