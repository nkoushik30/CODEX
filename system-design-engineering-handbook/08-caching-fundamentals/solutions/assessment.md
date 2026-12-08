# Caching Fundamentals assessment answer key

1. **Expected answer:** Application checks cache, reads source on miss and populates cache.
2. **Expected answer:** No; expiration enforcement and eviction timing depend on cache implementation.
3. **Expected answer:** Many requests recompute/fetch the same expired/missing key concurrently.
4. **Expected answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.
5. **Expected answer:** Latency, evictions, stale/invalidation errors, memory and origin load.
6. **Expected answer:** Application checks cache, reads source on miss and populates cache.
7. **Expected answer:** No; expiration enforcement and eviction timing depend on cache implementation.
8. **Expected answer:** Many requests recompute/fetch the same expired/missing key concurrently.
9. **Expected answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.
10. **Expected answer:** Latency, evictions, stale/invalidation errors, memory and origin load.
11. **Expected answer:** Application checks cache, reads source on miss and populates cache.
12. **Expected answer:** No; expiration enforcement and eviction timing depend on cache implementation.
13. **Expected answer:** Many requests recompute/fetch the same expired/missing key concurrently.
14. **Expected answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.
15. **Expected answer:** Latency, evictions, stale/invalidation errors, memory and origin load.
16. **Expected answer:** Application checks cache, reads source on miss and populates cache.
17. **Expected answer:** No; expiration enforcement and eviction timing depend on cache implementation.
18. **Expected answer:** Many requests recompute/fetch the same expired/missing key concurrently.
19. **Expected answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.
20. **Expected answer:** Latency, evictions, stale/invalidation errors, memory and origin load.
21. **Expected answer:** Application checks cache, reads source on miss and populates cache.
22. **Expected answer:** No; expiration enforcement and eviction timing depend on cache implementation.
23. **Expected answer:** Many requests recompute/fetch the same expired/missing key concurrently.
24. **Expected answer:** Source persistence is delayed and queued writes can be lost/reordered without durable recovery.
25. **Expected answer:** Latency, evictions, stale/invalidation errors, memory and origin load.
26. **Expected answer:** Read cache, fetch origin on miss, set bounded TTL and define invalidation/stale fallback on writes.
27. **Expected answer:** Choose staleness budget from data semantics and add jitter to spread simultaneous expirations.
28. **Expected answer:** Coalesce concurrent misses or use bounded refresh lock/stale-while-revalidate and protect origin.
29. **Expected answer:** Write-through updates source path synchronously; write-behind risks loss/reordering and needs durable queue/reconciliation.
30. **Expected answer:** Commit source change and reliably publish invalidation/outbox; make cache entry version-aware.
