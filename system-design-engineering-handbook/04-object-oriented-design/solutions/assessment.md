# Object-oriented design assessment key

1. Private representation with operations preserving invariants.
2. Caller-facing contract that omits irrelevant implementation detail.
3. Collaborator assembly versus subtype relationship.
4. Contract-based behavior supplied by different implementations.
5. Entity has stable identity; value object compares immutable values.
6. Keep related responsibilities/behavior together.
7. Dependency strength/change propagation.
8. Subtype preserves expected supertype behavior/contracts.
9. Real substitution seam, module boundary or meaningful alternative implementation.
10. Required collaborators and ownership become visible at construction.
11. Condition that must hold across valid state changes.
12. Centralizes and protects transitions from invalid callers.
13. Simpler safe sharing; shallow immutable containers may still contain mutable values.
14. State/transaction consistency boundary owned as a unit.
15. Rules spread into controllers/services and can be bypassed.
16. By behavior/change ownership and transactional boundary, not arbitrary size.
17. Application contract mapped to infrastructure implementation.
18. Other callers bypass UI and concurrent updates race.
19. Shared contract suite for outcomes, errors, ordering/idempotency and consistency.
20. Stale update overwrite under version-based contract.
21. Constructor-supplied dependencies, avoid mutable globals/service locator.
22. Shared mutable state, ownership, publication, lock and interruption guarantees.
23. Keep protocol changes separate from domain rule changes.
24. Repeating same command has same intended result/effect.
25. Local object may be stale/transaction may abort; DB constraints are durable authority.
26. In-memory reservation lifecycle transitions.
27. Concurrent transactions, persistence, API compatibility and recovery.
28. Only one stable implementation with no meaningful substitution seam.
29. Cross-process transition correctness and durable idempotency.
30. Unit behavior plus persistence-backed concurrent integration/failure tests. The local object alone does not prove DB invariant preservation.
