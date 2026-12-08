# Low-Level Design for Java Engineers

Low-level design (LLD) turns functional and quality requirements into objects, interfaces, state transitions, persistence boundaries and tests. Begin with use cases, actors, invariants, scale/concurrency assumptions and error behavior. A class diagram is useful only if it communicates behavior and ownership.

## Object modeling and SOLID

Encapsulation protects invariants; composition often models changeable behavior better than inheritance. Favor small interfaces at meaningful boundaries. Single Responsibility means one reason to change; Open/Closed means extension without unsafe modification; Liskov substitution requires behavioral compatibility; Interface Segregation avoids forcing unused operations; Dependency Inversion places stable policy above details. Apply these as diagnostic heuristics, not numeric checkboxes. Model value objects as immutable when appropriate, entities with identity/lifecycle, and aggregates around transactional invariants.

## Patterns and state

Factory centralizes construction choice; Strategy swaps algorithms behind contract; Adapter translates interfaces; Decorator adds behavior; Observer/event listeners notify subscribers; Builder supports complex immutable construction; Repository isolates persistence; State pattern makes lifecycle transitions explicit. Avoid pattern proliferation and hidden global state. Define state machine states, allowed events, guards, side effects, idempotency and invalid transitions. Use exceptions for exceptional failures and typed results/errors when expected alternatives are part of API.

## Concurrency and testing

Document thread-safety, mutable ownership, lock ordering, happens-before and executor limits. Prefer immutable data, atomic operations or confinement. Avoid holding locks across I/O and bound queues/timeouts. Unit tests target invariants/transitions; contract tests validate boundary; concurrency stress tests require careful tools and repeatability. Use fakes only when they preserve important contract behavior. Database transaction boundaries should align with aggregate invariant; avoid ORM entities leaking across API contracts.

## Design process

Clarify requirements; identify nouns/verbs and ownership; define APIs and invariants; sketch sequence/state diagrams; choose patterns only to address change; implement a vertical slice; test edge cases and concurrency; review coupling and future evolution. Keep diagrams synchronized with code and record decisions/tradeoffs.

## References

- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se21/html/)
- [Effective Java](https://www.oreilly.com/library/view/effective-java-3rd/9780134686097/)
- [UML specifications](https://www.omg.org/spec/UML/)
