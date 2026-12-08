# PostgreSQL and MySQL scenario responses

## PGSQL-01
Let unique constraint arbitrate concurrent insert, catch engine-specific conflict code and map to stable application outcome. Race many connections on exact engine/version.

## PGSQL-02
Define read-your-writes routing, consistency token/primary read or bounded wait; replicas may lag. Test failover window and expose staleness.

## PGSQL-03
Choose engine/version online index algorithm and lock characteristics, deploy concurrently-safe migration, monitor replication and rehearse rollback on production-sized copy.

## PGSQL-04
Specify normalized/canonical identity and collation. Find collisions before migration, resolve them, then build target uniqueness with tested engine semantics.

## PGSQL-05
Treat connection loss as ambiguous. Use durable operation key and reconciliation; retry only idempotent transaction logic and never repeat payment without dedupe.
