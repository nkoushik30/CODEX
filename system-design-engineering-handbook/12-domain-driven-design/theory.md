# Domain-Driven Design

Domain-Driven Design (DDD) aligns software models with domain knowledge through iterative collaboration between domain experts and engineers. It is useful when business rules are complex and changing; it is unnecessary ceremony for a simple CRUD application. Use the ubiquitous language in conversation, requirements, code names and tests, and revise it when the model fails to explain observed behavior.

## Strategic design

A bounded context is an explicit boundary within which a model and language are consistent. A context map records relationships between contexts: upstream/downstream, shared kernel, customer/supplier, conformist, anti-corruption layer, open host service or published language. These are organizational and integration choices, not network topology mandates. A single deployable may contain multiple contexts; a service per context is not required.

Distinguish core domain (differentiating business capability), supporting subdomains, and generic subdomains. Assign ownership based on language, rules, change rate and data authority. Avoid one universal model when departments use identical words with different meanings. Define translation and ownership explicitly at integration boundaries.

## Tactical design

An entity has identity and lifecycle; a value object is defined by its attributes and is typically immutable. An aggregate is a consistency boundary with a root that protects invariants and controls mutation. Keep aggregates small enough to avoid contention; transactions normally update one aggregate, while cross-aggregate workflows use eventual consistency, domain events and process managers/sagas.

Repositories expose persistence for aggregate roots, not arbitrary tables. Domain services hold domain operations that do not naturally belong to one entity/value. Application services coordinate use cases and transactions. Domain events describe facts that happened; integration events are versioned contracts for other contexts and should not expose internal object graphs. An anti-corruption layer translates external models to local concepts.

## Discovery and validation

Use event storming or example mapping to uncover commands, events, policies, aggregates, exceptions and hotspots. Write examples as executable acceptance criteria. A context map should name each owner, direction, language contract, consistency expectation, failure and migration path. Verify ownership by tracing writes and enforcing architectural tests; a diagram alone does not create a boundary.

## References

- [Domain Language glossary](https://www.domainlanguage.com/ddd/)
- [Microsoft DDD microservice guide](https://learn.microsoft.com/en-us/azure/architecture/microservices/model/domain-analysis)
- [Martin Fowler: Bounded Context](https://martinfowler.com/bliki/BoundedContext.html)
