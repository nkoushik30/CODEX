# Case Study: Parking Lot

This worked low-level design case turns parking and ticket requirements into an explicit object model and state flow. Scope is a single lot with a fixed set of generic spots; pricing, payment and vehicle-size rules are extension questions. The executable fixture is intentionally one JVM and in-memory. This document describes the production design choices that the fixture does not implement.

## Requirements and assumptions

A driver parks in an available spot and receives a ticket. Exit consumes an active ticket and makes its spot available. Duplicate spot IDs, unavailable spots and unknown/completed tickets are rejected. Assume one lot, no pricing in the core state transition, and concurrent requests may occur in production. Availability is a derived count; it must not be the authority for allocating a spot.

## Domain model and invariants

`Spot` has stable identity and occupancy state. `Ticket` has stable ID, assigned spot and lifecycle. The lot coordinates assignment and release. Core invariants: at most one active ticket per spot; active ticket implies occupied spot; a ticket completes at most once; a failed park creates neither ticket nor occupancy. In the local fixture, maps model the state and a sequence generates ticket IDs. IDs must instead be durable/unique in a multi-process deployment.

## API, atomicity and persistence

A minimal API is `addSpot(Spot)`, `park(spotId) -> Ticket`, `exit(ticketId)`, and `availableCount()`. A production `park` must atomically claim an available row and insert a ticket in one transaction. Enforce uniqueness for active spot assignment in the database; check affected-row counts to handle contention. `exit` should transition an active ticket once and free its spot in one transaction. Use an idempotency key or return prior completion for retried exit requests.

A reservation may expire, so add an explicit `HELD -> OCCUPIED -> RELEASED` policy with timestamps, scheduled expiration and race-safe transition. Payment is a separate workflow: persist a payment intent with a stable idempotency key, reconcile ambiguous timeouts and release capacity only according to a documented business rule. Do not hold a database transaction open during a remote payment call.

## Extensions, observability and tests

For vehicle size, represent spot capabilities and use a deterministic compatibility allocator; fairness and reserved accessible/EV capacity become policies. For multiple floors/lots, include location in identity and route allocation. Monitor occupancy, allocation conflicts, stale holds, duplicate requests, exit/payment failures and reconciliation lag. Tests include full/empty lot, duplicate IDs, repeated exit, unavailable spot, concurrent allocation, process restart, database rollback and provider timeout. The included Java fixture covers only local sequential behavior. References: [Java concurrency](https://docs.oracle.com/javase/tutorial/essential/concurrency/), [PostgreSQL constraints](https://www.postgresql.org/docs/current/ddl-constraints.html), [AWS idempotent operations guidance](https://docs.aws.amazon.com/prescriptive-guidance/latest/cloud-design-patterns/idempotent.html).
