# Apache Kafka scenario solutions

## Scenario 1

Crash can lose event; process/commit DB then commit offset or coordinate safely with idempotent replay.

## Scenario 2

At most 8 workers actively own partitions; choose partition count for desired parallelism.

## Scenario 3

Changing partition mapping may split key history; plan migration/versioning and ordering semantics.

## Scenario 4

Review acks, min ISR and replication health policy against durability/availability objective.

## Scenario 5

Stabilize membership/timeouts, cooperative strategy and long processing/commit discipline.
