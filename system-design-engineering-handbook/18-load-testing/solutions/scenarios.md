# Load Testing scenario solutions

## Scenario 1

Scale/distribute generator, validate client latency and repeat; do not attribute client limit to server.

## Scenario 2

Use open-loop schedule or report offered load and coordinated omission.

## Scenario 3

Mix cold keys, writes and realistic skew; measure separate cache/backend cohorts.

## Scenario 4

Inspect queue draining, retry/backoff, connection pools and capacity scale-in hysteresis.

## Scenario 5

Use isolated dataset/tenant, idempotent cleanup and explicit safe scope; stop and reconcile impact.
