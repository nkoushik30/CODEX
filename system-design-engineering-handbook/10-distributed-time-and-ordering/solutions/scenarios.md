# Distributed Time and Ordering scenario solutions

## Scenario 1

Do not sort wall times as causal truth; define per-key sequence or logical relation and handle late events.

## Scenario 2

Use monotonic clock for elapsed deadlines and record wall time separately for display/audit.

## Scenario 3

Explain scalar comparison imposes order but does not prove causality; use vector clocks if concurrency matters.

## Scenario 4

Narrow requirement to per-entity/partition order and scale sequence authorities.

## Scenario 5

Treat client time as untrusted metadata; assign server-side order for correctness.
