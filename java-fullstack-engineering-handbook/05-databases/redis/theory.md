# Redis for Java applications

Redis is an in-memory data structure server used for caching, coordination, queues/streams and counters. Its speed does not remove persistence, eviction, consistency, failover or memory-budget decisions. Choose a data type and expiration strategy from access/update semantics. This chapter covers strings, hashes, sets, sorted sets, lists, streams, TTL, eviction, atomic commands/scripts, cache-aside, persistence, replication, clustering and security. The lab is a process-local TTL cache model; it does not connect to Redis.

## Data structures and cache behavior

Strings support values/counters; hashes map fields; sets support membership; sorted sets rank members; lists provide ordered ends; streams retain append-only entries with consumer groups. Pick by needed operations and key lifecycle. Cache-aside reads cache then origin and populates on miss; define invalidation, stale windows, stampede protection and negative caching. TTL expiration is not a precise scheduling guarantee. Eviction policy under memory pressure can remove keys before TTL. Size keys/values and set an explicit max-memory/eviction policy.

## Atomicity and distributed coordination

Single Redis commands are atomic at server execution boundary. Read-then-write workflows can race unless use a suitable atomic command, transaction or Lua script. MULTI/EXEC is not the same as a relational rollback transaction; runtime command errors do not roll back prior operations. Distributed locks require unique tokens, lease semantics and fencing at downstream resource; a Redis lock alone cannot prevent a paused expired owner writing later. Pub/Sub is ephemeral and messages can be missed; use Streams or durable broker when retention/replay matters.

## Persistence, replication and security

RDB snapshots and AOF have different recovery/performance tradeoffs; replicas and failover have lag and acknowledged-write ambiguity. Configure persistence and backup for the required RPO/RTO and test restore. Cluster slots affect multi-key operations. Protect with authentication/ACL, TLS, private network, key namespaces and avoid storing secrets unnecessarily. Observe memory, evictions, hit rate, latency, blocked clients, replication lag and command hotspots.

The fixture simulates deterministic TTL expiration with an injected clock. Three tests validate expiry boundaries and delete behavior. It does not model Redis eviction, atomicity, persistence, failover or networking. [Redis data types](https://redis.io/docs/latest/develop/data-types/), [Redis eviction](https://redis.io/docs/latest/develop/reference/eviction/), [Redis persistence](https://redis.io/docs/latest/operate/oss_and_stack/management/persistence/).
