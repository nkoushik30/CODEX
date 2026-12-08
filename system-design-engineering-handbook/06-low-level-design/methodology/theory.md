# Low-Level Design Methodology

Low-level design turns requirements into object boundaries, APIs, state transitions and testable code. A useful sequence is to clarify scope and non-functional constraints, model use cases and domain invariants, define APIs, assign responsibilities, choose patterns only where needed, plan persistence/concurrency, and validate with examples and failure cases. A class diagram is an aid; it is not proof that the design meets the requirements.

## From requirements to model

Separate functional behavior from latency, throughput, availability, consistency, security and extensibility constraints. Identify actors, commands, queries, entities, value objects and lifecycle transitions. Write invariants in plain language and translate them into constructor validation and operation pre/postconditions. Resolve ambiguous requirements with explicit assumptions. Model ownership and identity before selecting classes.

## API and collaboration design

Keep interfaces small and name operations from the caller's goal. Use immutable values when possible. Prefer composition and explicit dependencies. Avoid exposing mutable collections or persistence entities. Define error categories and retry behavior. For each collaboration, ask who owns validation, transaction scope, idempotency and resource lifecycle. Add sequence diagrams for important flows and state diagrams where lifecycle matters.

## Concurrency, persistence and verification

For shared state, identify atomicity boundary and race conditions. Use synchronization or transactional compare-and-set appropriate to the scope; a local lock is not a distributed lock. Define persistence constraints that enforce invariants under concurrent requests. Tests should cover normal, boundary, invalid, duplicate, reordered and concurrent cases. Review complexity, observability, migration and future change costs. Keep the design proportional to the problem.

This module's methodology is supported by adjacent runnable case studies and a small local state-transition fixture. The fixture is not a substitute for a full interview case solution. References: [UML overview](https://www.omg.org/spec/UML/), [Java concurrency tutorial](https://docs.oracle.com/javase/tutorial/essential/concurrency/), [OWASP input validation](https://cheatsheetseries.owasp.org/cheatsheets/Input_Validation_Cheat_Sheet.html).
