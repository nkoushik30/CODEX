# Distributed Coordination

Coordination synchronizes independent processes around shared decisions such as leadership, locks, configuration and membership. Coordination services provide primitives; application correctness still depends on how those primitives interact with pauses, retries, partitions and external resources.

## Locks, leases and fencing

A distributed lock can serialize cooperative clients while the lock service is reachable. A client may pause beyond its lease, lose connectivity and later resume believing it owns the resource. Lease expiry alone cannot stop its stale write. A monotonically increasing fencing token must be checked by the resource being protected; each accepted operation rejects tokens older than the latest accepted epoch. Lock acquisition timeout is not proof that a prior holder’s work stopped.

## Ephemeral membership and leader election

Coordination systems can provide ephemeral nodes, watches, sessions or leases. Watches may be one-shot, delayed or lost across reconnects; clients must reread authoritative state. Leader election chooses a coordinator but does not itself fence external writes. Configuration changes need versioning and atomic compare-and-set semantics. Avoid using a coordinator for every data-plane request; cache carefully and define behavior when the coordination plane is unavailable.

## Failure and operations

Use bounded session timeouts, idempotent registration, explicit ownership epochs, and recovery procedures. Monitor quorum/availability, session churn, watch backlog, lease expirations and fencing rejections. Model failover and client pauses in tests. References: [ZooKeeper recipes](https://zookeeper.apache.org/doc/current/recipes.html), [etcd concurrency API](https://etcd.io/docs/v3.5/learning/api/), [Chubby paper](https://research.google/pubs/the-chubby-lock-service-for-loosely-coupled-distributed-systems/), [Kleppmann: fencing tokens](https://martin.kleppmann.com/2016/02/08/how-to-do-distributed-locking.html).

The lab is a process-local monotonically increasing token issuer. It illustrates fencing numbers but does not provide distributed locking, durability or consensus.
