# Complexity comparisons and quantifiers

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Complexity comparisons and quantifiers is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Count total transitions, maximum simultaneously live state and emitted output separately. Expected bounds average over a stated randomness/distribution model; amortized bounds cover sequences; worst-case bounds every legal instance. BigInteger operations include operand bit widths.

## C — Visual reference

| Technique | Time | Auxiliary / output notes |
|---|---|---|
| Binary search | O(log n) | O(1), sorted/random-access input |
| Merge sort | O(n log n) | O(n)buffer, O(log n)recursive stack |
| Hash lookup scan | Expected O(n) | O(n)entries, object overhead |
| BFS / adjacency DFS | O(V+E) | O(V)work plus adjacency storage |
| Heap top-k | O(n log k) | O(k), plus output |
| Subset enumeration | Θ(n2^n)copied output | O(n)path/stack besides output |
| Permutations | Θ(n·n!)copied output | O(n)path/stack besides output |
| DP grid | O(rows·cols) | Full table or safe rolling rows |
| Fenwick | O(log n)op | O(n)storage |
| HLD path sum | O(log² n) | O(n)index |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Two pointers moving only forward take at most2n endpoint moves, not n². Two independent nested loops each spanning n do take n². Boundary: O(n)subset recursion depth coexists with exponential work/output. A best-case early return does not change worst-case scan cost.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Count total transitions, maximum simultaneously live state and emitted output separately. Expected bounds average over a stated randomness/distribution model; amortized bounds cover sequences; worst-case bounds every legal instance. BigInteger operations include operand bit widths.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Every index is pushed once and popped at most once, so total stack operations are O(n). Subsets have2^n results with average n/2members, giving Θ(n2^n)copied output; only one O(n)path exists at a time.

## M — Exercises

Exercise: derive subset output cost and explain why a nested monotonic-pop loop is linear. [Separate answer](../SOLUTIONS.md#3-complexity-tables).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../02-java-collections/README.md) · [Next lesson](../04-pattern-table/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
