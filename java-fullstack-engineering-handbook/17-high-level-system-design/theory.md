# High-Level System Design for Java Engineers

High-level design connects requirements to services, data, traffic and failure boundaries. Start with agreed scope, workload and quality objectives; draw a baseline architecture and evolve only for identified bottlenecks or risks. Every component needs purpose, owner, capacity, failure behavior and operational evidence.

## Design sequence

1. Summarize use cases, non-goals and measurable quality attributes.
2. Estimate read/write QPS, peak, storage, bandwidth, retention and growth.
3. Define APIs, identity, consistency, idempotency and rate limits.
4. Model entities, ownership, indexes, partition keys and transaction invariants.
5. Draw client, edge, application, cache, queue, database and external dependencies.
6. Trace a normal request and failure/retry path end to end.
7. Identify bottlenecks, hot keys and correlated failures; scale or isolate selectively.
8. Add security, backup/restore, observability, SLO and deployment strategy.
9. Explain tradeoffs and test riskiest assumption.

## Architecture choices

A load balancer distributes traffic but needs health, draining and zone behavior. Stateless application tiers scale horizontally; session state should be externalized or consciously sticky. Caches reduce latency/load but add stale/invalidation/privacy risk. Queues smooth bursts and decouple work but create lag, duplicate handling and backpressure obligations. Relational systems support transactions and rich queries; NoSQL systems require access-pattern-specific data modeling. Sharding increases capacity while complicating ordering/cross-partition queries and recovery. Read replicas improve read throughput but can return stale data. CDN edge caching helps static/read-heavy content with key/privacy/invalidation decisions.

## Reliability and security

Set deadlines, bounded retries, idempotency, circuit breaking, bulkheads and load shedding around dependencies. Define partial result behavior. Authenticate/authorize every boundary, encrypt, minimize data and audit. SLOs need actionable metrics and error budget. Backups require restore tests; replication alone is not backup. Progressive rollout, compatible schema change and rollback are part of design.

## Case discussion

Practice systems such as URL shortener, news feed, chat, video, ride matching, ticket booking and payment ledger by changing workload/consistency assumptions. State alternatives and consequences. Avoid presenting one canonical diagram as universally correct.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
- [Google SRE Workbook](https://sre.google/workbook/table-of-contents/)
