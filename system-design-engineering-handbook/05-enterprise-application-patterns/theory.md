# Enterprise Application Patterns

Enterprise application patterns organize application logic around business use cases, persistence, transactions and external interfaces. This chapter compares Service Layer, Domain Model, Transaction Script, Repository, Data Mapper, Unit of Work, Identity Map, DTO, Table Module and CQRS. A pattern is useful when it makes a change boundary or invariant clearer; using every pattern adds indirection and maintenance cost.

## Organizing business behavior

A Service Layer exposes application operations, coordinates authorization, transactions and domain behavior, and translates outcomes for callers. Transaction Script is direct and effective for simple procedures but can duplicate rules as workflows grow. A rich Domain Model places invariants with the state they protect, but should not depend on transport or database frameworks. Keep validation at trust boundaries and business invariants in an authoritative layer.

## Persistence patterns

Repository gives callers a collection-like domain view but should not hide expensive query behavior. Data Mapper separates object model from database schema. Unit of Work tracks changes and commits them in a transaction; its scope must be bounded and explicit. Identity Map prevents duplicate in-memory representations within a unit of work, but is not a distributed cache. DTOs decouple external contracts from internal entities; avoid exposing persistence objects over APIs.

CQRS separates read and write models when workload or consistency needs justify it. It introduces projection lag, rebuild/replay, schema evolution and operational overhead. It does not require event sourcing. For service boundaries, use explicit transaction scope, idempotency and outbox/inbox when cross-process effects must follow a committed write.

The Java fixture models a service-layer boundary with immutable request/response values and an in-memory repository. It does not demonstrate ORM identity maps or database transactions. References: [Martin Fowler, enterprise patterns](https://martinfowler.com/eaaCatalog/), [Microsoft CQRS guidance](https://learn.microsoft.com/en-us/azure/architecture/patterns/cqrs), [Java records](https://docs.oracle.com/en/java/javase/21/language/records.html).
