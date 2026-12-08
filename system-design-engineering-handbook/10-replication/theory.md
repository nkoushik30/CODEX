# Replication

Replication maintains copies of data or state across processes, zones or regions. It can improve read capacity and availability but adds lag, conflict, failover and recovery complexity. A replica is not a backup: deletion, corruption and bad writes can replicate too.

## Synchronous and asynchronous replication

Synchronous replication acknowledges writes only after a required replica set confirms, increasing durability/consistency under that protocol at the cost of latency and partition availability. Asynchronous replication acknowledges before all replicas apply; it lowers write latency but creates a data-loss window and stale reads. State the acknowledgment point, replication lag bound, write ordering and behavior when the bound is exceeded.

## Leaders, followers and failover

A single-writer leader simplifies ordering but requires election/failover and fencing. Followers may serve stale reads; read-your-writes can use a commit position/LSN token and wait or route to an authoritative replica. Multi-leader and leaderless designs accept concurrent writes and need conflict detection/resolution. A former leader must be prevented from writing after a new epoch is established. Monitor replication lag, queue depth, apply errors, divergence and failover duration.

## Recovery objectives

RPO is the maximum acceptable data-loss interval; RTO is the target time to restore service. Replica count alone does not establish either. Test failover, resynchronization, snapshot restore and cross-region dependency failures. Backups need independent retention and restore drills. References: [PostgreSQL streaming replication](https://www.postgresql.org/docs/current/warm-standby.html), [AWS RDS read replicas](https://docs.aws.amazon.com/AmazonRDS/latest/UserGuide/USER_ReadRepl.html), [Google SRE: data integrity](https://sre.google/sre-book/data-integrity/), [Jepsen consistency models](https://jepsen.io/consistency).

The lab selects a follower that has applied a requested commit position, otherwise it recommends the primary. It models integer offsets only; it does not implement replication, durability, leader election or lag measurement.
