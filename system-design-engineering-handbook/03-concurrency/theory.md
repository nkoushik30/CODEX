# Concurrency in system design

Concurrent systems process overlapping requests and background work while preserving invariants and respecting finite capacity. Correctness must account for interleavings, retries, stale reads, partial failure and ownership. This chapter covers race conditions, atomicity, locks, optimistic concurrency, idempotency, isolation, queueing, backpressure and distributed coordination. The fixture uses one process-local lock; it cannot provide multi-process or distributed guarantees.

## Shared state and atomic operations

A race occurs when the outcome depends on uncontrolled operation ordering. A read-modify-write sequence must be atomic with respect to the invariant it protects. A lock can serialize a critical section within its coordination domain; a database transaction can enforce a storage invariant within its isolation/constraint contract. Do not hold locks while making slow network calls. Define lock scope, timeout and recovery. Idempotency keys protect logical operations against duplicate requests, but only when key storage and effect are durably coordinated.

Optimistic concurrency uses a version or compare-and-set condition: update only if the stored version matches the version read, then retry/reconcile on conflict. It works well when conflicts are limited; retry storms can worsen hot-key contention. Serializable transactions provide stronger isolation at greater abort/locking cost. Choose consistency to match invariants, not habit.

## Capacity, queues and coordination

Little's Law relates average in-system work L to arrival rate λ and time W (L=λW) under stable conditions. Increasing concurrency may improve utilization until a saturated dependency, lock, pool or CPU becomes the bottleneck. Beyond that point, queueing and tail latency grow. Bound in-flight requests and queues; use backpressure, admission control, bulkheads and load shedding. Distributed locks add lease expiry, fencing and partition concerns; a lease alone cannot stop an expired owner from writing unless downstream rejects stale fencing tokens.

## Failure and validation

A process crash can occur between any two writes. Model commit/ack/publication boundaries, retry behavior and duplicate delivery. Use durable transactions and idempotent effects where required. For multi-region coordination, include network partitions and clock assumptions; do not treat wall-clock timestamps as a total order. Test concurrent operations with barriers, fault injection and invariant checks, then run load tests under realistic contention and latency. Passing unit tests does not exhaust all interleavings.

The original fixture applies uniquely identified increments under one process-local mutex. A separate [SQLite quota lab](lab/README.md) uses `BEGIN IMMEDIATE`, a durable request key and one shared local file; five tests verify the quota invariant across eight worker processes, replay behavior and rollback. SQLite serializes writes and provides no cross-host partition or quorum behavior. This validates a bounded database-backed admission model, not a distributed lock or production throughput. [Jepsen analyses](https://jepsen.io/analyses), [PostgreSQL transaction isolation](https://www.postgresql.org/docs/current/transaction-iso.html), [Google SRE book: handling overload](https://sre.google/sre-book/handling-overload/).
