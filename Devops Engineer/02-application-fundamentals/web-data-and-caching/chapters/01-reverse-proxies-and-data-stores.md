# Reverse proxies, databases and caches

**Priority:** P0 · **Prerequisites:** HTTP APIs and application state. **Goal:** understand common request/data dependencies and their operational failure modes.

## Reverse proxies

A reverse proxy accepts client requests and forwards them to backend services. It may terminate TLS, route by host/path, balance targets, buffer, compress, apply rate limits or serve static content. Nginx and Apache HTTP Server are common examples. The proxy is a trust boundary: sanitize forwarded headers so clients cannot spoof origin identity, set request/body limits and use secure TLS settings. Ensure upstream protocol, health checks and timeouts match the application.

A proxy can return 502/503/504 when upstream connection, readiness or response timing fails. Check proxy and application logs, target address, DNS, listener, TLS and timeout. A healthy proxy process does not prove upstream health.

## Relational databases

Relational databases store rows under schemas and support SQL queries/transactions. ACID properties describe atomicity, consistency, isolation and durability, with implementation/isolation details varying. Indexes accelerate queries but add write/storage cost. Connection pools bound concurrency; migrations change schema and require compatibility planning during rolling deployment. Backups require restore testing.

PostgreSQL and MySQL are common relational systems. Use parameterized queries to separate data from SQL syntax; validate authorization and avoid constructing SQL from user strings. Plan indexes from query patterns and inspect execution plans. Transactions should be bounded and avoid holding locks while calling remote services.

## NoSQL and caching

NoSQL systems optimize different access, scale and consistency models. DynamoDB is a managed key-value/document database whose partition/sort keys should reflect access patterns; it is not a relational database with arbitrary joins. Redis is commonly used for caching, ephemeral state and coordination; persistence, eviction and failover behavior depend on configuration.

A cache lowers repeated work but introduces staleness, invalidation, eviction and stampede risks. Use TTLs and version-aware keys; avoid sharing sensitive responses across authorization boundaries. Cache-aside loads misses from the source; write-through/write-behind have different consistency/failure trade-offs. Monitor hit ratio, stale impact, evictions, memory and cost.

## Practical tasks

1. Put a local reverse proxy in front of a sample service; verify path routing, forwarded-header sanitization and bounded timeouts.
2. Design a database schema/index for stated queries and explain migration compatibility during rolling deploy.
3. Add a cache to a read path, simulate stale data and document invalidation/recovery.
4. Use parameterized SQL with synthetic inputs and test injection-like strings remain data.

## Troubleshooting

- **502/504:** inspect proxy target, DNS, upstream health, timeout and application logs.
- **Slow DB:** inspect query plan, locks, pool saturation, I/O and schema/index changes.
- **Pool exhaustion:** bound concurrency, close connections, inspect long transactions and dependency latency.
- **Stale cache:** verify key/version/TTL/invalidation and asynchronous write timing.
- **Cache stampede:** add request coalescing/jitter/limits and monitor origin load.

## References

[Nginx docs](https://nginx.org/en/docs/), [PostgreSQL docs](https://www.postgresql.org/docs/), [MySQL docs](https://dev.mysql.com/doc/), [Redis docs](https://redis.io/docs/latest/), [DynamoDB developer guide](https://docs.aws.amazon.com/amazondynamodb/latest/developerguide/). External pages returned HTTP tunnel 403; no proxy/database service was run.
