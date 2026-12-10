# Frog energy and variable-jump stone crossing

## A — Purpose and contract

Energy variant: int heights, positive maximum jump k; advance1..k indices minimizing sum of absolute height differences. Empty input has zero cost/empty witness; singleton zero/[0]. DpBasics.frog returns long cost and immutable index path.

Stone crossing variant: strictly increasing int coordinates beginning0, first jump1, then positive previous−1/previous/previous+1. FrogCrossing.cross returns any immutable index witness or absence. Empty has no crossing, singleton[0] succeeds. Inputs unchanged. These variants require different state meanings.

## B — State and correctness

Energy state E(i) is minimum cost to index i. Every route arrives from i−j for a legal1≤j≤k, so E(i)=min(E(i−j)+abs(h[i]−h[i−j])). E0=0. Earlier index order proves correctness and parent reconstruction follows decreasing indices.

Crossing state(i,lastJump) is reachable iff some legal route reaches that coordinate with that last length. For each such state try its three positive next lengths and only existing future stones. Increasing coordinates make processing by stone index topological. Equal states can share one witness because their future moves are identical. One cached boolean per stone would lose last-jump information.

## C — State diagram

```text
energy heights[10,30,40,20], k2
E=[0,20,30,30], optimum indices[0,1,3]
stone coordinates[0,1,3,5,6,8,12,17]
one witness indices[0,1,2,3,5,6,7], jumps1,2,2,3,4,5
```

## D — Algorithm steps

Energy: initialize E0, scan indices and legal previous jumps, widen before subtraction/abs, update cost/parent on strict improvement, reconstruct backward. Crossing: validate coordinates, map position→index, maintain per-stone reachable jump sets, store one parent per newly reached(index,jump), then reconstruct any terminal. Long intermediate next-coordinate arithmetic prevents wrap before bounds checks.

## E — Executable Java

[DpBasics.java](../examples/DpBasics.java), [DpBasicChecks.java](../tests/DpBasicChecks.java). and [FrogCrossing.java](../examples/FrogCrossing.java), [FrogCrossingChecks](../tests/FrogCrossingChecks.java). Energy tests enumerate routes; crossing tests enumerate every coordinate subset of1..12 and compare with an uncached path tree, including witness legality.

## F — Normal and boundary dry runs

Energy normal: E1=20; E2=min20+10,0+30=30; E3=min30+20,20+10=30, indices0,1,3. Boundary heights[MIN,MAX],k1 cost4294967295; widening before subtraction is essential. Empty/kpositive yields0/[], k0 rejects.

Crossing normal displayed stones has the shown jumps to17, so returns a witness. Boundary[0,2] fails because first jump must1;[0] returns[0], empty absent. [0,1,2,3,4,8,9,11] exhausts reachable states and returns absent; no early per-stone memo shortcut is used.

## G — Approaches

Energy brute route trees are exponential; index DP shares E states. Crossing brute DFS repeats(index,jump) histories; sparse reachable-state sets share them. A dense n×n jump table also works because any last jump at index i is≤i, but sparse sets can save storage. BFS would find minimum jump count, a different objective from energy or mere crossing.

## H — Complexity

Energy O(n·min(k,n)) time, O(n) cost/parent plus O(n) witness. Absolute int difference≤2^32−1; any forward path has≤n−1 edges, so its sum fits long for Java array lengths; checked addition documents this policy. Crossing has O(n²) possible(index,jump) states and3 transitions each, expected O(n²) hash work/storage, plus map and witness. Hash behavior/resource limits remain real; no recursion in either core.

## I — Recognition

If future legality depends on the previous move, include it in the state. If each move cost depends only on endpoints and all earlier optima are independent, one cost per endpoint can suffice. First identify which frog problem is meant.

## J — Mistakes and failures

Do not subtract extreme heights in int, forget to restrict positive crossing lengths, assume every coordinate in a range exists, mutate a currently iterated state set (all new destinations are strictly later here), or cache crossing by index alone. Witness order among equal valid routes is unspecified.

## K — Practice

Local frog-energy task,35 minutes; LC403 Frog Jump, reported Hard,60 minutes, Not Started. Official metadata/access unknown. The403 adapter asks only existence but embeds the tested state/witness engine.

## L — Worked reasoning

At height index3, the jump from1 costs|20−30|=10 after cost20, giving30. Greedily choosing the smallest immediate height difference is not a general proof. For crossing, the same coordinate with last jump2 versus4 permits different next positions, proving why the last-jump dimension cannot be discarded.

## M — Exercises

6. Trace both variants, validate their witnesses and provide a state-key counterexample. [Answers](../SOLUTIONS.md#6-frog-variants).

## N — Interview checks

Does reaching a stone prove all futures equivalent? Only if last-jump state also agrees. Why is coordinate overflow checked with long? Adding two valid ints can exceed int. Are these outputs shortest jump-count paths? No.

## O — Revision and references

Original proofs, examples and Java17. Pinned CP-Algorithms introduction to DP and knapsack were retrieved/read on2026-12-10; [receipts](../../research/source-checks.json) and [notes](../../REFERENCES.md) distinguish actual retrieval from unavailable official metadata. No online submission claimed.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [403. Frog Jump](https://leetcode.com/problems/frog-jump/) | Hard | Array, Dynamic Programming | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#403) | Not Started |
| [121. Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) | Easy | Array, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#121) | Not Started |
| [70. Climbing Stairs](https://leetcode.com/problems/climbing-stairs/) | Easy | Memoization, Math, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#70) | Not Started |

[Previous lesson](../05-rolling-stairs/README.md) · [Next lesson](../07-grid-path-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
