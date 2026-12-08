# Caching strategies, eviction and freshness

A cache substitutes a cheaper copy for some reads. Identify the data authority and scope keys by every dimension affecting response, including tenant and locale when applicable. Cache-aside loads from authority on miss and typically invalidates after commit. A stale refill can race with invalidation and repopulate old data. Versioned values or compare-and-set invalidation can narrow the race. Write-through updates cache in the write path, while write-behind introduces deferred durability and ordering questions. Time-to-live bounds cache residence under defined behavior. It does not prove cached content is fresh at every read.

LRU approximates recency, LFU favors reuse frequency, FIFO ignores reads and random eviction is inexpensive. Use policy matched to workload and observe hit rates, origin volume and stale behavior. A small number of hot keys can overload one shard even when global hit rate is high. A miss storm arises when many requests recompute the same value. Single-flight per key, randomized expiry and bounded stale serving can reduce the surge. Redis enforces its chosen policy at configured memory, and mixed persistent and cache workloads merit a separate memory design.

## Interview and revision

Walk through a writer invalidation racing with a reader refill. Name the version, expiry and ordering evidence that your solution needs.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [Redis 7.2 eviction and configuration](https://raw.githubusercontent.com/redis/redis/7.2/redis.conf)
