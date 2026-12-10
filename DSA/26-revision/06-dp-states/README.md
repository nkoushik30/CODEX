# DP state identification

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. DP state identification is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

A state is sufficient when two histories with the same state have identical feasible future choices and incremental objective. Define meaning, domains, transition, base and evaluation order before coding. Optimize storage only after identifying which previous layer every transition reads.

## C — Visual reference

| Future depends on | Candidate state | Common missing dimension |
|---|---|---|
| Prefix position | dp[i] | Previous choice/state |
| Two text prefixes | dp[i][j] | Match semantics/base rows |
| Capacity and items | dp[item][capacity] | Once versus repeat availability |
| Interval boundaries | dp[l][r] | Last split/remaining context |
| Tree child choices | dp[v][taken] | Parent constraint |
| Visited vertices | dp[mask][last] | Current endpoint |
| Digit prefix restrictions | dp[pos][tight][started][...] | Leading zeros/property state |
| Transaction rules | dp[day][holding][budget] | Fee/cooldown phase |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../../19-dynamic-programming/examples/DpPatterns.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

House robber[2,7,9,3,1] uses max(skip,take), answer12. Two-text LCS(ab,ac) is1 with zero empty-prefix row/column. Boundary: zero capacity may still permit zero-weight items under some knapsack contracts; initialization must match feasibility. In-place ascending0/1capacity updates can reuse an item illegally.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

A state is sufficient when two histories with the same state have identical feasible future choices and incremental objective. Define meaning, domains, transition, base and evaluation order before coding. Optimize storage only after identifying which previous layer every transition reads.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Future edge costs depend on the current endpoint, so mask alone loses necessary information. Downward capacity order reads values before the current item’s update, preserving single use; upward order permits unbounded reuse. Consult the canonical knapsack lesson for zero-weight policy.

## M — Exercises

Exercise: explain why TSP needs last vertex in addition to visited mask and why0/1knapsack scans capacities downward. [Separate answer](../SOLUTIONS.md#6-dp-states).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../05-graph-selection/README.md) · [Next lesson](../07-binary-search/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
