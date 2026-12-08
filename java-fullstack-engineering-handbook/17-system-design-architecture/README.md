# Software architecture and system design for full stack developers

A component boundary should carry a reason to exist, such as a business invariant, a distinct change cadence or an infrastructure isolation need. Use domain objects and stable ports to defer storage choices. A modular monolith can keep operations inside one transaction and one deploy while preserving internal ownership. Services can move separately when the ownership model and reliability costs justify it. In low-level design, specify states, valid transitions and concurrency. In high-level design draw users, entry, state authority, asynchronous work and failure domains. Validate interaction across deploys and maintain a decision record with an observable trigger for reevaluation.

For the catalog, reads can tolerate stale inventory counts depending on product wording. A reservation operation cannot confirm a stale count and needs an atomic mutation. An index supports lookup independently of caching. A read replica can absorb traffic while introducing lag. Workload sizing should separate read and write rates and model hot keys. Resilience includes ambiguous outcomes, retries, data restore and authorization. Logging, metrics and traces provide corroborating evidence for bottlenecks and incidents.

## Interview and revision

Describe the assumptions under which a read projection or cache can be returned after a recent write and how you would prove the behavior.

## Practice

Complete the [guided and independent exercises](PRACTICE.md), then compare with the [worked solution](SOLUTIONS.md).

## References

Supporting source locations accessed on 2026-12-08. Reference versions support the cited mechanism areas and do not constitute a verified compatibility matrix for later integration exercises.

- [MADR decision record template](https://raw.githubusercontent.com/adr/madr/develop/template/adr-template.md)
- [PostgreSQL 17 transaction isolation](https://raw.githubusercontent.com/postgres/postgres/REL_17_STABLE/doc/src/sgml/mvcc.sgml)
- [OpenTelemetry signal overview](https://raw.githubusercontent.com/open-telemetry/opentelemetry-specification/main/specification/overview.md)
