# Database Fundamentals scenario solutions

## Scenario 1

Enforce a unique constraint and map race conflicts; application checks alone are not atomic.
## Scenario 2

Use authoritative/consistent read for that operation or wait on a defined replication position; do not assume immediate replica consistency.
## Scenario 3

Perform restore drills and verify RPO/RTO and application-level integrity; backup file existence is not recovery proof.
## Scenario 4

Measure workload and remove/rework low-value indexes; account for write amplification and storage.
## Scenario 5

Reconcile durable result or use operation idempotency to prevent duplicate effects.
