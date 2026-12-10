# Common mistakes catalogue

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Common mistakes catalogue is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Debug from a violated invariant and earliest divergent state. A minimal counterexample isolates cause. Fix the general rule rather than adding a special case for that one input. Preserve the input contract while minimizing.

## C — Visual reference

| Symptom | Likely cause | Minimal counterexample |
|---|---|---|
| Self-pair | Insert before complement lookup | [3],target6 |
| Wrong duplicate bound | Equality moves wrong side | [2,2],target2 |
| Missing all-empty choice | Incorrect recursion base | empty subset input |
| All result lists change | Shared mutable path | Two backtracking leaves |
| Comparator wrong sign | Subtraction overflow | MAX versus−1 |
| Cache evicts wrong key | Recency not refreshed | put1,put2,get1,put3 |
| Invalid shortest paths | Negative-weight premise | Reachable negative edge/cycle |
| Reused knapsack item | Wrong loop direction | One item, capacity twice its weight |
| Stale range children | Lazy tag not pushed | Full update, then partial query |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../../25-interview-preparation/examples/InterviewCases.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Pair singleton reveals self-reuse, while valid duplicate[3,3]confirms lookup-before-insert still works. Cache capacity2 sequence evicts2after get1refreshes1. Boundary: a−1missing sentinel fails when−1is valid data; return OptionalInt or a found flag.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Debug from a violated invariant and earliest divergent state. A minimal counterexample isolates cause. Fix the general rule rather than adding a special case for that one input. Preserve the input contract while minimizing.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

For pair lookup, stored positions must be<current, restored by insertion afterward. For lazy updates, node aggregates include tags but children may not; push before partial descent and pull afterward. These fixes address all inputs satisfying the contract.

## M — Exercises

Exercise: choose two rows, trace the first divergent state, and write a corrected invariant. [Separate answer](../SOLUTIONS.md#13-mistakes).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../12-last-minute/README.md) · [Next lesson](../14-problem-collections/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
