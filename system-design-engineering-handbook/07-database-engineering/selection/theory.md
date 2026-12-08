# Database Selection

Database selection begins with workload and invariant discovery, not vendor ranking. Compare data shape, query patterns, consistency, transaction scope, latency, throughput, availability, recovery, security, operations and team skill. A relational database is often a strong default for transactional data, but document, key-value, wide-column, graph, search and time-series systems can fit specialized access patterns.

## Map requirements to capabilities

Relational systems provide flexible queries, joins and mature transactions; document stores fit aggregate-oriented records with evolving shape; key-value stores optimize keyed access; wide-column stores target large distributed writes and known query patterns; graph systems model traversals; search indexes support relevance/text retrieval; time-series systems optimize timestamped measurements. These categories overlap and product capabilities vary. Define required operations and failure semantics before comparing products.

## Decision process

Write representative read/write queries, data volume/growth, hot keys, transaction boundaries, retention, consistency needs, backup/restore requirements and operational constraints. Prototype the riskiest query and migration path with representative data. Compare total operational burden, durability, observability, support, compliance, cost and portability. Avoid premature polyglot persistence; every additional store adds synchronization and recovery work.

## Migration and evidence

Record why alternatives were rejected and which assumptions would trigger reconsideration. Test backup restore, failover, schema evolution, capacity and access control. Use staged migration with dual-write/read or CDC only when consistency/reconciliation is specified. The local weighted worksheet ranks candidate scores supplied by a team; it is a discussion aid, not a recommendation engine. References: [AWS database decision guide](https://docs.aws.amazon.com/decision-guides/latest/databases-on-aws-how-to-choose/databases-on-aws-how-to-choose.html), [Martin Fowler polyglot persistence](https://martinfowler.com/bliki/PolyglotPersistence.html).
