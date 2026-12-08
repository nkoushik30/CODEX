# Enterprise Application Development scenario solutions

## Scenario 1

Persist outbox event atomically with state and retry publication; consumers deduplicate by event ID.
## Scenario 2

Move remote work outside lock-holding transaction; represent workflow state and reconcile with saga/idempotency.
## Scenario 3

Make migrations and contracts backward compatible through staged expand/backfill/contract.
## Scenario 4

Probe only dependencies essential to serving; separate degraded optional dependency health.
## Scenario 5

Use durable idempotency key, payload hash and stored result transactionally.
