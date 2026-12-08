# Rate Limiting scenarios

## Scenario 1

A fixed-window limit allows a burst at boundary.

State assumptions, failure handling and measurable outcomes.
## Scenario 2

All API nodes independently allow 100 requests each for a 100 global quota.

State assumptions, failure handling and measurable outcomes.
## Scenario 3

Limiter outage blocks all health/read operations.

State assumptions, failure handling and measurable outcomes.
## Scenario 4

Clients retry 429 immediately.

State assumptions, failure handling and measurable outcomes.
## Scenario 5

NAT users share IP limit and get unfairly blocked.

State assumptions, failure handling and measurable outcomes.
