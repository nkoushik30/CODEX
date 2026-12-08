# Object-oriented design foundations

Object-oriented design assigns behavior and state to components with explicit responsibilities. Good design follows business invariants and change boundaries; classes are not valuable merely because data is wrapped in objects. This chapter covers encapsulation, abstraction, composition, immutability, polymorphism, identity, cohesion, coupling and dependency boundaries. The Java fixture models a reservation lifecycle with legal state transitions; it is not a persistence or distributed consistency implementation.

## Encapsulation and invariants

Encapsulation keeps representation private and exposes operations that preserve invariants. A caller should not be able to set arbitrary status combinations that violate lifecycle rules. Value objects represent domain values and should validate construction; entities have identity that persists across state changes. Prefer immutable values where practical. If an object is mutable, define ownership, thread-safety and transition semantics.

## Abstraction and composition

An abstraction expresses a stable capability that callers need while hiding implementation details. An interface is useful when multiple implementations or substitutable behavior are expected, not as ceremony for every class. Composition assembles collaborators and often keeps responsibilities clearer than deep inheritance. Inheritance models a real subtype relationship and must preserve base expectations (Liskov substitution). Avoid fragile base classes and overrides that invalidate invariants.

## Coupling, cohesion and dependency direction

High cohesion groups behavior around one responsibility; low coupling limits change propagation. Depend on narrow interfaces at meaningful boundaries. Keep domain policy independent from transport and persistence details where that separation supports change/testing. Avoid both giant service classes and excessive tiny objects with no ownership. Use dependency injection to make dependencies visible and replaceable; do not hide required collaborators in global mutable state.

## Design validation

Test behavior through public operations and invariants, not only getters/setters. Use contract tests for implementations of an abstraction and interaction tests only where collaboration behavior matters. Review the change axis: which rule changes, which object owns it and which callers should remain stable? The fixture verifies allowed/rejected transitions, idempotent repeated commands and a two-thread confirm/cancel race; synchronized operations allow exactly one terminal transition to win. It does not test concurrent transactions, database persistence or API compatibility. [Effective Java (Bloch)](https://www.pearson.com/en-us/subject-catalog/p/effective-java/P200000000138/9780134685991), [Java interfaces](https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html).
