# Behavioral Design Patterns

Behavioral patterns organize communication and responsibility among objects. This lesson compares Strategy, Observer, Command, State, Template Method, Chain of Responsibility, Mediator, Iterator, Visitor and Memento. Choose a pattern when it clarifies a change boundary; avoid turning a small conditional into an unnecessary object graph.

## Select by what varies

Use Strategy when an algorithm varies behind a stable contract; make selection explicit and validate configuration. Observer decouples event producers from listeners, but synchronous listeners affect latency and failures, while asynchronous delivery requires persistence, ordering and retry policy. Command packages a request for queuing, audit or retry; retries require idempotency and a clear result lifecycle. State makes valid transitions explicit and rejects illegal transitions rather than scattering conditionals. Chain of Responsibility is useful for ordered handlers with clear stop/continue semantics.

Template Method fixes an algorithm skeleton while subclasses customize steps, but can create inheritance coupling. Mediator centralizes coordination but can become a god object. Iterator defines traversal without exposing representation. Visitor adds operations across a stable type hierarchy but adding new element types becomes costly. Memento captures state for undo while requiring explicit ownership, privacy and storage bounds.

## Distributed-system cautions

These are in-process object patterns. An Observer is not a durable message broker; Command is not automatically exactly-once; a State object does not make persistence atomic; and a Strategy registry is not authorization. For remote side effects, define timeout, idempotency key, delivery semantics, ordering, backpressure and observability at the service boundary.

The Java fixture exercises Strategy selection and observer notification synchronously. It does not model durable delivery, thread safety or distributed execution. References: [Refactoring Guru behavioral patterns](https://refactoring.guru/design-patterns/behavioral-patterns), [Java Flow API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/Flow.html).
