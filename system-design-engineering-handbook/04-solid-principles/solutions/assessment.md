# SOLID principles assessment key

1. One coherent reason/change ownership.
2. Support extension through stable behavior contracts where useful.
3. Subtypes preserve expected base contract.
4. Clients depend on focused interfaces.
5. High-level policy depends on abstractions, not unstable low-level detail.
6. DIP is direction principle; DI is mechanism supplying dependency.
7. Class may own multiple cohesive methods for one invariant/responsibility.
8. Wrapping one stable calculation in layers with no expected variation.
9. Subclass strengthens precondition or weakens postcondition.
10. Methods align with one consumer capability and contract.
11. When stable single implementation and no meaningful change/test boundary.
12. Business rules vs mechanisms such as SQL/HTTP.
13. Boundary that isolates likely change with stable semantics.
14. Select behavior implementation by composition.
15. Same outcomes, invariants, failures, edge cases and idempotency for all implementations.
16. Responsibilities split without ownership create coordinated changes and navigation cost.
17. Multiple behaviors/invalid combinations hidden behind Boolean.
18. No; constructor parameter is enough.
19. Atomicity/consistency/isolation guarantees and transaction scope.
20. Implementations can change behind stable contract with shared tests.
21. They do not verify DB/network/framework behavior.
22. Indirection and maintenance cost without current benefit.
23. Keep contract stable, add implementation, run compatibility/contract tests and switch carefully.
24. No; service boundaries depend on operational/domain ownership.
25. Composed policy determines discount; invalid output rejected.
26. Add another implementation and run same contract/total tests.
27. Identify which business or technical change requires editing module.
28. Extension flexibility versus indirection/testing/complexity.
29. Future maintainability, integration and production operations.
30. Unit contract evidence plus design review/change history and integration behavior. One fixture cannot prove future maintainability.
