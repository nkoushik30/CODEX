# Monotonic stacks and queues as dominance optimizations

## A — Purpose and contract

Use monotonic stacks for nearest strictly greater/smaller indices and monotonic deques for sliding extrema. Equal-value handling is explicit. Canonical stack methods leave input unchanged and return−1 when a neighbor does not exist. Sliding-window methods require1≤k≤n. [Window source](../../05-sliding-window/examples/WindowApplications.java).

## B — Invariant and correctness

A popped candidate is dominated: for a right-neighbor stack, the current closer candidate is at least as useful for every earlier query. For a maximum deque, a newer value at least as large expires later and therefore dominates an older smaller/equal value. Removing expired indices from the front maintains membership in the window. Each index is inserted once and removed at most once from each relevant end, proving linear aggregate work despite nested loops.

## C — State diagram

```text
candidate enters once -> dominated/expired -> leaves once
```

## D — Algorithm steps

Nearest-right greater scans right-to-left and pops values≤current, then reads the top and pushes current. Window maxima scan left-to-right: expire old front indices, remove dominated back values, append current, emit front after filling the first window. Histograms use an increasing stack and finalize width when a lower/equal height closes a rectangle.

## E — Java implementation

[Complete Java implementation](../../11-stacks/examples/MonotonicStacks.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Next-greater indices for [2,1,2,4,3] are[3,2,3,−1,−1]. Window max for [1,3,−1,−3,5,3,6,7],k3 is[3,3,5,5,6,7]. Boundary: equal [2,2] has no strictly greater neighbor; histogram [2,2] area4. Window k1 returns every value and k=n returns one maximum; empty windows reject.

## G — Baseline and optimized approaches

Checking every later element or every window costs quadratic or O(nk) time. Heaps support extrema but need expiry bookkeeping and logarithmic work. Monotonic dominance deletes candidates permanently because later queries cannot make them useful again.

## H — Complexity

O(n) time and O(n) stack space; fixed-window deque O(n) time/O(k) live candidates, besides output. Histogram time is O(n) with long area products.

## I — Recognition

Nearest blocker, span, histogram boundaries, sliding extrema and some prefix-sum shortest-subarray problems have dominance relationships. Draw why a removed candidate can never win later.

## J — Mistakes and failures

Do not store values alone when expiration or distances need indices. Distinguish strict from nonstrict comparisons. Negative sums break ordinary two-pointer monotonicity; prefix/deque methods use a different invariant.

## K — Practice

LC739 Daily Temperatures, LC84 Largest Rectangle in Histogram, LC239 Sliding Window Maximum and LC862 Shortest Subarray with Sum at Least K (35–65 minutes). Metadata/access unverified; Not Started.

## L — Worked reasoning

A popped candidate is dominated: for a right-neighbor stack, the current closer candidate is at least as useful for every earlier query. For a maximum deque, a newer value at least as large expires later and therefore dominates an older smaller/equal value. Removing expired indices from the front maintains membership in the window. Each index is inserted once and removed at most once from each relevant end, proving linear aggregate work despite nested loops.

Next-greater indices for [2,1,2,4,3] are[3,2,3,−1,−1]. Window max for [1,3,−1,−3,5,3,6,7],k3 is[3,3,5,5,6,7]. 

## M — Exercises

3. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#3-monotonic-optimization).

## N — Interview checks

Why is a nested pop loop still linear? Charge each pop to the unique earlier push of that index. Does every min/max problem admit this? No: the query order and dominance relation must make deletions permanent.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../02-meet-in-middle/README.md) · [Next lesson](../04-offline-queries/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
