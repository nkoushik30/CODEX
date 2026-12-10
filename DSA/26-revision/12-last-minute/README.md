# Last-minute interview revision

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Last-minute interview revision is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Consolidate stable knowledge rather than trying to learn a new advanced theorem immediately before an interview. Retrieve the invariant and one failure mode for each core pattern. A memorized implementation without its domain is risky under a follow-up constraint.

## C — Visual reference

| Remaining time | Focus |
|---|---|
| 30minutes | Contract/invariant loop, Java widths and collections |
| 20minutes | Lower bound, window applicability, tree/graph state |
| 10minutes | Two normal/edge traces and complexity qualifiers |
| Final minutes | Setup, instructions, calm restatement and questions |

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../../25-interview-preparation/examples/InterviewCases.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

Pair warm-up:[3,3],6works and[3],6does not. Search warm-up: lowerBound([1,2,2,4],2)=1and target5returns4. Boundary: low time is a reason to prioritize clear contracts and honest limitations, not to fabricate validation or copy code without understanding.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Consolidate stable knowledge rather than trying to learn a new advanced theorem immediately before an interview. Retrieve the invariant and one failure mode for each core pattern. A memorized implementation without its domain is risky under a follow-up constraint.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Prior map excludes self-reuse; half-open search preserves a false/true partition; widen before int arithmetic. State expected O(n)hash time and O(log n)search. Finish by naming empty/duplicate/extreme cases, without claiming new tests.

## M — Exercises

Exercise: deliver a two-minute technical warm-up covering two-sum, binary search and Java overflow. [Separate answer](../SOLUTIONS.md#12-last-minute).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../11-trie-template/README.md) · [Next lesson](../13-mistakes/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
