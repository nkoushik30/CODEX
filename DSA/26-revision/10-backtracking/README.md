# Backtracking template and ownership

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Backtracking template and ownership is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Before recursion at index at, path contains exactly the selected items among earlier indices. Both choices cover every indexed subset once; restoring the path makes the sibling branch independent. Copying at leaves prevents every result from aliasing the same mutable path. Duplicate values are distinct indexed choices unless explicit deduplication is required.

## C — Visual reference

```java
if(at==a.length){ result.add(List.copyOf(path)); return; }
choose(at+1);             // exclude
path.add(a[at]);
choose(at+1);             // include
path.remove(path.size()-1); // restore
```

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

[1,2] with exclude-first order emits[],[2],[1],[1,2]. [1,1] emits four indexed subsets, including two equal-valued[1]lists. Boundary: empty input emits one empty subset, not no subsets. Source caps n20to acknowledge exponential materialization.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Before recursion at index at, path contains exactly the selected items among earlier indices. Both choices cover every indexed subset once; restoring the path makes the sibling branch independent. Copying at leaves prevents every result from aliasing the same mutable path. Duplicate values are distinct indexed choices unless explicit deduplication is required.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

Adding path directly aliases a single mutable list, so later edits change previous answers. Missing undo contaminates sibling branches and violates the prefix-choice invariant. Worst-case copied output Θ(n2^n), recursion/path O(n).

## M — Exercises

Exercise: explain two independent bugs from result.add(path) and omitting the undo step. [Separate answer](../SOLUTIONS.md#10-backtracking).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../09-tree-traversals/README.md) · [Next lesson](../11-trie-template/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
