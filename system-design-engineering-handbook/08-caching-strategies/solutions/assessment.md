# Caching Strategies assessment answer key

1. **Expected answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.
2. **Expected answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.
3. **Expected answer:** Concurrent misses for the same key share a single origin load.
4. **Expected answer:** It couples source commit with durable invalidation intent for retry after failures.
5. **Expected answer:** Misses fall through and concurrent retries can overload origin unless bounded.
6. **Expected answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.
7. **Expected answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.
8. **Expected answer:** Concurrent misses for the same key share a single origin load.
9. **Expected answer:** It couples source commit with durable invalidation intent for retry after failures.
10. **Expected answer:** Misses fall through and concurrent retries can overload origin unless bounded.
11. **Expected answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.
12. **Expected answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.
13. **Expected answer:** Concurrent misses for the same key share a single origin load.
14. **Expected answer:** It couples source commit with durable invalidation intent for retry after failures.
15. **Expected answer:** Misses fall through and concurrent retries can overload origin unless bounded.
16. **Expected answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.
17. **Expected answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.
18. **Expected answer:** Concurrent misses for the same key share a single origin load.
19. **Expected answer:** It couples source commit with durable invalidation intent for retry after failures.
20. **Expected answer:** Misses fall through and concurrent retries can overload origin unless bounded.
21. **Expected answer:** A write updates source and cache as part of the synchronous write strategy, with explicit failure ordering.
22. **Expected answer:** Source persistence is delayed, so acknowledged writes can be lost or reordered without durable machinery.
23. **Expected answer:** Concurrent misses for the same key share a single origin load.
24. **Expected answer:** It couples source commit with durable invalidation intent for retry after failures.
25. **Expected answer:** Misses fall through and concurrent retries can overload origin unless bounded.
26. **Expected answer:** Miss loads source, populates bounded cache, hit returns cached value; define invalidation and stale window.
27. **Expected answer:** Define write ordering/failure semantics and ensure source/cache consistency behavior is explicit.
28. **Expected answer:** Require durable queue, ordering, retries, dedupe, monitoring and reconciliation because source write is delayed.
29. **Expected answer:** Share one in-flight load per key with bounded waiters; handle cancellation/error and prevent lock leaks.
30. **Expected answer:** Set staleness budget and randomize expiry; serve stale only for allowed data while refresh is bounded.
