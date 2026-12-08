# Caching Strategies

Caching strategy determines where reads/writes flow and which component owns freshness. Cache-aside, read-through, write-through, write-around and write-behind have different consistency and failure behavior. Choose one deliberately, define invalidation and origin protection, then measure under realistic request and update patterns.

## Read paths

Cache-aside lets the caller load on miss and populate. Read-through delegates loading to the cache layer. Write-around avoids caching every write and may suit one-time values. Negative caching can protect origin from repeated misses but must expire/invalidate quickly. Request coalescing prevents many identical misses from stampeding the origin.

## Write paths

Write-through updates source and cache as part of the write path, but failure ordering must be defined. Write-behind acknowledges before source persistence and needs durable queuing, ordering, retry and reconciliation; it risks acknowledged data loss. Invalidation after source commit can be lost, so use versioned keys, outbox-driven invalidation or short bounded stale windows. Multi-region cache consistency requires explicit conflict/freshness policy.

## Operations and choice

Estimate hit rate, origin load, update frequency, staleness tolerance, key cardinality, value size and eviction behavior. A cache outage must not overload the origin; cap concurrency and retries. Monitor stale values, invalidation lag, hit/miss, eviction, origin saturation and cache errors. The local fixture models cache-aside using a dictionary and injected loader; it does not cover distributed coherence. References: [AWS caching strategies](https://docs.aws.amazon.com/whitepapers/latest/database-caching-strategies-using-redis/caching-patterns.html), [Azure cache-aside](https://learn.microsoft.com/en-us/azure/architecture/patterns/cache-aside).
