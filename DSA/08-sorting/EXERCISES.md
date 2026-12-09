# Sorting — exercises

Attempt before [SOLUTIONS.md](SOLUTIONS.md). State domain, mutation, ordering, stability, workspace, invariants/progress and normal/boundary traces. Validate permutation preservation as well as sortedness; use observable payload identities for stability.

1. Implement bubble/selection/insertion/halving-gap Shell; compare all with a library and distinguish sorted/reversed work and instability counterexamples.
2. Implement int and generic stable merge with ordered-halves skipping. Verify key-only equal-record order and linear comparison behavior on sorted inputs; include buffer/stack allocation costs.
3. Implement Lomuto, Hoare and three-way partitions with their different return contracts; validate each subrange and preserve outside cells/multiset. Build all quicksort variants using smaller-side recursion and reproduce the seed42 trace.
4. Implement bottom-up heap sort; prove linear build and sorted-suffix extraction with empty/equal/extreme values.
5. Implement range-budgeted counting, full signed radix and normalized-double bucket sorting. Include MIN/MAX range rejection, stable byte passes, signed zeros/NaN/endpoints, uniform-versus-concentrated cost assumptions.
6. Count inversions/reverse pairs without mutating input; compare every pair directly and include sorted negatives[-4,-3] and int-doubling overflow.
7. Demonstrate Java object/list stability, safe extreme comparators, null policy, reversed/secondary order, fixed-size sortable versus immutable lists. Choose a sort for stable records, tiny runs, wide signed ints and tight memory.
8. Reuse the canonical cyclic sorter on all permutations through6. Check invalid range before mutation and allowed duplicate partial mutation; distinguish its1..n permutation contract from general sorting/missing-value variants.

Full source/test links are in [the lesson route](README.md). No learner progress is prechecked; candidate metadata/access and online acceptance remain unverified.
