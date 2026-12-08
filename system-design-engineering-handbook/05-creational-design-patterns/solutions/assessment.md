# Creational design patterns assessment key

1. Delegate construction variation to a creator method.
2. Create compatible families of products.
3. Assemble configured object step by step.
4. Create by copying existing configured instance.
5. One instance within chosen scope; hidden global state/lifecycle/test coupling risks.
6. Simple required fields and clear invariants.
7. Named variants, cache or validation.
8. Many optional values/clarity without ambiguous overloads.
9. Required fields, ranges and cross-field invariants before result creation.
10. Top-level object copied while nested references shared.
11. Deep-copy them or use immutable members.
12. State leaks across tests/users and lifecycle is hidden.
13. Application-scoped managed component with explicit close lifecycle.
14. Related adapters/objects from one implementation family.
15. Many positional overloads make arguments unclear.
16. Allowlisted config mapped to compatible typed provider.
17. Explicit caller/factory/application owner in contract.
18. Avoid partial resource acquisition/leak.
19. Exercise each enum/config mapping and invalid branch.
20. One stable implementation/no real construction variation.
21. Creation, ownership, use, shutdown and failure cleanup.
22. Bind all dialect-specific collaborators from one factory/configuration.
23. Prevent post-validation mutation and unsafe sharing.
24. Enum-selected formatter and validated immutable options builder.
25. Plugin loading, framework lifecycle, external resource cleanup and production maintainability.
26. Close acquired resources in reverse order and surface primary/suppressed failures.
27. Concrete construction complexity/variation/ownership problem.
28. Additional code/indirection and mutable builder state.
29. Replace with direct construction and simplify tests/wiring.
30. Unit contracts plus lifecycle/integration tests for real resources; local fixture validates only small construction behavior.
