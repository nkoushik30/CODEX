# Python object-oriented feature processing worked practice

Compare with the [tasks](../practical-tasks.md).

1. FeatureRow((1, 2)) twice gives distinct instances with equal normalized values and both lengths 2.
2. Pass a list, a tuple with a list, a bool and a nonfinite value in distinct cases. Each constructor rejects. Assigning values on a valid row raises FrozenInstanceError.
3. Set self.cache to a new dict in __init__, then write one cache and assert the other is empty. A shared version attribute defined on the class is available to both.
4. Construct two instances, record one transformation in the first and assert zero events for the second. The shared class list fails this isolation, while a new list in __init__ passes.
5. Scale(2, 0.5) and Scale.halve(2) expose equal config. In a compatible subclass halve returns that subclass, while require_width needs an explicit row and width.
6. Compare len(row) with FeatureRow.__len__(row), show a factory as a method bound to its class, and call Transform.require_width(row, 2) with no instance argument.
7. Return the original immutable row. Test that values and width remain valid for widths 1 and 3 and that the original object is safe to reuse.
8. A subclass with an apply declaration can be instantiated despite a wrong signature. Call through Pipeline and observe TypeError or use a type checker, then restore the correct callable contract.
9. For (4,-1), scale then clamp produces (1,-0.5), while clamp then scale produces (0.5,-0.5). Include a separate case where both stages act as identity for the values.
10. For this model configure a fixed width alongside the ordered stages. Test the expected width, wrong width and a width-breaking stage and allow no successful output when rejected.
11. Instrument a shared tail and preserve signatures. Cooperative super follows the MRO and executes the tail once. Calling both parent implementations directly can invoke the common tail multiple times.
12. A new class inheriting SchemaChecked then Auditable gives the order itself, SchemaChecked, Auditable, Trace, object and emits schema then audit.
13. Rebinding the field raises FrozenInstanceError. Appending to the shared list still changes contents. Use a tuple of immutable elements for detached feature data.
14. Keep a parser and writer outside the stage contract. Inject an immutable transform into Pipeline. Build separate tests for successful parse, applied values and accepted artifact transfer.
15. Add a test-only SignFlip stage, return a valid row with same width and ensure inputs do not mutate. Combine it with Scale and compare exact outputs.
16. Supply a Transform subclass with a recorded apply call. A Pipeline test can check the correct feature row passed to it without depending on persistence, fitting or other responsibilities.
