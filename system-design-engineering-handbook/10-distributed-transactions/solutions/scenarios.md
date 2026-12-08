# Distributed Transactions scenario solutions

## Scenario 1

Run refund compensation, persist workflow status and handle refund failure as pending/manual recovery.

## Scenario 2

Publish may duplicate; consumer deduplicates using durable event/operation key.

## Scenario 3

Resume from durable journal/step state and idempotently replay current action.

## Scenario 4

Treat compensation as a new business action, define customer-facing semantics and reconciliation.

## Scenario 5

Map state transitions and ownership; simplify flow or introduce explicit orchestrator.
