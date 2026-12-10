# Reachability and minimum jumps as greedy frontier scans

## A — Purpose and contract

Jumps are nonnegative int lengths; from index i you may advance1..jumps[i] steps. `canReach` asks whether the final index is reachable. `minimumJumps` returns the minimum number of edges or absence. Empty input is unreachable/absent; a singleton is reachable with zero jumps. No input mutation. Reach calculations widen i before addition.

## B — Invariant and proof

Reachability invariant: all indices≤farthest encountered within the array are reachable, because a reachable index offers every intervening jump length. Scan only while i≤farthest and extend with i+jumps[i]. An index beyond farthest cannot be reached by any processed index.

For minimum jumps, `end` is the last index reachable within the current number of jumps, and `farthest` collects the next layer frontier. When scanning reaches end, all positions in this BFS layer have been considered. Advance one jump to the next frontier. If it does not grow before the goal, no route exists. Layer count is minimal because one edge cannot cross more than the next-layer frontier.

## C — Model

```text
[2,3,1,1,4]
layer0 indices[0] → frontier2
layer1 indices[1,2] → frontier4
goal reached in2 jumps, e.g.0→1→4
```

## D — Steps

Validate every value. Reachability uses a long farthest and an early goal check. Minimum jumps maintains end/farthest/count; scan through n-2 only, because no outgoing jump from the goal is required. At a layer boundary reject a stalled frontier, increment count and update end. Return as soon as end covers the goal.

## E — Java implementation

[GreedyPaths.java](../examples/GreedyPaths.java) methods `canReach` and `minimumJumps`. [GreedyPathChecks](../tests/GreedyPathChecks.java) constructs all small arrays with values0..3 through length7 and compares both outputs with explicit BFS distances, including unreachable cases.

## F — Normal and edge dry runs

Reachability normal[2,3,1,1,4]: farthest2 at i0,4 at i1, true. Boundary[0,1]: farthest0, i1 is never scanned, false; singleton[0] is true.

Minimum normal: i0 closes first layer, count1/end2; i1 extends farthest4; i2 closes second layer, count2/end4 and returns2. Boundary[3,2,1,0,4]: first end3, no scanned position extends beyond3, then boundary stalls and returns absent. Singleton returns0, empty absent.

## G — Approach comparison

Explicit BFS is the baseline: vertices are indices, edges enumerate legal jumps, potentially O(n²) time and O(n) storage. Because every reachable interval is contiguous, two endpoints summarize a BFS layer; the scan is linear and constant space. Jumping immediately to the farthest physical landing position can fail: the useful landing may have better next reach.

## H — Complexity

Both take O(n) time including full validation and O(1) auxiliary storage, excluding input and returned OptionalInt. All index+length calculations use long, so Integer.MAX_VALUE jump lengths cannot wrap. Count≤n-1 fits int; no recursive stack.

## I — Pattern recognition

Reachable positions are contiguous from0 because any shorter positive jump is legal. If jumps were exact rather than maximum lengths, this interval summary would be invalid and a graph traversal/DP would be required.

## J — Mistakes

Do not add an unnecessary final jump, assume all inputs are reachable, read unreachable indices to extend farthest, overflow i+jumps[i], or confuse maximum jump length with exact movement. Standard judge45 may promise reachability; the core handles absence explicitly.

## K — Practice

LC55 Jump Game (reported Medium),30 minutes;45 Jump Game II (Medium),40 minutes. Not Started, official metadata/access unverified. The45 wrapper returns−1 if unreachable instead of assuming a result always exists.

## L — Worked problem

For[2,3,1,1,4], choosing the farther immediate landing2 gives only reach3 next, while landing1 gives reach4. The greedy state optimizes a whole frontier, not one landing index. This is why the proof resembles compressed BFS rather than a nearest-step heuristic.

## M — Exercises

1. Trace[1,0,1].
2. Explain why exact-jump semantics break contiguity.
3. Derive the number of outgoing edges in the explicit BFS baseline. [Answers](../SOLUTIONS.md#5-jumps).

## N — Interview questions

Why does crossing a layer boundary increase the minimum distance by exactly1? Every vertex in that layer has already been processed, so the new frontier needs and suffices with one additional edge. Why scan n-2? The goal does not require a departure.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. Exhaustive BFS comparisons validate both feasibility and minimality.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../04-deadline-jobs/README.md) · [Next lesson](../06-gas-candy/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
