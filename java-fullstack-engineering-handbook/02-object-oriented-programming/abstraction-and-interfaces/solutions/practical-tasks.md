# Java abstraction and interfaces worked practice

Compare with [the tasks](../practical-tasks.md).

1. Inject `request -> new Declined(request.reference(), "test")` into a method accepting PaymentGateway and verify a Declined result.
2. Extend RecordingGateway and implement approves with an exact cents test. Test 5,000 accepted and its adjacent amounts declined.
3. Call a chosen default through `InterfaceA.super.method()` in the class, or implement a new result. Compile and test the chosen resolution.
4. Create through the interface factory and direct implementation. Assert every request takes the same validation boundary where required.
5. Handle Accepted and Declined in a switch expression and compile at release 21. Verify the returned receipt or reason.
6. Compilation should reject it because Result's permits clause excludes it. Add a new permitted result only after revising downstream handling.
7. Pass a lambda with one charge body. Confirm @FunctionalInterface still compiles when default and static methods exist.
8. Represent references as aliases, not duplicate objects. Describe who constructs and owns each value and what remains after return.
9. Wrap a fake that returns ORDER-OTHER for ORDER-1. The validation wrapper throws IllegalStateException.
10. Keep it nested only if its visibility and lifecycle belong to this focused API. Make it static if it needs no enclosing SettlementLab instance.
11. Explain the abstract class can share state and a final template operation, while a provider may implement additional interfaces. Test both common guards and multiple interface methods.
12. Map selected provider categories to stable business-safe outcomes and retain sensitive details only under a permitted protected diagnostic policy.
