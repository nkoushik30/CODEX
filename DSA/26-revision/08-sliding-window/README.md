# Sliding window templates and applicability

## A — Purpose and contract

Retrieve the concept, its domain and proof before relying on a condensed template. Sliding window templates and applicability is a reference for applying already taught methods, with full canonical lessons linked from the chapter.

## B — Key invariant / reasoning

The current sum represents exactly[left,right]. Nonnegative values ensure every shrinking step removes a nonnegative amount; once the window fails the threshold, further shrinking cannot restore it. Every endpoint moves forward at most n times. Frequency-constrained windows use their own validity predicate and counts, not this sum proof.

## C — Visual reference

```java
long sum=0; int left=0,best=Integer.MAX_VALUE;
for(int right=0;right<a.length;right++){
    sum+=a[right];
    while(left<=right && sum>=target){
        best=Math.min(best,right-left+1);
        sum-=a[left++];
    }
}
// Nonnegative values, positive target; absent maps to 0.
```

## D — How to apply

State the contract, select a row/template, prove its hypothesis for the new input, manually trace the ordinary and boundary examples, then adapt the interface.

## E — Complete Java reference

[Complete Java source](../examples/RevisionTemplates.java). New templates are unexecuted; source comments state domains and ownership. [Full handbook](../../README.md) contains pattern-specific implementations.

## F — Two normal and boundary examples

[2,3,1,2,4,3],target7 obtains length2 from[4,3]. [1,1,1],target2 obtains2. Boundary: empty or total below target returns0. Values0are allowed; target≤0rejects in the supplied template. Negative values reject because a different shortest-signed method is required.

## G — Approach comparison

Compare the straightforward scan/enumeration baseline with the chosen indexed or summarized approach. The table and invariant above identify the condition that permits the improvement.

## H — Complexity

Use the exact bounds in the linked canonical lesson and [complexity table](../03-complexity-tables/README.md). Separate preprocessing, per-operation, auxiliary/output/stack and arbitrary-precision costs.

## I — Recognition

Use this reference when its operation/constraint matches the current task. Verify assumptions rather than matching only a title.

## J — Failure modes

The current sum represents exactly[left,right]. Nonnegative values ensure every shrinking step removes a nonnegative amount; once the window fails the threshold, further shrinking cannot restore it. Every endpoint moves forward at most n times. Frequency-constrained windows use their own validity predicate and counts, not this sum proof.

Manual derivations are not execution results. Do not assume an unsupported input domain.

## K — Practice

Use the relevant chapter practice list and the [400-problem index](../../PROBLEM_INDEX.md). All learner statuses remain Not Started; official metadata/access unverified unless a dated official receipt says otherwise.

## L — Worked response

At right3 sum8 shrinks once to6, best4. At right4 sum10 shrinks through7to6, best3. At right5 sum9 shrinks through7to3, best2. Removing a negative value could increase a sum and invalidate the nonnegative stopping argument. O(n)time/O(1)extra.

## M — Exercises

Exercise: trace every shrink on[2,3,1,2,4,3] and explain why a signed array cannot inherit the same proof. [Separate answer](../SOLUTIONS.md#8-sliding-window).

## N — Interview checks

Explain the invariant in one sentence, give a counterexample when a premise is removed, and state time, auxiliary/output and stack costs.

## O — Revision and references

Review after1,3,7,14,30days. These summaries accompany the full lessons, not replace their proofs. [Validation policy](../../VALIDATION_REPORT.md) records the testing waiver.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../07-binary-search/README.md) · [Next lesson](../09-tree-traversals/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
