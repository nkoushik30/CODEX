# Divide-and-conquer optimization for Monge partition DP

## A — Purpose and contract

Partition nonnegative weights into exactly g nonempty contiguous segments minimizing the sum of squared segment sums. The source caps total weight at1e9 and g·n at2e6. Its monotone-optimum proof applies to this cost, not to arbitrary DP transitions.

## B — Invariant and correctness

Let C(l,r)=(prefix[r]−prefix[l])². For a≤b≤c≤d write disjoint nonnegative sums x,y,z. C(a,d)+C(b,c)−C(a,c)−C(b,d)=2xz≥0, the Monge quadrangle inequality. Adding the previous DP row to each candidate split preserves Monge comparisons. An exchange argument shows that consistently chosen smallest minimizing splits are nondecreasing with destination index: crossing strict optima would contradict the inequality. Hence solving the midpoint restricts the left/right candidate ranges.

## C — State diagram

```text
destinations left | mid | right; split bounds <=opt(mid)<=
```

## D — Algorithm steps

For each layer compute dp[i]=min over j<i of prev[j]+C(j,i), respecting j≥layer−1. Solve the destination midpoint by scanning its allowed candidates, recurse left with upper split bound best and right with lower bound best. Keep only previous/current rows; unreachable states remain INF.

## E — Java implementation

[Complete Java implementation](../examples/OptimizedDynamicPrograms.java). New sources are generated without compilation/execution; canonical sources retain their historical status. Read declared dependencies and domains before adapting interfaces.

## F — Two normal and boundary traces

Normal [1,2,3],g2: split after1 costs1+25=26; after2 costs9+9=18, so18. For [1,1,1,1],g2, splits give10,8,10, so8. Boundary: g=n gives sum of individual squares; g1 gives total²; empty with g0 gives0. Negative weights reject because the Monge argument above needs nonnegative outer sums.

## G — Baseline and optimized approaches

Baseline scans every split for every state, O(g n²). Divide-and-conquer reduces scanned candidates using monotone optima. It is invalid to apply this optimization because a few observed examples happen to have increasing argmins.

## H — Complexity

O(g n log n) time with O(1) cost evaluation and O(n) row/prefix storage; recursion O(log n). The source returns cost only, not reconstructed splits. All feasible costs fit total²≤1e18.

## I — Recognition

Layered interval partitions with quadrangle/Monge costs suggest monotone split optimization. First prove the property for the exact cost and tie convention.

## J — Mistakes and failures

Do not allow empty groups by including j=i. Do not compute a row from partially overwritten previous values. Negative costs, arbitrary penalties or different constraints require a new proof.

## K — Practice

Original squared-partition tasks below directly match the restricted implementation. LC410 Split Array Largest Sum has a different max-segment objective and is not this recurrence. Not Started.

## L — Worked reasoning

Let C(l,r)=(prefix[r]−prefix[l])². For a≤b≤c≤d write disjoint nonnegative sums x,y,z. C(a,d)+C(b,c)−C(a,c)−C(b,d)=2xz≥0, the Monge quadrangle inequality. Adding the previous DP row to each candidate split preserves Monge comparisons. An exchange argument shows that consistently chosen smallest minimizing splits are nondecreasing with destination index: crossing strict optima would contradict the inequality. Hence solving the midpoint restricts the left/right candidate ranges.

Normal [1,2,3],g2: split after1 costs1+25=26; after2 costs9+9=18, so18. For [1,1,1,1],g2, splits give10,8,10, so8. 

## M — Exercises

9. Work both ordinary examples, then a boundary variant. State the numeric/domain hypotheses and compare the baseline. Use [separate exercises](../EXERCISES.md) before [answers](../SOLUTIONS.md#9-divide-conquer-dp).

## N — Interview checks

Why can the left recursion cap at the midpoint’s best split? Nondecreasing optimal indices imply earlier destinations cannot need a larger smallest optimum. Why mention tie policy? Inconsistent arbitrary ties can destroy the observed monotone sequence.

## O — Revision and references

Review on days 1,3,7,14,30. Original derivation/manual traces. Metadata/access remain unverified. No new execution checks were run. [Validation policy](../../VALIDATION_REPORT.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

This topic uses the original chapter exercises rather than assigning unrelated judge problems. Use [mixed collections](../../collections/MIXED.md) for transfer practice and [separate hints](../../PRACTICE_HINTS.md) after identifying the relevant pattern.

[Previous lesson](../08-advanced-graphs/README.md) · [Next lesson](../10-knuth/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
