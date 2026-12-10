# Binary search template and proof

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Binary search template and proof is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

Invariant: every index<l has value<target; every index≥r has value≥target. Sorted order lets a midpoint discard a whole side. The half-open unknown interval[l,r) strictly shrinks. At l=r the partition point is unique. This returns insertion position, not necessarily a present match.

## C — Visual reference

```java
int l=0,r=a.length;
while(l<r){
    int m=l+(r-l)/2;
    if(a[m]<target) l=m+1;
    else r=m;
}
return l; // first >= target; n if none
```

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

[1,2,2,4],target2: (l,r)=(0,4)→(0,2)→(0,1)→(1,1), answer1. Target3: (0,4)→(3,4)→(3,3), answer3. Boundary: empty gives0; below minimum gives0; above maximum gives n. Equality moves r, preserving the first duplicate.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

Invariant: every index<l has value<target; every index≥r has value≥target. Sorted order lets a midpoint discard a whole side. The half-open unknown interval[l,r) strictly shrinks. At l=r the partition point is unique. This returns insertion position, not necessarily a present match.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

For first value>target, move l when a[m]≤target and otherwise r=m. After lower bound p, presence means p<n && a[p]==target. Never dereference a[n]. O(log n)time/O(1)auxiliary space.

## M — Exercises

Exercise: derive upper bound and explain how to check actual target presence after lower bound. [Separate answer](../SOLUTIONS.md#7-binary-search).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../06-dp-states/README.md) · [Next lesson](../08-sliding-window/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
