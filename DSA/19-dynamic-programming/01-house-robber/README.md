# House Robber: derive the state before compressing it

## A — Concept overview

Choose values along a line to maximize their sum, with no adjacent positions chosen. An example is selecting nonadjacent jobs or resources whose immediate neighbors conflict. Skipping everything is allowed in this lesson, so negative values never force a negative optimum. This is a linear chain problem, not a circular arrangement or arbitrary conflict graph. Prerequisites are recursive choices, arrays, and the meaning of an optimum over a suffix.

Greedy selection is unsafe: choosing the largest individual value 10 in `[6,10,6]` yields 10, while choosing both 6s yields 12. A local choice changes which future positions remain feasible. The optimal decision needs a state that summarizes that constraint.

## B — State and proof

Define F(i) as the maximum sum obtainable from indices i..n−1, assuming no restriction from an earlier choice. At i, either skip and retain F(i+1), or take values[i] and forbid the next position, leaving F(i+2). Therefore:

`F(i) = max(F(i+1), values[i] + F(i+2))`, with `F(i)=0` for i≥n.

These cases cover every valid selection and do not overlap on whether i is chosen. By induction from the empty suffix, each child optimum and then the recurrence are correct. Recursive calls advance i, guaranteeing termination. The same subproblem i is reached through many paths, so memoization removes repeated work.

## C — Recursion visualization

```mermaid
graph TD
  f0["F(0)"] -->|skip| f1["F(1)"]
  f0 -->|take value 0| f2["F(2)"]
  f1 -->|skip| f2
  f1 -->|take value 1| f3["F(3)"]
  f2 -->|skip| f3
```

Repeated F(2) and F(3) calls show overlapping subproblems. A DAG of memoized states replaces the expanding recursion tree.

## D — Four approaches

1. Recursive: evaluate both choices, stop at i≥n.
2. Memoized: use `seen[i]` plus memo[i]; a legitimate zero is distinct from uncomputed.
3. Table: allocate n+2 zero states, iterate i from n−1 down to 0, evaluate the recurrence.
4. Constant-space: retain `next=F(i+1)` and `afterNext=F(i+2)`; compute current before shifting afterNext=next and next=current.

## E — Java implementations

[DpPatterns.java](../examples/DpPatterns.java) implements `robberRecursive`, `robberMemoized`, `robberTable` and `robberConstantSpace`. Values are ints, sums are longs, empty selection is legal, and input is not mutated. Run `bash DSA/scripts/verify.sh`. The recursive methods can exceed the Java call stack on deep inputs; the exponential version is for small examples only.

## F — Two dry runs

### `[2,7,9,3,1]`

| i | value | next before | afterNext before | take | skip | current | shifted (next,afterNext) |
|---:|---:|---:|---:|---:|---:|---:|---|
| 4 | 1 | 0 | 0 | 1 | 0 | 1 | (1,0) |
| 3 | 3 | 1 | 0 | 3 | 1 | 3 | (3,1) |
| 2 | 9 | 3 | 1 | 10 | 3 | 10 | (10,3) |
| 1 | 7 | 10 | 3 | 10 | 10 | 10 | (10,10) |
| 0 | 2 | 10 | 10 | 12 | 10 | 12 | (12,10) |

Selected positions 0,2,4 attain 12. Returning 10 from the greedy middle would be wrong.

### All negative: `[-3,-1]`

At i=1, take=−1 and skip=0, so current=0. At i=0, take=−3 and skip=0, so current=0. Result is 0 under this lesson's empty-selection contract. For an empty array, the loop does not execute and returns 0. If the problem requires at least one selection, these base cases must change.

## G — Why optimization is valid

Brute-force subset enumeration tests all 2^n masks and rejects masks with adjacent bits. Direct recursion prunes impossible adjacent choices but still branches exponentially. Memoization computes at most n suffix states, each in constant work. Tabulation eliminates the call stack. Two-variable compression is valid because F(i) uses only F(i+1) and F(i+2); writing current before shifting preserves the old dependencies. It returns the optimal value but loses the information needed to reconstruct choices directly.

## H — Complexity

