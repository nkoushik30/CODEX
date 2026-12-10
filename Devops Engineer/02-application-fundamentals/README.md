# Phase 2 — Application and system fundamentals

See the [detailed phase guide](../DETAILED-GUIDES.md#phase-2--application-and-system-fundamentals) for clear theory, request-flow examples, commands, failure cases, practical tasks and interview questions.

This phase makes infrastructure work understandable at the application boundary: what gets built, how it serves requests, where it stores state, and how teams release it safely.

## Modules

- [Application lifecycle and architecture](application-lifecycle-and-architecture/README.md)
- [APIs, configuration and health](apis-configuration-and-health/README.md)
- [Builds, dependencies and artifacts](builds-dependencies-and-artifacts/README.md)
- [Web servers, databases and caching](web-data-and-caching/README.md)
- [Distributed systems and resilience](distributed-systems-and-resilience/README.md)

The phase inventory also includes Agile/DevOps practices, authentication/authorization, environment promotion, messaging, stateless/stateful design and the Twelve-Factor App. These topics should be integrated into the modules and labs as the phase is expanded.

## Learning outcomes

A learner should be able to build and test a small service, explain its request path and configuration, package its dependencies reproducibly, distinguish application health from process health, and describe how state and failure affect scaling and deployment.

## Practice sequence

1. Trace a request from client through proxy to application and database.
2. Make configuration explicit per environment without embedding credentials.
3. Build a versioned artifact and prove the artifact tested is the artifact promoted.
4. Add liveness/readiness semantics and graceful shutdown.
5. Simulate dependency timeout and ensure errors are bounded and observable.

## Assessment

Deliver a small service with a documented API, automated tests, pinned dependencies, environment-based configuration, a health endpoint, a build artifact, and operational notes. Demonstrate one controlled failure and explain the evidence and recovery.
