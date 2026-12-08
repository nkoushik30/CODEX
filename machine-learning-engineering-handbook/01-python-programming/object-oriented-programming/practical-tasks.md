# Python object-oriented feature processing practice

Use the local exercise and scratch variants. Record observed behavior or calculations before checking the [worked solutions](solutions/practical-tasks.md).

1. Construct two feature rows from separate tuples. Assert identity, value equality and lengths.
2. Reject mutable or invalid input values and verify ordinary frozen-instance assignment fails.
3. Create two instances holding independent caches in a scratch class. Verify class metadata remains shared.
4. Replace a mutable class list with per-instance ownership and add a failing isolation test for the old version.
5. Compare direct Scale construction, its bound class factory and the static width helper.
6. Inspect the instance, class and static method call contexts.
7. Implement an identity subclass of Transform and a suite for compatible widths.
8. Measure the effect of replacing an abstract method with an incompatible implementation signature.
9. Reorder Scale and ClampUnit and write an exact regression fixture.
10. Add a per-stage feature schema compatibility check that fails before emitting results.
11. Compare cooperative and explicit base calls in a scratch diamond.
12. Reverse the order of the two mixins and verify both the MRO and trace.
13. Use a frozen dataclass containing a list to show what instance freezing guarantees.
14. Refactor a logging stage that parses, transforms and stores results into separated pieces.
15. Introduce one new transform without changing existing transforms. Record a substitutability check.
16. Write a contract test for dependency inversion and small interfaces.
