# System Design Step 4: Design Data Models

Data modeling translates use cases and invariants into entities, keys, relationships, indexes, partitioning and lifecycle. Begin with ownership and access patterns rather than choosing a database by popularity. A logical model and physical schema serve different concerns; preserve domain meaning when optimizing storage.

## Relational and document models

Relational normalization reduces update anomalies and supports constraints/transactions; denormalization can accelerate common reads at consistency/maintenance cost. Primary keys identify records; foreign keys enforce relationships where supported. Indexes trade write/storage overhead for lookup/order benefits. Document stores aggregate data queried together and allow flexible nested shapes, but large shared subdocuments and cross-document invariants are costly. Key-value stores suit direct key access; wide-column models optimize partitioned access patterns. Choose based on query set, transaction boundary, schema evolution, consistency and scale.

## Keys, partitioning and indexes

Use stable non-sensitive identifiers; avoid sequential hot spots when distribution matters. Composite key order matters for prefix queries. Partition/shard key should distribute load and support dominant access patterns; hot tenants/keys may require salting or isolation, with query/ordering tradeoffs. Secondary indexes create additional write/consistency/storage cost. Model uniqueness, soft delete, TTL, version, audit and idempotency requirements. Include tenant boundary in keys/authorization as appropriate.

## Evolution and correctness

Model state transitions and constraints in the owning store. Schema migrations should be backward compatible across rolling deployment; expand, backfill, validate, switch, contract. Reconciliation checks dual-write/migration drift. Data ownership should have one authoritative writer; cross-context read models can be asynchronous and must state freshness. Deletion must cover replicas, search/cache, backups and derived records under retention policy.

## References

- [PostgreSQL data definition](https://www.postgresql.org/docs/current/ddl.html)
- [MongoDB data modeling](https://www.mongodb.com/docs/manual/data-modeling/)
- [AWS DynamoDB design patterns](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/best-practices.html)
