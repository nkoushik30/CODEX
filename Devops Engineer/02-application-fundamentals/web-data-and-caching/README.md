# Web servers, databases and caching

**Priority:** P0 · **Goal:** understand common state and request-serving dependencies.

Nginx and Apache HTTP Server can serve static content, terminate TLS, proxy requests and apply routing rules. A reverse proxy is a traffic intermediary for upstream services; forwarding headers must be handled carefully because clients can spoof them unless trusted proxies overwrite them.

Relational databases such as PostgreSQL and MySQL provide schemas and transactional SQL. NoSQL systems trade query and consistency models differently; DynamoDB is a managed key-value/document database with access patterns that should drive key design. Redis is commonly used for cache, ephemeral data and coordination patterns, but cache consistency and persistence behavior must be explicit.

A cache reduces repeated work but introduces freshness, invalidation, eviction and stampede concerns. Set bounded TTLs, avoid caching sensitive responses without clear isolation, and monitor hit ratio and stale-data impact. Database connection pools and query limits protect downstream capacity.

## Practical work

1. Put a local reverse proxy in front of a service and verify forwarded host/protocol handling.
2. Model a relational entity and transaction; explain backup and migration compatibility.
3. Add a cache to a read path, demonstrate stale data and document invalidation/TTL behavior.

## References

Nginx docs: <https://nginx.org/en/docs/> · PostgreSQL docs: <https://www.postgresql.org/docs/> · MySQL docs: <https://dev.mysql.com/doc/> · Redis docs: <https://redis.io/docs/latest/>

## Detailed chapters

- [Reverse proxies and data stores](chapters/01-reverse-proxies-and-data-stores.md)
- [Transactions, caching and data migrations](chapters/02-transactions-caching-and-data-migrations.md)
