# Cache Eviction Algorithms

Eviction policy decides which entries leave when a bounded cache reaches capacity. LRU uses recent access, LFU uses frequency, FIFO uses insertion order, random chooses uniformly, and TTL expiration follows freshness deadlines. Policies approximate future value from past observations and can fail under scan workloads, phase changes or skew. Admission policy also matters: not every item should enter the cache.

## Policy tradeoffs

LRU adapts to recency but scans can evict a hot working set. LFU preserves frequent entries but stale popularity can persist; aging/decay helps. FIFO is simple but ignores access. Random has low bookkeeping and can work as a baseline. TTL bounds freshness but expiration may cause synchronized miss bursts. TinyLFU-style admission compares a candidate against resident popularity to resist one-hit pollution. Real engines combine policies and account for metadata/expiration.

## Capacity and workload evaluation

Measure hit ratio by request class, origin cost, memory overhead, eviction rate, stale data and latency under representative traces. Test warmup, scans, bursty hot sets, skew and phase shifts. Entry-size limits and metadata count matter as much as key count. Eviction may occur before TTL under memory pressure. Never treat a local policy simulation as proof of Redis/production behavior. This lab implements deterministic LRU for educational traces. References: [Redis eviction policies](https://redis.io/docs/latest/develop/reference/eviction/), [TinyLFU paper](https://arxiv.org/abs/1512.00727).
