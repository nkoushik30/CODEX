# System Design Step 6: Identify Bottlenecks

A bottleneck is the constrained resource limiting throughput or latency for a workload. Identify it from measurements and queueing evidence, not intuition alone. A system may have different bottlenecks by endpoint, time, tenant or failure mode; optimizing one can move pressure elsewhere.

## Method

1. Define user-visible symptom and SLI (latency percentile, errors, throughput, freshness).
2. Trace critical request path, fanout and queue/async stages.
3. Measure per-component latency, utilization, saturation, queue depth/age, errors and resource limits.
4. Compare against capacity estimates and known service quotas.
5. Segment by operation, key, tenant, region, payload, cache hit and release version.
6. Form one hypothesis and run controlled experiment/load/profile.
7. Change one limiting factor, measure end-to-end effect and watch secondary resources.

## Common bottlenecks

CPU: hot code, serialization, crypto, GC, inefficient queries. Memory: heap/native growth, cache, leaks, large queues and GC pressure. Disk/storage: IOPS, compaction, locks, pool size. Network: bandwidth, RTT, retransmission, cross-zone calls and TLS. Database: slow plan, lock contention, pool saturation, write amplification, hot partition. Queue: consumer rate below arrivals, poison retries or skew. Application: thread/connection pool exhaustion, synchronous fanout, lock contention, rate limits and GC pauses. External dependency/quota may cap throughput. Use Little’s Law and queueing intuition; rising utilization near capacity can increase tail latency sharply.

## Evidence and safe optimization

Profile representative load with production-like data/config; validate measurement overhead and warmup. Use flame graphs, query plans, traces and histograms. Distinguish correlation from cause. Apply caching, batching, async, indexing, partitioning, concurrency, algorithm improvement or capacity scaling only after identifying force and correctness tradeoffs. Re-test under failure and deployment conditions; protect downstream dependencies. Record baseline, change, outcome and residual bottleneck.

## References

- [Google SRE: handling overload](https://sre.google/sre-book/handling-overload/)
- [Brendan Gregg systems performance](https://www.brendangregg.com/systems-performance-2nd-ed.html)
- [USE method](https://www.brendangregg.com/usemethod.html)
