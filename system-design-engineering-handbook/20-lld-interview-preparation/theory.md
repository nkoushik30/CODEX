# Low-Level Design Interview Preparation

LLD interviews assess how requirements map to classes/modules, APIs, state, invariants and interactions. Begin with scope and use cases, then model domain concepts and concurrency before selecting patterns. A pattern is useful only when it clarifies a real variation or dependency boundary.

## Design method

Clarify functional requirements and edge cases. Identify entities/value objects, ownership and invariants. Define interfaces and state transitions. Walk through primary/alternate sequences. Address persistence/transaction boundaries, concurrency, errors, idempotency and security. Estimate time/space complexity for core algorithms. Add tests for invariants, boundaries and interleavings.

## Common exercises

Parking garage: allocation, ticket lifecycle, fee policy and concurrent spot reservation. Elevator: request scheduling, safety state, fairness and event concurrency. Rate limiter/cache: time source, bucket/eviction, thread safety and bounds. Payment API: explicit state machine, idempotency, external processor port, reconciliation and errors.

Use composition and dependency injection for meaningful boundaries. SOLID helps identify responsibilities and dependency direction; avoid interface proliferation. State trade-offs around inheritance, patterns, mutability and testability.

## References

- [Refactoring.Guru design patterns](https://refactoring.guru/design-patterns)
- [SOLID principles](https://martinfowler.com/bliki/SOLID.html)
- [Java concurrency tutorials](https://docs.oracle.com/javase/tutorial/essential/concurrency/)
- [Effective Java](https://www.oreilly.com/library/view/effective-java/9780134686097/)
