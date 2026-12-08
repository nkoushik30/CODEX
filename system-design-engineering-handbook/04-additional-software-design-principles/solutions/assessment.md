# Additional software design principles assessment key

1. Avoid repeated knowledge that should evolve together.
2. Different policies/owners/change cadence despite similar implementation.
3. Defer unvalidated speculative capability.
4. Security, known failure handling, capacity and observability requirements.
5. Fewest moving parts that satisfy functional and operational constraints.
6. Detect invalid state close to source and fail clearly.
7. Recoverable request validation errors should return controlled response.
8. Predictable behavior for caller.
9. Isolate responsibilities with different ownership/change.
10. Dependence on deep collaborator internals.
11. Clear composition/value chains.
12. Name duration/size units and use validated types/fields.
13. Catch bad deployment before serving traffic.
14. Return controlled error before side effects.
15. Indirection, cognitive load and change burden without real extension need.
16. Coordinated changes/releases and semantic friction.
17. No mutation of config after validated construction.
18. Attempt count/delay ranges inconsistent or nonpositive/cap below base.
19. Simplicity must still honor operational contract.
20. Staged compatible deploy with rollback path.
21. Explicitly state contract behavior and test it.
22. It can hide invariant violation and misclassify failure.
23. Compare domain semantics, ownership and required synchronized change.
24. Config range validation and capped delay arithmetic.
25. Actual retry network behavior, randomness, resilience and service load.
26. Check minimum/maximum config, delay sequence and out-of-range attempt index.
27. State risk/change axis and measurable expected outcome.
28. Added abstraction, duplication, migration or coupling.
29. Units/fields become opaque and invalid combinations easy.
30. Unit evidence plus service-level rollout/failure tests and design review. Config arithmetic alone cannot establish system reliability.
