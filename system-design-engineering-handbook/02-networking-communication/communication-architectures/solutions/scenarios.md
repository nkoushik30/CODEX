# Communication architecture scenario responses

## COMM-01
Write order and outbox row in one transaction, then relay with retry. Relay can redeliver, so consumers persist dedupe ID atomically with effect. Monitor relay age and reconcile unpublished rows.

## COMM-02
Compare arrival rate, service rate, processing latency, retry rate, partition skew and dependency waits. Scale consumers only if downstream capacity allows; otherwise apply backpressure and reduce producer load. Estimate drain time from backlog and net processing capacity.

## COMM-03
Commit inbox marker and decrement in one database transaction, then acknowledge. If the old implementation committed effect before ack, reconcile by event IDs or ledger before replay; restore stock from authoritative orders, not blind compensating increments.

## COMM-04
Partition by aggregate key preserves per-key order but hot key limits parallelism. Consider per-key sequence/version checks, batching or business redesign; only parallelize if invariant remains enforced. Measure key skew before adding partitions.

## COMM-05
Deploy tolerant consumers before producers, add optional fields with safe defaults, gate producer activation and monitor deserialization. Keep rollback compatible with already-written messages; schema registry checks do not replace semantic tests.