Recursive time is O(2^n) as a simple upper bound on a two-branch tree; the more precise recurrence is T(n)=T(n−1)+T(n−2)+O(1). Its stack is O(n). Memoization is O(n) time and O(n) memo plus O(n) stack. Table is O(n) time/space with no recursion. Compression is Θ(n) time for every n-value input and O(1) extra space. Long arithmetic is fixed-width; no arbitrary-precision claim is made.

## I — Recognition

Use this state for linear neighbor exclusion. A circular version must prevent choosing both first and last; a tree needs states conditioned on selecting the parent; arbitrary conflicts lead to harder graph problems. The pattern is state dependence on bounded recent choices, not simply “maximize an array sum.”

## J — Common mistakes

Initializing from a first element without considering empty selection returns a negative value on all-negative input. Updating afterNext before using it can reuse the wrong dependency. Sorting values destroys adjacency. A greedy counterexample is `[6,10,6]`. Using int can overflow: `[Integer.MAX_VALUE,0,Integer.MAX_VALUE]` sums to 4294967294 and is in the tests.

## K — Directly related practice candidates

All title/ID/difficulty/tag/access fields remain **officially unverified**. The reported labels below come from the pinned secondary metadata in [problems.json](../../problems.json), not a current official-page check. Access/premium status is unknown; if a page is unavailable, use the original local exercises while checking a free alternative. Rows explicitly identify adaptations/prerequisites rather than claiming one unchanged algorithm solves every task.

| Problem ID and title | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [198. House Robber](https://leetcode.com/problems/house-robber/) | Medium | Linear neighbor exclusion | Must Do | 35 min | Not Started |
| [213. House Robber II](https://leetcode.com/problems/house-robber-ii/) | Medium | Circular boundary | Must Do | 35 min | Not Started |
| [337. House Robber III](https://leetcode.com/problems/house-robber-iii/) | Medium | Tree-dependent exclusion; needs new state | Recommended | 35 min | Not Started |
| [740. Delete and Earn](https://leetcode.com/problems/delete-and-earn/) | Medium | Aggregate values then neighbor exclusion | Recommended | 35 min | Not Started |

Attempt problems independently before reading [the separate chapter solutions](../SOLUTIONS.md). Official numeric constraints and judge acceptance are not claimed.
## L — Worked representative problem

For the original linear task `[2,7,9,3,1]`, start with exhaustive valid subsets. The repeated question is “what can I gain from this suffix?” Derive F(i), evaluate the table in F, and return 12. Correctness follows from the take/skip exhaustive split. The optimized implementation uses constant workspace, but use tabulation plus a separate reconstruction walk if chosen indices are requested. This is local validation, not an accepted online submission; official current constraints remain unverified.

## M — Exercises

1. Reconstruct one optimal set of indices, returning no adjacent pair. Expected on the sample: `[0,2,4]`; empty returns `[]`.
2. Adapt to a circle where first and last conflict. Expected `[2,3,2]→3`, `[1]→1`, `[]→0` under empty-selection semantics.

[Separate exercise answers](../SOLUTIONS.md) include runnable reconstruction and circular variants in `DpExercises.java`, compared with independent generated oracles. The tree variant still needs its own lesson.

## N — Interview questions

**Why not greedy?** A choice can sacrifice two neighbors with larger combined value. **Why not one variable?** Two different future suffix optima are dependencies. **How reconstruct?** Keep a table and walk take/skip choices, advancing two after take. **Follow-up with cooldown k?** Replace the take child with F(i+k+1) and reevaluate needed memory.

## O — Revision

Memorize the state meaning before the formula: maximum legal suffix value, empty selection allowed. Template is take/skip; complexity drops from exponential to linear when suffix results are shared. Five checks: define F(i), prove the case split, trace negative input, explain update order, adapt the boundary to a circle.

[Previous: chapter overview](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: knapsack](../02-zero-one-knapsack/README.md) · [Practice](../PROBLEMS.md)

References: [Princeton Algorithms resources](https://algs4.cs.princeton.edu/) and candidate official problem links above (current direct page access unverified); [source status](../../REFERENCES.md).

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |
| [53. Maximum Subarray](https://leetcode.com/problems/maximum-subarray/) | Medium | Array, Divide and Conquer, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#53) | Not Started |

[Previous lesson](../../18-graphs/21-algorithm-selection/README.md) · [Next lesson](../02-zero-one-knapsack/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
