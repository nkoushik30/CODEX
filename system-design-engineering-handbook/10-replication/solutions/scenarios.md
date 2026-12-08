# Replication scenario solutions

## Scenario 1

Use commit-position token, wait within deadline or read from authoritative primary.

## Scenario 2

Fence with monotonically increasing term validated by storage; reject stale epoch.

## Scenario 3

Use independent point-in-time backups, retention and restore drills in addition to replicas.

## Scenario 4

Alert on lag, throttle/stop risky writes or change ack policy per contract; execute recovery plan.

## Scenario 5

Detect concurrent versions and merge field-by-field or surface a conflict with provenance.
