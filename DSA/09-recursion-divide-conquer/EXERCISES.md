# Recursion — exercises

Attempt before [SOLUTIONS.md](SOLUTIONS.md). For every recursive function state contract, base, decreasing measure, frame state, work before/after calls, time/output/stack/numeric costs and normal/boundary traces.

1. Implement functional, accumulator-tail and iterative factorial plus mutual even/odd. Check independent small results and explain why BigInteger/tail syntax does not guarantee bounded memory or stack-free execution.
2. Draw call trees and derive recurrences for linear/balanced sums, recursive binary, subsets, merge and quick; distinguish all calls from the longest live path and include output copying.
3. Implement functional/parameterized array sum and optional maximum; test empty/negative/extreme values. Reverse/check raw string units recursively and compare iterative conversion with a direct unit mapping, including surrogates.
4. Generate exclude-first positional subsequences/subsets with immutable leaf copies and undo. Include empty/duplicate-content outputs, exact/insufficient budgets and mask-order comparison.
5. Reproduce shared recursive binary/merge/quicksort with their precise ranges/partition contracts. Explain split/solve/combine and why the recurrences/stack differ.
6. Simulate balanced sums with explicit phase/return stacks and compare with recursive/loop outputs. Safely test deep iterative/balanced alternatives without asserting one universal recursion limit or deliberately triggering StackOverflowError.

Complete source/test links are in [the route](README.md). Learner progress is not precompleted; practice metadata/access and online acceptance remain unverified.
