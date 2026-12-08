# Transactions, caching and data migrations

## Learning objectives

This chapter connects application behavior to data correctness and operational reliability. You will reason about transaction boundaries, cache freshness, connection limits and schema changes, then plan a migration that can be observed and rolled back safely.

## 1. Transaction boundaries

A transaction groups operations that must succeed or fail together. Relational systems commonly provide atomicity and isolation guarantees, but applications still need to choose a boundary that matches the business invariant. For example, creating an order and reserving inventory cannot be treated as unrelated writes if the application promises that an accepted order has stock reserved.

Keep transactions short. Do remote calls, expensive computation and user interaction outside a database transaction where possible; they hold locks and connections while waiting. When two requests update the same logical resource, define conflict behavior: lock, compare a version, use a conditional update, or retry a safe operation. A retry is safe only when duplicate effects are controlled, often with an idempotency key or a unique constraint.

Isolation levels and exact locking behavior vary by database. Learn the engine's documented behavior before relying on a specific anomaly being prevented. Test the application invariant with concurrent requests, not only a single happy-path request.

## 2. Connection pools and capacity

A connection pool limits how many database sessions an application opens and reuses established sessions. Pool sizing is a whole-system decision: instance count × pool maximum can exceed the database connection budget. Reserve capacity for administration, migrations, monitoring and failover. Set bounded acquisition timeouts and report pool wait time; an unbounded queue turns overload into rising latency and memory use.

When demand exceeds database capacity, first inspect query latency, lock waits, pool saturation and traffic shape. Adding application replicas may worsen the problem if every replica opens another full pool. Backpressure, query optimization, caching or a lower per-replica pool cap may be safer than scaling blindly.

## 3. Cache semantics

A cache stores a result to avoid repeated work. Define the contract before implementation:

- **Key:** includes every dimension affecting the response, such as tenant, locale, permissions or schema version.
- **TTL:** bounds how long an entry may remain without refresh; choose it from freshness needs.
- **Invalidation:** identifies writes that make old entries invalid.
- **Miss behavior:** protects the origin from a burst of simultaneous misses.
- **Failure behavior:** says whether cache failure degrades to the origin, serves stale data or fails closed.

Common patterns have trade-offs. Cache-aside loads on a miss and writes after reading; stale values can remain until expiry or explicit invalidation. Write-through updates the cache with the source write but couples availability and latency. Read-through hides loading behind a cache abstraction. A stampede occurs when many requests recompute the same expired value; request coalescing, jittered TTLs and bounded refresh concurrency can reduce it.

Never share authorization-sensitive values under a key that omits the authorization boundary. Do not cache personal or secret-bearing responses in a shared cache without explicit isolation, access control and retention decisions.

## 4. Schema migrations with mixed application versions

During a rolling deployment, old and new application versions may run at the same time. A safe expand-and-contract sequence is:

1. **Expand:** add a nullable column, new table or compatible index without removing the old contract.
2. **Deploy compatible code:** new code can read old and new forms; old code continues to work.
3. **Backfill:** process existing rows in bounded batches, with checkpoints and rate limits.
4. **Switch reads/writes:** observe correctness and compare old/new paths before relying on the new representation.
5. **Contract later:** remove the old field only after all old binaries and consumers are gone and rollback no longer needs it.

Large DDL operations can lock tables or consume I/O. Check the target engine's online migration behavior, estimate duration and storage, define a stop condition, and rehearse against production-like data. A rollback plan may require a forward repair rather than reversing a destructive migration.

## 5. Hands-on lab: add a cached read path

**Goal:** implement or diagram a product lookup with a cache and a relational source.

1. Define the source-of-truth row and tenant-aware cache key.
2. Set a short TTL based on a stated freshness requirement.
3. On a miss, query the database with a timeout and populate the cache.
4. On update, invalidate or replace the matching key only after the source write succeeds.
5. Add a metric for hit/miss, origin latency, cache errors and stale fallback.
6. Simulate simultaneous expiration and verify the database does not receive an uncontrolled burst.

**Expected reasoning:** cache invalidation after a failed source write can publish data that never committed. A tenant omitted from the key can leak data. A cache outage that sends every request to the database can cause a second outage, so fallback needs bounded concurrency and load shedding.

## 6. Migration exercise

A `display_name` field is split into `given_name` and `family_name`; two application versions will overlap for 20 minutes. Design a compatible migration. A sound plan adds new nullable columns, deploys code that dual-writes and can read the old field as fallback, backfills in resumable batches, checks mismatch counts, switches reads, and removes the old field in a later release. Define metrics and a pause threshold before backfill. If rollback occurs, the old field must still contain adequate data until the rollback window closes.

## 7. Operational failure cases

- **Pool saturation after a rollout:** compare pool usage against replica count and DB limits, inspect slow queries and wait time, then reduce concurrency or roll back the rollout if it introduced excess sessions.
- **Stale value after a write:** trace the key construction and invalidation event, measure stale duration and correct the write flow; add a regression case for tenant and locale variants.
- **Migration backfill overloads the primary:** pause via checkpoint, reduce batch size and concurrency, and schedule load-aware continuation.
- **Cache loss creates a traffic spike:** apply request coalescing or concurrency limits, shed noncritical work and restore cache capacity gradually.

## References to verify

PostgreSQL transaction tutorial: <https://www.postgresql.org/docs/current/tutorial-transactions.html> · AWS Builders' Library, *Challenges with distributed systems*: <https://aws.amazon.com/builders-library/> · Redis documentation: <https://redis.io/docs/latest/>. These pages were not retrieved in this environment (HTTP tunnel 403); validate database-specific details against the selected engine before applying them.
