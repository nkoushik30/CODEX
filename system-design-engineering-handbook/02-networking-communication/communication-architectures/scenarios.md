# Communication architecture scenarios

## COMM-01 · Lost response after transaction
A service commits an order but crashes before publishing an event. Design outbox consistency, relay behavior and consumer idempotency.

## COMM-02 · Backlog grows despite healthy publish
Producer success is high while oldest queue age grows. Diagnose bottleneck, define safe scaling and assess downstream saturation.

## COMM-03 · Duplicate inventory decrement
A consumer receives a message twice after commit-before-ack crash and decrements stock twice. Correct the atomic boundary and repair affected state.

## COMM-04 · Ordering requirement conflicts with throughput
An aggregate needs ordered updates but one key dominates traffic. Compare partitioning, serialization and business-level version checks.

## COMM-05 · Schema deployment mismatch
New producers emit a field before older consumers are upgraded. Define rollout order, compatibility gates and rollback behavior.
