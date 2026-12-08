# Glossary

| Term | Meaning here |
|---|---|
| ADR | Architecture decision record describing a choice, context, alternatives, consequences and verification. |
| Authority | Owner entitled to resolve conflicts for a given set of state and actions. |
| Conditional update | Update that changes state only if a predicate holds at the operation's protected boundary. |
| Constraint | Condition limiting which designs are acceptable. |
| Context diagram | View of actors, the system and external interactions. |
| Failure domain | Group of resources that may fail together for a stated failure type. |
| HLD | High-level design of boundaries, dependencies, data flow and deployment behavior. |
| Idempotent effect | Repeating the same identified operation has the same intended effect within its contract. |
| Invariant | Property that should remain true across all allowed state transitions. |
| LLD | Low-level design of components, contracts and implementation details. |
| Outbox | Durable record of a delivery intent written with the business transaction it describes. |
| RPO | Recovery point objective describing how far back data may be lost during recovery. |
| RTO | Recovery time objective describing how quickly service should be restored after disruption. |
| Writer fencing | Mechanism that prevents a stale or no longer authorized writer from committing changes. |
