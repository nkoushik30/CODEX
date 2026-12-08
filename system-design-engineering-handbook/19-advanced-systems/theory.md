# Advanced-Level Systems

Advanced HLD work combines scale, partition, consistency, tail latency, security and operational failure. Make invariants and authority explicit before choosing quorum, regions or queues. Quantify uncertainty, show failure/degraded mode and validate with experiments. A sophisticated diagram is not evidence of correct behavior.

## Complex patterns

Global payments prioritize ledger invariants, idempotency, regional authority, reconciliation and regulatory data boundaries. Social feeds combine graph/fanout, ranking, hot creators, moderation and freshness. Multi-region storage requires metadata/data quorum, repair, durability and partition recovery. Ad auctions have hard deadline budgets, candidate retrieval, pacing/budget state, fraud and experiment attribution. Workflow engines require durable state, leases/fencing, retry semantics, backpressure and replay.

## Advanced review

Analyze consensus/quorum under network partition and normal latency; identify split-brain prevention and recovery. Design migrations with backfill throttling, dual-write reconciliation, validation and reversible traffic shifts. Use deadlines, bounded fanout and cancellation to control tail latency. Model hot shards and correlated failures. Compare managed/custom platforms by actual semantics, limits, failure domains, cost and switching path.

## Evidence

Compose end-to-end SLO from user journey/dependencies, test N-1/region partition, data integrity, recovery and performance at representative load. State assumptions and confidence; include security/threat, operational owner and cost.

## References

- [Designing Data-Intensive Applications](https://dataintensive.net/)
- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
- [Jepsen analyses](https://jepsen.io/analyses)
- [AWS Well-Architected Framework](https://docs.aws.amazon.com/wellarchitected/latest/framework/welcome.html)
