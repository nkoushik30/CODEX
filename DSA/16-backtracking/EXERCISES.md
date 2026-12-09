# Backtracking exercises — attempt before opening solutions

All items Not Started. For each implementation specify mutation/resource contracts, prove the prune, provide normal/edge traces, and compare small cases with a different oracle.

1. **State/resources (25min):** Name undo operations for path+used and Sudoku. Distinguish empty result from exhausted search. Explain why depth-only memoization fails for sum search.
2. **Subsets/permutations (35min):** Trace unique subsets[1,1,1]. Explain equal-index permutation order. Predict unique output counts for100 identical values.
3. **Combinations/sums (40min):** Trace[2,2,3],target4 for reuse and single-use. Derive digit min/max bounds. Explain the target/depth distinction.
4. **Queens (35min):** Prove the diagonal formulas, trace n2 and n4, and compare count-only allocation with board enumeration.
5. **Sudoku (60min):** Explain zero-domain contradictions, singleton MRV and successful commit. Design a two-solution detector with an explicit restoration policy.
6. **Grid search (40min):** Trace[[1,0],[1,1]], then contrast global flood-fill visits with route-local visits. Specify code-point word matching.
7. **String generation (40min):** List aba partitions and n2 parentheses. Show an input family with exponential partitions despite quadratic preprocessing.
8. **Graph constraints (60min):** Compute the first branch-and-bound lower bound in lesson08, explain the102→4 incumbent change, and give a path-without-cycle example.

[Separate worked answers](SOLUTIONS.md) · [Chapter](README.md)
