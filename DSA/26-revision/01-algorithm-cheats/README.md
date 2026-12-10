# Algorithm cheat sheets

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Algorithm cheat sheets is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Choose a candidate by its precondition, then derive the invariant before copying a template. A cheat sheet compresses a proof you already understand; it does not establish a new problem’s correctness.

## C — Visual reference

| Task | First candidate | Critical condition |
|---|---|---|
| One pair sum | Prior-value map | Distinct positions, expected hashing |
| Sorted pair sum | Two pointers | Sorted values |
| Static sum ranges | Prefix sums | No updates |
| Mutable additive ranges | Fenwick | Prefix inverse exists |
| Nearest greater | Monotonic stack | Strictness/tie policy |
| Window extrema | Monotonic deque | Expire by index |
| Unweighted paths | BFS | Unit edge cost |
| Nonnegative shortest paths | Dijkstra | No negative edges |
| Overlapping subproblems | DP | Sufficient state/acyclic dependency |
| Enumerate all choices | Backtracking | Exponential output acknowledged |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Two-sum[3,3],6 uses a prior map and returns(0,1). Window max[1,3,2],k2 gives[3,3]. Boundary:[3],6 is absent; a negative-weight graph invalidates Dijkstra even if a small example appears to work.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Choose a candidate by its precondition, then derive the invariant before copying a template. A cheat sheet compresses a proof you already understand; it does not establish a new problem’s correctness.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

A prior map retains earlier complements; prefix sums retain cumulative addition so ranges subtract; BFS layers retain minimum edge count under unit costs. Removing the corresponding hypothesis requires another argument.

## M — Exercises

Exercise: justify map, prefix sum and BFS choices using the information each retains. [Separate answer](../SOLUTIONS.md#1-algorithm-cheats).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../../25-interview-preparation/18-collaboration/README.md) · [Next lesson](../02-java-collections/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
