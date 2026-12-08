# Redis for Java Applications engineering scenarios

## Scenario 1

Cache-aside profile lookup: include versioned keys, TTL jitter, invalidation on write and an origin fallback.

Deliver a design, failure analysis, measurable acceptance criteria, rollback and a short explanation of tradeoffs.
## Scenario 2

Inventory reservation: explain why a cache read followed by decrement is racy and design an atomic server-side operation.

Deliver a design, failure analysis, measurable acceptance criteria, rollback and a short explanation of tradeoffs.
## Scenario 3

Leader lease: show unique ownership tokens, expiry, renewal and a fencing token checked by the protected database.

Deliver a design, failure analysis, measurable acceptance criteria, rollback and a short explanation of tradeoffs.
## Scenario 4

Cache outage: define graceful degradation, load shedding, request coalescing and protection against origin overload.

Deliver a design, failure analysis, measurable acceptance criteria, rollback and a short explanation of tradeoffs.
## Scenario 5

Persistence review: derive RPO/RTO, select AOF/RDB policy and document restore plus replication-lag tests.

Deliver a design, failure analysis, measurable acceptance criteria, rollback and a short explanation of tradeoffs.
