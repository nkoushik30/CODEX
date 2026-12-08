# Java abstraction and interfaces practice

Complete each check with the listed runnable fixture or a local scratch example, then compare with [worked solutions](solutions/practical-tasks.md).

1. Model a caller that depends on PaymentGateway and accepts a fake lambda. Prove it does not construct LocalGateway itself.
2. Add a new gateway whose policy approves exactly 5,000 cents. Keep common reference validation.
3. Implement two unrelated interfaces with a shared default method name. Resolve the conflict explicitly.
4. Use a static factory method and a constructor to compare validation paths.
5. Inspect a sealed Result with pattern matching and account for both permitted results.
6. Attempt to add an unpermitted direct Result implementation.
7. Show a functional interface accepted by a method taking PaymentGateway.
8. Draw ownership of wrapper, gateway and immutable request during a call.
9. Add a gateway output with the wrong reference and prove boundary rejection.
10. Add a nested helper for gateway configuration and state why it is nested.
11. Compare abstract class and interface for provider lifecycle and multiple contracts.
12. Design a decline reason for insufficient funds without leaking raw provider diagnostics.
