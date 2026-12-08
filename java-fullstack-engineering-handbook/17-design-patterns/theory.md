# Design Patterns in Java

Patterns are reusable structures for recurring design forces, not mandatory templates. Identify the change, coupling or object-creation problem first; compare simpler code and state the consequences. Use current Java language features and favor clear contracts over pattern ceremony.

## Creational patterns

Factory Method delegates construction to subtype/implementation; Abstract Factory creates related product families; Builder assembles complex objects with validation; Prototype clones configured objects; Singleton restricts instance count but can hide global mutable state and complicate tests. Dependency injection often replaces hand-built service locators.

## Structural patterns

Adapter translates an incompatible API; Bridge separates abstraction from implementation; Composite represents tree structures uniformly; Decorator wraps to add behavior; Facade provides simpler subsystem entry; Flyweight shares intrinsic state; Proxy controls access/lazy/remote behavior. Keep wrappers transparent regarding exceptions, identity, thread-safety and resource lifetime.

## Behavioral patterns

Strategy encapsulates interchangeable algorithms; Template Method defines steps with override hooks; Observer publishes changes; Command packages a request; Iterator traverses; State models lifecycle; Chain of Responsibility passes handling; Mediator centralizes interaction; Visitor adds operations over stable object structures; Memento captures restorable state. In event-driven/concurrent systems, define ordering, reentrancy, failure and memory retention.

## Selection and Java implementation

Use interfaces/records/sealed hierarchies where they simplify domain constraints. Avoid reflection-heavy generic factories unless needed. Favor composition for runtime variation. Ensure equals/hashCode consistency for value types and thread-safety of shared state. Patterns interact with dependency injection, transactions, asynchronous execution and serialization. Test externally visible contract and edge cases rather than class names. Refactor incrementally and document pattern purpose and alternative.

## References

- [Refactoring.Guru design patterns](https://refactoring.guru/design-patterns)
- [Java records](https://docs.oracle.com/javase/21/language/records.html)
- [Effective Java](https://www.oreilly.com/library/view/effective-java-3rd/9780134686097/)
