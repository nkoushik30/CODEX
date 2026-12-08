# Production Spring Boot scenarios

## Scenario 1

All actuator endpoints are exposed publicly for convenience.

State assumptions, failure modes and acceptance evidence.
## Scenario 2

A database outage causes liveness restart storm.

State assumptions, failure modes and acceptance evidence.
## Scenario 3

Shutdown kills a long-running request mid-write.

State assumptions, failure modes and acceptance evidence.
## Scenario 4

A migration drops a column before old pods stop.

State assumptions, failure modes and acceptance evidence.
## Scenario 5

A single health endpoint conflates service readiness and process liveness.

State assumptions, failure modes and acceptance evidence.
