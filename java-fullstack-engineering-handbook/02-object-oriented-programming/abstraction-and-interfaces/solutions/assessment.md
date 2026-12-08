# Abstraction and interfaces assessment answer key

Compare against the [assessment](../assessment.md).
1. A focused PaymentGateway contract.
2. State, guarded behavior and an abstract extension point.
3. One.
4. No.
5. Qualify it with the declaring interface.
6. Implement the method explicitly.
7. Which direct subtype implementations are allowed.
8. No, mutable components remain mutable.
9. Replace providers at a composition boundary.
10. Local behavior against its declared fake contract.
11. An explicit Declined result.
12. The result reference matches the request reference.
13. A provider timeout.
14. Maps provider details into the application contract.
15. Keep consumer contracts focused.
16. Policy depends on abstractions supplied from the boundary.
17. Accepted.
18. Declined with policy_declined.
19. IllegalArgumentException in record construction.
20. IllegalStateException from validated wrapper.
21. Yes.
22. No, unless that class is abstract.
23. Consumers and exhaustive switches must be reviewed and recompiled.
24. No, model retryable/unavailable outcomes separately.
25. Its record component values.
26. At the adapter boundary, preserving a safe category.
27. Use a fake and assert request and output. Keep external side effects outside test.
28. Evolve sealed hierarchy with consumer updates and compatibility plan.
29. Adapter owns and documents construction, closure and reuse policy.
30. Carry stable operation identity and define idempotency semantics.
