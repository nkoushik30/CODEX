# Circular gas starts and two-direction candy constraints

## A — Purpose and contract

Gas/cost arrays must have equal length and nonnegative int entries. `gasStart` returns any start that can complete the circular route without a negative tank, or absence; empty has no start. Candy ratings are arbitrary ints. Each child gets at least1; a strictly higher rating than an adjacent child requires more candy. Equal ratings impose no inequality. `candy` returns a fresh long array; `candyTotal` returns its checked sum.

## B — Invariant and proof

Gas: if the running sum from candidate s through i becomes negative, every k∈[s,i] also fails by i: sums from s through k-1 were nonnegative before the first failure, so removing them cannot repair the negative remainder. Discard that whole block and start i+1. If total sum is negative no circuit is possible; otherwise the final candidate completes the wrap because all discarded prefixes lie above the final minimum cumulative sum.

Candy: the forward pass gives the minimum forced by increasing runs from the left. The backward pass enforces the right-neighbor requirement with max(existing,right+1). Every feasible solution is at least both directional lower bounds at every child. Their maximum satisfies both, so it is coordinatewise minimal and minimizes the total.

## C — Model

```text
gas-cost [-2,-2,-2,3,3] → discard0,1,2 → start3
ratings [1,0,2]
left pass [1,1,2], right pass [2,1,2], total5
```

## D — Steps

Gas accumulates long total/tank and resets tank/start after a negative prefix; return a candidate only if total≥0. Candy fills1s, raises counts on strict left ascents, then walks backward raising counts on strict right descents. Widened comparison-free rating ordering supports both int extremes.

## E — Java implementation

[GreedyPaths.java](../examples/GreedyPaths.java) methods `gasStart`, `candy`, `candyTotal`. [Tests](../tests/GreedyPathChecks.java) brute-force every circular start on random cases and derive candy minima with repeated independent neighbor-constraint relaxation, comparing the whole assignment as well as total.

## F — Normal and edge dry runs

Gas normal gas[1,2,3,4,5],cost[3,4,5,1,2] gives deltas−2,−2,−2,3,3. Starts0,1,2 fail immediately; candidate3 carries3,6,4,2,0 around the loop, so returns3. Boundary gas[1],cost[2] has negative total and no start;[0]/[0] returns0, empty absent.

Candy normal[1,0,2] gives[2,1,2], total5. Boundary equal[2,2,2] yields[1,1,1], not a forced increasing run; empty yields[]/0. Descending[3,2,1] is fixed in the backward pass to[3,2,1].

## G — Approach comparison

Gas baseline simulates all n starts in O(n²); block elimination is O(n). Candy brute force enumerates positive assignments; repeated relaxation on the strict-rating adjacency DAG is a slower independent model. Two directional passes exploit the line structure to avoid iteration until convergence.

## H — Complexity

Gas O(n) time/O(1) auxiliary storage; total int-array deltas fit long because n≤Integer.MAX_VALUE and each absolute delta≤Integer.MAX_VALUE. Candy O(n) time/O(n) returned array and O(1) extra workspace. Each count≤n and the maximum line total≤n(n+1)/2 fits long for Java array lengths; checked sum documents the policy. No recursion.

## I — Pattern recognition

A failed prefix that eliminates every start within it suggests a reset proof. Constraints from both neighbors on a line suggest separate directional lower bounds and their maximum. These are different proof mechanisms despite both producing linear greedy scans.

## J — Mistakes

Do not reset gas total with tank, require strictly positive fuel, claim the returned start is unique, subtract ratings to compare them, enforce equal-rating candy equality, or overwrite left-derived candy lower bounds during the backward pass.

## K — Practice

LC134 Gas Station (reported Medium),40 minutes;135 Candy (Hard),50 minutes. Not Started, official verification/access unknown.135 wrapper uses checked conversion from the long total to the judge's int interface.

## L — Worked problem

Why equal ratings may get different candy? Only strictly higher ratings trigger constraints. For[1,2,2], minimal candy is[1,2,1]; forcing the last two equal would waste candy. For gas with total0, exact-zero final fuel is feasible; rejecting it would be incorrect.

## M — Exercises

1. Trace gas deltas[2,-3,1].
2. Derive candy[1,3,2,2,1].
3. Explain why max rather than assignment is needed in the backward pass. [Answers](../SOLUTIONS.md#6-gas-and-candy).

## N — Interview questions

What permits discarding an entire gas block? The candidate's earlier prefixes were all nonnegative. Does two-pass candy work on arbitrary graphs? No; the line-specific decomposition and proof would need replacement.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. Both APIs preserve their source arrays; tests check ownership as well as answers.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |
| [135. Candy](https://leetcode.com/problems/candy/) | Hard | Greedy, Array | Must Do | 65 min | [Three prompts](../../PRACTICE_HINTS.md#135) | Not Started |
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |

[Previous lesson](../05-jump-frontiers/README.md) · [Next lesson](../07-huffman/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
