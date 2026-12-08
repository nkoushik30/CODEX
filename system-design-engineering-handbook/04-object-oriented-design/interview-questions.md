# Object-oriented design interview bank

| # | Question | Answer | Common mistake | Follow-up |
|---:|---|---|---|---|
| 1 | What is encapsulation? | Keep representation behind behavior preserving invariants. | Getters/setters everywhere. | Invariant? |
| 2 | What is abstraction? | Expose relevant stable capability while hiding detail. | Interface for every class. | Change axis? |
| 3 | Composition vs inheritance? | Assemble collaborators versus model subtype. | Deep hierarchy for reuse. | Substitution? |
| 4 | What is polymorphism? | Different implementations respond through compatible contract. | Type switch everywhere. | Contract tests? |
| 5 | What is entity identity? | Stable identity across lifecycle state. | Compare all mutable fields. | Value object? |
| 6 | What is a value object? | Object defined by immutable values/semantics. | Database row always entity. | Equality? |
| 7 | What is cohesion? | Related responsibilities stay together. | One class per method. | Ownership? |
| 8 | What is coupling? | Degree of dependency/change propagation. | No dependencies at all. | Narrow port? |
| 9 | State Liskov substitution. | Subtype can replace base without violating expected contract. | Only inheritance syntax. | Precondition? |
| 10 | Why favor composition? | Avoid inheriting unsupported behavior and ease collaborator changes. | Always composition. | Tradeoff? |
| 11 | When use an interface? | Meaningful alternative implementations or stable boundary. | Ceremony for testing. | Contract? |
| 12 | What is dependency injection? | Supply required collaborators from outside. | Global service locator. | Testability? |
| 13 | What is an aggregate invariant? | Rule that must hold across owned state transition. | Enforce only in UI. | DB concurrency? |
| 14 | What is an immutable object benefit? | Safe sharing and simpler reasoning. | Immutable collection shallow-copy guarantee. | Mutable elements? |
| 15 | Why avoid an anemic domain model? | Behavior/invariants may scatter from state owner. | Rule that every model has methods. | Context? |
| 16 | How split a large service? | Separate responsibility/change and transaction boundaries. | Split by line count. | Remote call? |
| 17 | What is a port/adapter? | Application-facing contract and implementation mapping external system. | Generic interface for every class. | Error mapping? |
| 18 | What is an invariant? | Condition that must remain true across valid operations. | Validation only at construction. | Transition? |
| 19 | How test state transitions? | Public operation tests for allowed/rejected/idempotent paths. | Testing setters only. | Concurrency? |
| 20 | Why does persistence need versioning? | Prevent stale concurrent writes under chosen optimistic contract. | In-memory lock covers database. | Retry? |
| 21 | What is hidden coupling? | Dependency/global state not explicit in constructor/API. | Assuming static is harmless. | Replacement? |
| 22 | How document thread safety? | State ownership, mutation and synchronization/publication guarantees. | `synchronized` scattered. | Immutable? |
| 23 | What is contract testing? | Verify implementations meet same behavioral interface guarantees. | Testing method existence. | Failure semantics? |
| 24 | Why separate transport mapping from domain? | Prevent protocol details contaminating business invariants. | Duplicate validation without owner. | Error translation? |
| 25 | What does reservation fixture verify? | Local valid/invalid transition and repeated command behavior. | Persistence/concurrency guarantees. | Next test? |
