# Object-oriented Python assessment answer key

Compare answers with the [assessment](../assessment.md). Give equivalent answers credit when the reasoning and assumptions are sound.

## Concepts

1. Normally __new__ allocates the object and __init__ initializes it.
2. Class-defined state can be shared across instances, while instance-owned state can remain isolated.
3. A callable associated with a receiver so a regular invocation supplies that receiver.
4. The class used for lookup, enabling inherited factories to construct a compatible derived type.
5. No receiver. It values explicit data and configuration parameters.
6. It identifies implementation-owned detail by Python convention. The contract exposes apply.
7. Perform additional validation or derived state initialization after generated dataclass initialization.
8. No. A frozen field reference can refer to mutable state, so choose immutable children for FeatureRow.
9. Python length operations such as len(row) can invoke the special method defined by the type.
10. An abstract class cannot be instantiated as concrete until abstract methods are implemented, subject to ABC rules.
11. Runtime declaration or name checks do not validate expected output behavior or every method signature.
12. It orders class lookup in the inheritance hierarchy, including shared ancestors.
13. Continue the method search using the receiver's MRO and allow each participating matching implementation a turn.
14. Different stage objects can be reused and rearranged without making a subclass for each combination.
15. E.g. dependency inversion supplies instances of the Transform contract to a Pipeline, avoiding hard dependencies on Scale or ClampUnit.

## Calculations and invariants

16. (1, −1, 0).
17. The first yields (1, −0.5). The second yields (0.5, −0.5).
18. Three under the invariant. Call count is separate from shape.
19. Scaled values (0.5, −4, −1); clamp produces (0.5, −1, −1).
20. 6,000 stage calls, independent of each stage's cost and width.

## Output prediction

21. 2.
22. Raises TypeError.
23. 0.5.
24. Tuple containing audit then schema.
25. True because apply returns the same immutable row.

## Pipeline diagnosis

26. A mutable class attribute or shared constructor argument may be aliased. Give each instance a separately owned collection and regression test.
27. Use immutable scalar tuples or detach/freeze nested data at the ownership boundary.
28. Compare ordered stage versions and actual model inputs on a shared frozen fixture with matching schema.
29. It implements the method but violates output shape. Keep the result postcondition and add a cross-stage contract test.
30. Explicit calls to both parents can repeat the shared tail. Prefer compatible cooperative super and assert observed MRO/order.

## Design scenarios

31. Create a Transform implementing apply, return new values with same shape, and register it in an ordered caller config. Test values, lineage and contract.
32. Keep stateless apply separate. Define optional fittable behavior and freeze training-derived configuration before deployment.
33. Use explicit configuration or purpose-specific cooperative MRO. Document order and verify actual terminal callbacks and semantics through each public entry point.
34. Use approved synthetic fixtures, summarize shape/version and codes, and limit data-bearing representations and logging under the actual data contract.
35. Versioned config, input and output schema, ownership of frozen fitted state, per-model mapping and rollback evidence.
