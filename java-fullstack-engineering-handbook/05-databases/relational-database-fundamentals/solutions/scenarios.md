# Relational database scenario responses

## RDB-01
Use conditional atomic decrement with row count, constraint or serializable transaction; both requests cannot claim same stock. Retry only with operation idempotency and test concurrent race on target DB.

## RDB-02
Decide whether orders need address-at-purchase snapshots or current customer address. Store canonical address once for current state and immutable snapshot for historical order if required; avoid ambiguous duplicated ownership.

## RDB-03
Test candidate `(tenant_id,status,created_at)` index against production-like selectivity/order and pagination. Inspect EXPLAIN, buffers and write cost; use keyset pagination for deep pages where suitable.

## RDB-04
Persist idempotency key and operation outcome atomically with business write; query by key or safely replay same key after timeout.

## RDB-05
Expand nullable/default-compatible schema, deploy tolerant app versions, backfill, enforce constraint after all writers comply, then remove compatibility path.
