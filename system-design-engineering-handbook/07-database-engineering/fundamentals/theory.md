# Database Fundamentals for System Design

Database selection and schema design determine consistency, query capability, failure recovery and operational cost. Start from access patterns, invariants, data volume, retention, latency, availability and recovery objectives. This chapter covers relational modeling, keys, normalization, indexes, transactions, isolation, constraints, replication, backups and choosing relational versus key-value/document/wide-column/search systems.

## Data model and access patterns

Define entities and relationships, stable keys, cardinality and lifecycle. Normalize authoritative transactional data to reduce update anomalies; denormalize intentionally for read patterns with a consistency/rebuild plan. Constraints such as unique, foreign-key and check conditions enforce invariants under concurrent writers. Indexes accelerate selected reads but consume space and add write cost; choose them from query plans and workload.

## Transactions and consistency

ACID describes transaction properties, but isolation levels and anomalies differ by engine. Identify atomic units and write conflicts; use constraints and conditional updates rather than trusting pre-checks. Replication can improve availability/read scale while adding lag and stale reads. Define consistency needs per operation. A timeout may leave commit outcome ambiguous; retries need idempotency or reconciliation.

## Operations and technology choice

Backups must be restorable and meet RPO/RTO; replicas are not backups. Plan schema migrations, capacity, connection limits, encryption, access control and observability. Select a database based on measured data model and access patterns, not popularity or a single throughput chart. Test engine-specific plans, failover and recovery. The SQLite fixture checks local constraints and transaction rollback only; it does not establish production engine guarantees.

References: [PostgreSQL constraints](https://www.postgresql.org/docs/current/ddl-constraints.html), [PostgreSQL transactions](https://www.postgresql.org/docs/current/tutorial-transactions.html), [AWS database selection guidance](https://docs.aws.amazon.com/decision-guides/latest/databases-on-aws-how-to-choose/databases-on-aws-how-to-choose.html).
