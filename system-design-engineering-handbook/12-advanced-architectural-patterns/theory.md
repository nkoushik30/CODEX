# Advanced Architectural Patterns

Architectural patterns coordinate components and data across scale, complexity and change. Apply them to a stated force or invariant, then document cost, failure mode and observability. A pattern name does not prove correctness.

## Data and interaction patterns

CQRS separates command and query paths where read/write needs differ; derived projections introduce lag, rebuild and reconciliation requirements. Event sourcing records domain facts as canonical history; event schema evolution, snapshots, replay side effects, privacy erasure and correction workflows must be designed. Saga coordinates local transactions across boundaries; compensation is not rollback. Transactional outbox bridges a local transaction to asynchronous publication; inbox/idempotency handles duplicate delivery. API composition aggregates live calls; materialized views reduce read latency at freshness/storage cost. Strangler gradually routes capability away from legacy while source-of-truth transition is controlled.

## Scale and edge patterns

Cell-based architecture partitions users/workloads into isolated cells to limit blast radius; routing, shared dependencies, skew and migration between cells matter. Sharding distributes data by key but introduces hotspots, rebalancing and cross-shard queries. Bulkhead, backpressure, admission control and load shedding protect resources. Cache-aside and write-through have different stale/invalidation paths. CDN/edge caching requires cache key, privacy, invalidation and stale policy. Multi-region active-active introduces conflict resolution, consistency and failure detection assumptions.

## Decision method

Start with invariant and workload, draw state ownership and failure boundary, compare simpler options, size operational cost, specify recovery and test the critical assumption. Capture ADR plus data-flow and deployment views. Review pattern interactions: CQRS plus event sourcing adds rebuild and versioning; retries plus sagas require idempotency; cache plus multi-region complicates freshness. Prefer explicit state machines and measured limits to broad generic pattern claims.

## References

- [AWS Prescriptive Guidance patterns](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/introduction.html)
- [Martin Fowler patterns](https://martinfowler.com/eaaCatalog/)
- [Google SRE Workbook](https://sre.google/workbook/table-of-contents/)
