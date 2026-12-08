# Intermediate-Level Systems

Intermediate cases combine several distributed constraints. Explicitly define user workflows, scale, consistency, freshness, availability, data sensitivity and failure scope before selecting patterns. Use component, data-flow and critical-sequence diagrams; explain how each requirement maps to a mechanism and cost.

## Worked architectures

- **News feed:** graph/relationship store, event stream, hybrid fanout, ranking, cache/pagination, moderation and freshness.
- **Ride matching:** geo-partitioned requests/providers, location freshness, candidate matching, dispatch leases, retries, safety and privacy.
- **Video streaming:** upload/transcode pipeline, metadata/catalog, entitlement, object origin/CDN, adaptive bitrate and egress economics.
- **Collaborative editor:** operation log, OT/CRDT choice, offline queue, sync/reconnect, version history and ACL.
- **Payment ledger:** immutable double-entry journal, idempotent API, transactional outbox, settlement reconciliation and audit.

## Design method

Estimate average/peak request and data volume. Identify hot keys and fanout. Define partition/consistency boundaries and cache source of truth. Specify API/event schemas, retry/idempotency, async state and backpressure. Include security, privacy, abuse, monitoring, recovery and cost. Compare alternatives and failure behavior; test the riskiest assumptions.

## References

- [System Design Primer](https://github.com/donnemartin/system-design-primer)
- [Designing Data-Intensive Applications](https://dataintensive.net/)
- [AWS Architecture Center](https://aws.amazon.com/architecture/)
- [Google SRE Book](https://sre.google/sre-book/table-of-contents/)
