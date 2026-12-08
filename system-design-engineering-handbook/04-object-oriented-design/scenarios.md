# Object-oriented design scenarios

## OOD-01 · Mutable status corruption
Controllers directly set order status and create impossible transitions. Move invariant to the owner.

## OOD-02 · Inheritance breaks adapter
A file adapter inherits a database adapter and violates retry/error expectations. Recompose contract.

## OOD-03 · Giant booking service
One class validates, persists, charges, emails and formats HTTP. Split by ownership and transaction boundaries.

## OOD-04 · Test-only interface explosion
Every class has a one-implementation interface. Decide which boundaries merit abstraction.

## OOD-05 · Shared mutable domain object
One entity instance is shared across threads and fields race. Define safe ownership and update strategy.
