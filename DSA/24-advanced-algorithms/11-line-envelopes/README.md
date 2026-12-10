# Convex hull trick and discrete Li Chao envelopes

## A — Purpose and contract

Maintain minimum values of lines a·x+b over a fixed set of registered long coordinates. Coefficients and comparisons use BigInteger. LiChao accepts arbitrary insertion/query order, unlike the simpler monotone deque hull. Querying an unregistered x rejects; an empty line set returns empty.

## B — Invariant and correctness

Two distinct linear functions cross at most once. At each Li Chao node retain the line that is lower at the midpoint. The displaced line can win only on one side; comparing left and midpoint signs identifies it. Recurse only there. Every potentially optimal line at x therefore remains either on x’s search path or dominated throughout that region. Query takes the minimum over its root-to-leaf path.

## C — State diagram

```text
midpoint winner stored; loser may win on only one side
```

## D — Algorithm steps

Compress sorted distinct query coordinates. Insert a line by comparing at the interval’s left and midpoint coordinates, swapping the midpoint winner into the node, then recursing with the loser on the only possibly winning side. Query registered x by binary search and path traversal.

## E — Java implementation

[Complete Java implementation](../examples/OptimizedDynamicPrograms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal lines2x+1 and−x+5: at x0 minimum1; x1 minimum3; x2 minimum3; x3 minimum2. Add constant−2 and all these minima become−2. Boundary: no lines returns empty; equal slopes retain the lower intercept logically even if redundant nodes remain. One registered coordinate works. Extreme coefficients are exact, with corresponding BigInteger costs.

## G — Baseline and optimized approaches

Scanning L lines per query costs O(L). A monotone-slope convex hull can remove redundant lines using cross-multiplied intersection order; monotone x queries permit an amortized deque. Binary-search hull queries remove the monotone-x need. Discrete Li Chao avoids both slope/query ordering requirements at logarithmic cost.

## H — Complexity

O(log X) line insertion/query visits for X registered coordinates, plus BigInteger multiply/compare costs. Coordinates sort in O(X log X). Tree nodes are at most O(X) in this finite-domain implementation (and at most one newly allocated node per insertion), excluding retained coefficient bit storage.

## I — Recognition

Rewrite dp[i]=min_j(dp[j]+a[j]·x[i]+b[j]) into line evaluation. A squared-distance recurrence can expand to x²+min_j(−2y_j x+dp[j]+y_j²).

## J — Mistakes and failures

Do not reverse min/max comparisons, assume slope monotonicity without checking, use floating intersections for exact integer decisions, or query x values absent from the compressed domain.

## K — Practice

Original line-envelope and expanded quadratic-DP exercises below. No unrelated generic geometry judge mapping is claimed. Not Started.

## L — Worked reasoning

Two distinct linear functions cross at most once. At each Li Chao node retain the line that is lower at the midpoint. The displaced line can win only on one side; comparing left and midpoint signs identifies it. Recurse only there. Every potentially optimal line at x therefore remains either on x’s search path or dominated throughout that region. Query takes the minimum over its root-to-leaf path.

Normal lines2x+1 and−x+5: at x0 minimum1; x1 minimum3; x2 minimum3; x3 minimum2. Add constant−2 and all these minima become−2. 

## M — Exercises

11. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#11-line-envelopes).

## N — Interview checks

Why are endpoint/midpoint comparisons enough? A difference of two lines is linear and changes sign at most once. Why choose Li Chao over deque CHT? Arbitrary slope insertion and x order fit without monotonicity assumptions.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../10-knuth/README.md) · [Next lesson](../12-geometry/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
