# MongoDB scenario responses

## MONGO-01
Keep bounded recent items embedded only if atomic aggregate access is valuable; archive/unbounded history to separate collection with pagination and TTL/retention policy.

## MONGO-02
Create unique index with tenant scope and catch duplicate-key outcome. Application pre-check is advisory; test concurrent insert race.

## MONGO-03
Measure key distribution and query routing. Consider a compound/hashed key or bucketing only if semantics permit; plan migration, resharding, transaction and lookup costs.

## MONGO-04
Use primary/causal session or read concern consistent with product need; expose bounded staleness if eventual read accepted. Test failover/replica lag.

## MONGO-05
Use idempotency key persisted with outcome or lookup, and retryable writes only within driver/server guarantees. Query operation state before repeating external effect.
