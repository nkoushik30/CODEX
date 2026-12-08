# Enterprise Application Patterns scenario solutions

## Scenario 1

Define acceptable projection lag, expose freshness, and provide read-your-write behavior or query authoritative state when required.
## Scenario 2

Push filtering/paging into explicit persistence queries and bound result size; measure plan and returned rows.
## Scenario 3

Write the event to an outbox in the same local transaction and publish with retry/idempotent consumer.
## Scenario 4

Do not hold database locks across remote calls; model the workflow as a saga/state machine or reserve/authorize with compensation.
## Scenario 5

Enforce a unique key in durable storage within the transaction and return the stored result; handle the uniqueness race explicitly.
