# Pattern identification guide

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Pattern identification guide is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

An observed word is a clue, not a proof. Write a counterexample to the candidate technique before committing. Retain enough boundary state to distinguish futures: a graph DP with an edge budget needs both vertex and budget.

## C — Visual reference

| Observable feature | Candidate | Question that validates it |
|---|---|---|
| Contiguous nonnegative sums | Sliding window | Does removing left never increase sum? |
| Signed contiguous sums | Prefix map/deque | Equality count or shortest threshold? |
| Sorted feasible threshold | Binary answer search | Is predicate monotone? |
| Repeated min/max candidates | Monotonic deque | Is domination permanent? |
| Small n, separable exponential | Meet in middle | Can halves combine efficiently? |
| Prefix dictionary | Trie | Alphabet, multiplicity and output? |
| Fixed tree path updates | HLD | Which merge operation/direction? |
| Known static query batch | Offline sweep/Mo | What summary survives reordering? |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Positive[2,3,1],target5 admits shrinking windows; signed[2,−1,2],target3 requires a different threshold argument. Sorted[1,2,2,4] admits lower-bound search. Boundary: an arbitrary nonmonotone predicate cannot be binary-searched merely because its parameter is numeric.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

An observed word is a clue, not a proof. Write a counterexample to the candidate technique before committing. Retain enough boundary state to distinguish futures: a graph DP with an edge budget needs both vertex and budget.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Equal-sum counting uses prefix frequencies: earlier prefix=current−K. Shortest signed threshold uses ordered/dominance prefix reasoning such as a monotonic deque. Both use prefixes, but their stored summaries and objectives differ.

## M — Exercises

Exercise: distinguish equal-sum subarray counting from shortest signed subarray with sum≥K. [Separate answer](../SOLUTIONS.md#4-pattern-table).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../03-complexity-tables/README.md) · [Next lesson](../05-graph-selection/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
