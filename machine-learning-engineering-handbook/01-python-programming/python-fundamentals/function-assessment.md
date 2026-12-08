# Python functions and scope assessment

Answer and use the [worked answer key](solutions/function-assessment.md). Then run the fitting demonstration and reproduce one failure with a synthetic fixture.

## Concepts

1. Explain executing a definition versus executing a function body.
2. Distinguish argument and parameter.
3. Why can mutations propagate through parameters but rebinding does not?
4. How does tuple return unpacking work?
5. Explain positional-only, keyword-only and mixed slots.
6. Explain variadic arguments at definition versus unpacking at call.
7. Which binding errors happen before the body runs?
8. Why avoid mutable defaults?
9. When should a private sentinel be preferred over `None`?
10. Define typical local, enclosing, global and built-in lookup.
11. What can cause UnboundLocalError despite a same-named global?
12. Compare global/module state with nonlocal/enclosing state.
13. Define late binding in a closure.
14. Why does a fitted transform not refit when held data arrives?
15. Compare the fixture's O(n) fit storage to an online approach.

## Calculations and predictions

16. Compute mean and population scale for `[1,3]`.
17. Standardize 9 using the preceding training data.
18. Give the fixture output for training `[2,2]` and serving 3.
19. Predict `clip(8, limit=2)` and `clip(8,2)`.
20. Predict `clip(value=8)` under the existing contract.
21. What returns from `def test(): pass`?
22. Predict `[fn() for fn in [lambda: i for i in range(3)]]`.
23. Two fresh batch counters receive first(5), second(0), first(1). Record states.
24. Predict two `append` calls whose shared default list accumulates one value each.
25. For training `[0,4]`, compute transform of `-2`.

## Debug

26. A classifier accepts `train=[...]` even though API has positional-only input.
27. A local value cannot be read before assignment while a module value exists.
28. A wrapper coalesces `TypeError` and `ValueError` so users can't distinguish wrong position and nonfinite data.
29. Two production jobs share custom defaults enqueued with one wrapper.
30. The feature transform appears to move mean closer to held-out data with each invocation.

## Applied design

31. Design a signed/versioned artifact preflight that avoids code loading.
32. Add model evaluation showing immutable fit behavior and no leakage.
33. Write a clearer signature for a required sample, optional named finite policy and optional named unit.
34. Design a nested diagnostic checker with scopes that make concurrent work count safely.
35. Explain limits of reconstructing training means from split aggregates with separate holder closures.
