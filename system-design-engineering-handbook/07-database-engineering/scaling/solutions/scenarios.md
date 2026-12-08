# Database Scaling scenario solutions

## Scenario 1

Measure skew; isolate/split hot tenant or salt keys with aggregation plan and migration.
## Scenario 2

Route read-your-write to authoritative path or wait for replication position; define stale-read contract.
## Scenario 3

Use versioned routing metadata, compatibility/forwarding during transition and reconciliation before retiring old route.
## Scenario 4

Rework aggregate/key boundary if possible; otherwise design saga with idempotent local steps and compensation.
## Scenario 5

Find bottleneck/hotspot/connection/lock/query issue; capacity scales only if work distributes and downstream limits allow.
