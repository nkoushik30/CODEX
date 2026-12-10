# Space optimization and exact climbing-stairs counts

## A — Purpose and contract

fibonacciRolling returns exact F(n) with two retained recurrence values; stairs counts ordered climbs of n steps using jumps1 or2, with one empty climb for n0. Both reject negative input. “Constant space” here means a constant number of BigInteger references, not a constant number of bits.

## B — State and correctness

Fibonacci rolling invariant before iteration i: a=F(i),b=F(i+1). Assign next=a+b, then a=b,b=next; after n iterations a=F(n). Stairs S0=1,S1=1 and Sn=S(n−1)+S(n−2), because the last step is uniquely1 or2. The implemented pair shifts n times and returns F(n+1). Store the new sum before overwriting either dependency.

## C — State diagram

```text
rolling Fibonacci (a,b): (0,1)→(1,1)→(1,2)→(2,3)→(3,5)→(5,8)
stairs S(5)=8; F(5)=5
same shape, different initial conditions/output meaning
```

## D — Algorithm steps

Use temporary next, then shift old references. Loop with i<n so the loop counter need not increment beyond Integer.MAX_VALUE for the maximal representable n. Rolling stairs uses previous/current initialized1/1, making n0 correct naturally. If reconstruction or all prefixes are required, retain more information rather than compress blindly.

## E — Executable Java

[DpBasics.java](../examples/DpBasics.java), [DpBasicChecks.java](../tests/DpBasicChecks.java). methods fibonacciRolling and stairs; tests compare independent tiling-combination counts through300, not merely the other Fibonacci methods.

## F — Normal and boundary dry runs

Rolling F normal n5 follows the displayed pairs and returns5. Boundary n0 executes no shifts and returns0. Stairs normal n5 has counts1,1,2,3,5,8 for0..5; result8. Boundary n0 returns1, n1 returns1, n2 returns2 ([1,1] and[2]). Negative input rejects.

## G — Approaches

Full tables make all states inspectable and can support some witness reconstruction. Rolling storage is valid only when the next state depends on a bounded live frontier. A2D recurrence can often retain one row, but update direction determines whether values mean old or new states. Knapsack descending versus unbounded ascending is a later example.

## H — Complexity

O(n) BigInteger additions/O(n²) bit work for these growing counts. Only O(1) values remain live, each O(n) bits, so auxiliary live payload is O(n) bits rather than a table's O(n²). No recursion. JVM allocation/GC can still occur on every immutable BigInteger addition; constant references do not mean zero allocations.

## I — Recognition

Inspect dependency distance and required output. A bounded recent-state window suggests rolling variables; a full witness may require parents or recomputation. Different counting base cases can shift an otherwise identical recurrence.

## J — Mistakes and failures

Do not update a before computing a+b, conflate stairs0 with Fibonacci0, claim constant bytes, or compress a table whose future transitions need discarded values. Exact result width grows even when state dimensions are small.

## K — Practice

LC70 Climbing Stairs, reported Easy,25 minutes; Not Started and official metadata unverified. Local wrapper uses checked int conversion; stairs45 fits, stairs46 exceeds int and is tested as a conversion boundary.

## L — Worked reasoning

For n5, classify tilings by number d of double steps: d0 givesC(5,0)=1, d1 givesC(4,1)=4, d2 givesC(3,2)=3; total8. This combinatorial identity independently validates the recurrence and base cases.

## M — Exercises

5. Show a wrong overwrite order, derive the tiling sum and explain when a rolling value cannot reconstruct choices. [Answers](../SOLUTIONS.md#5-rolling-stairs).

## N — Interview checks

Does DP always need an array? No. Is O(1) BigInteger state O(1) memory bits? No. Why stairs uses ordered climbs? Different step orders reach different sequences.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../04-memo-tabulation/README.md) · [Next lesson](../06-frog-states/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
