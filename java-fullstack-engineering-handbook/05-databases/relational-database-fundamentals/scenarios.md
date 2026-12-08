# Relational database scenarios

## RDB-01 · Oversold inventory
Concurrent requests read one remaining unit and both create a purchase. Enforce the invariant atomically.

## RDB-02 · Inconsistent customer address
Address appears in many order rows and only some rows were updated. Normalize or define snapshot semantics.

## RDB-03 · Slow filtered query
Query filters by tenant and status, sorts by time and returns a page. Design and measure indexes.

## RDB-04 · Retry after transaction timeout
Client cannot tell whether commit succeeded. Define durable operation identity and reconciliation.

## RDB-05 · Breaking column migration
New code requires a non-null field while old instances still write. Sequence rollout safely.
