# JDBC scenario solutions

## Scenario 1

Use one borrowed pooled connection per request transaction, with bounded acquisition and guaranteed close; measure wait time.
## Scenario 2

Map allowed sort values to fixed SQL fragments and reject the rest. SQL identifiers are not ordinary bind parameters.
## Scenario 3

Use an idempotency key or durable transfer state and reconcile the outcome; retrying a possibly committed transfer can double-apply it.
## Scenario 4

Inspect leaked/long-held connections, slow transactions and waiters; do not simply raise pool size beyond database capacity.
## Scenario 5

Use an expand/backfill/contract sequence with compatible defaults and staged constraints; test both app versions against the intermediate schema.
