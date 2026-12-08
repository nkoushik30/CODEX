# Apache Kafka scenario solutions

## Scenario 1

Effect is lost; commit after effect or atomically coordinate via outbox/inbox.

## Scenario 2

Measure per-key skew; redesign ordering boundary only if domain permits, otherwise isolate hot entity.

## Scenario 3

Lag surpasses retained window; recover from archive/source or increase retention after storage sizing.

## Scenario 4

Use compatible add/read dual write migration and test old/new consumers on retained records.

## Scenario 5

Inspect ISR and min ISR: configured durability may reject availability; explicitly choose the desired contract.
