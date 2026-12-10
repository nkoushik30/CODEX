# Sweep lines and event semantics

## A — Purpose and contract

Compute exact union length of half-open long-coordinate intervals. Zero-length intervals contribute nothing. Events at a shared coordinate are grouped. BigInteger subtraction prevents overflow across the signed-long extremes.

## B — Invariant and correctness

Between consecutive distinct event coordinates the active count is constant. That entire gap belongs to the union iff the count is positive. Add the gap using the old active count, then apply all starts/ends at the current coordinate. Every possible covered point lies in exactly one such gap; endpoints have zero measure. Grouping same-coordinate deltas prevents arbitrary event ordering from changing the interval count.

## C — State diagram

```text
events -> constant-active gaps -> exact length
```

## D — Algorithm steps

Accumulate +1 at each start and −1 at each end in a sorted map. Iterate increasing coordinates, add a gap when active>0, then change active by the grouped delta.

## E — Java implementation

[Complete Java implementation](../examples/OfflineRandomAlgorithms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

[1,4) and [3,6): active gaps [1,3),[3,4),[4,6) have lengths2+1+2=5. [1,2) and [2,3) cover length2 despite touching. Boundary: no intervals or only [5,5) give0. [MIN,MAX) has exact length18446744073709551615, which does not fit signed long.

## G — Baseline and optimized approaches

A small-coordinate bitmap scans the entire coordinate universe; sorting events depends on interval count. A segment tree is needed for dynamically maintained union measure during rectangle sweeps, not this one-dimensional static algorithm.

## H — Complexity

O(n log n) event building, O(n) iteration/storage, plus bounded BigInteger costs for coordinate differences.

## I — Recognition

Interval overlaps, coverage, room counts, skyline changes and rectangle sweeps suggest events. Each requires its own endpoint/tie policy.

## J — Mistakes and failures

Do not subtract extreme long endpoints before widening. Do not add length after applying the next coordinate’s event. Maximum overlap and union length use different accumulators.

## K — Practice

LC56 Merge Intervals, LC253 Meeting Rooms II (access may vary) and LC218 The Skyline Problem are related, not identical APIs. Allow35/40/70 minutes; metadata/access unverified; Not Started.

## L — Worked reasoning

Between consecutive distinct event coordinates the active count is constant. That entire gap belongs to the union iff the count is positive. Add the gap using the old active count, then apply all starts/ends at the current coordinate. Every possible covered point lies in exactly one such gap; endpoints have zero measure. Grouping same-coordinate deltas prevents arbitrary event ordering from changing the interval count.

[1,4) and [3,6): active gaps [1,3),[3,4),[4,6) have lengths2+1+2=5. [1,2) and [2,3) cover length2 despite touching. 

## M — Exercises

1. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#1-sweep-line).

## N — Interview checks

Why can all interior positions be ignored? No event changes active count inside a gap. For a room-count question, tie order at touching intervals matters; grouping with half-open semantics avoids counting departed meetings.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../../23-advanced-data-structures/15-centroid/README.md) · [Next lesson](../02-meet-in-middle/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
