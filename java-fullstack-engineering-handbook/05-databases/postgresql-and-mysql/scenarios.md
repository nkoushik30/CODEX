# PostgreSQL and MySQL scenarios

## PGSQL-01 · Unique race differs locally
SQLite tests pass but concurrent duplicate insert behavior differs in production. Test unique constraint and conflict mapping.

## PGSQL-02 · Replica lag after failover
Read-after-write returns stale data after primary switch. Define consistency and routing contract.

## PGSQL-03 · Migration lock blocks traffic
Adding an index on a large table stalls writes. Plan engine-specific online migration.

## PGSQL-04 · Collation changes identity
Case-insensitive uniqueness differs across engines. Define business identity and migration.

## PGSQL-05 · Pool retry duplicates effect
Failover causes connection exception after commit and app retries a payment workflow. Recover safely.
