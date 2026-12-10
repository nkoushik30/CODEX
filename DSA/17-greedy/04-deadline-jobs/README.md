# Unit-time profit scheduling with latest free slots

## A — Purpose and contract

Jobs take exactly one slot, have positive integer deadlines and long profit; deadline d allows slots1..d. A subset may be omitted, so nonpositive-profit jobs are skipped. `jobs` returns checked total profit and a concrete slot-ordered plan. There are no release times, precedence constraints or variable job durations. At most n slots are needed, so deadlines are clamped to n for allocation.

## B — Invariant and proof

Process jobs in decreasing profit and place an accepted job as late as possible before its deadline. The chosen jobs are the greedy maximum-weight independent set of the unit-deadline feasibility system. To justify the exchange: feasible subsets satisfy “for every t, at most t jobs have deadline≤t.” These nested capacity constraints have the exchange property: if feasible A has fewer jobs than feasible B, some job of B\A can be added to A. Otherwise every such job lies within a saturated deadline prefix of A; taking the largest such prefix would force B to have no more jobs than A, a contradiction. Standard weight-order exchange can therefore replace a lower-profit omitted element without losing feasibility/weight.

The latest-slot procedure accepts a job exactly when the current accepted set plus that job is feasible. If no slot≤d is free, those slots are full; latest placement and backward deadline dependencies form a saturated deadline prefix, so reshuffling cannot admit the new job. Latest placement preserves earlier slots for tighter future deadlines.

## C — Model

```text
jobs (id,deadline,profit): (0,2,100),(1,1,19),(2,2,27),(3,1,25),(4,3,15)
profit order:0,2,3,1,4
slots: 1→job2  2→job0  3→job4
profit142
```

## D — Steps

Sort a copy by descending profit/id. Maintain predecessor links for free slots0..n, with0 meaning none. Find the latest free slot≤min(deadline,n). If positive, assign the job and link that slot to its predecessor. Path compression shortens future searches. Add profit with Math.addExact and sort chosen jobs by slot for the returned plan.

## E — Java implementation

[GreedyScheduling.java](../examples/GreedyScheduling.java) records `Job`, `Slotted`, `JobPlan`, methods `jobs` and iterative `find`. [Tests](../tests/GreedyScheduleChecks.java) enumerate all subsets, sort their deadlines and check d[i]≥i+1, yielding a separate maximum-profit oracle and validating witness slots.

## F — Normal and edge dry runs

Normal profit order shown above: job0 takes slot2, job2 takes1; jobs3 and1 find no slot≤1 and are skipped; job4 takes3. Plan profit142. Edge one job(deadlineMAX,profit7) uses slot1 after clamping; all jobs with profit≤0 yield empty plan/profit0. Empty input needs only sentinel slot0.

## G — Approach comparison

A straightforward implementation scans backward from each deadline for a free slot and is O(n²) after sorting. Predecessor links avoid repeatedly walking occupied suffixes. An alternate deadline-sorted min-profit heap chooses a feasible subset and can then build an assignment. Variable-duration jobs require a different optimization model; this rule does not solve arbitrary weighted scheduling.

## H — Complexity

Sorting/output ordering cost O(n log n); the simple path-compressed predecessor forest here has a conservative O(n²) total bound from at most n searches each of at most n links, and O(n) auxiliary/output space. It deliberately does not claim inverse-Ackermann time: this implementation does not use union-by-rank. All finds are iterative. Checked long profit overflow throws.

## I — Pattern recognition

The key combination is unit duration, deadlines, optional jobs and additive profit. “Put the most profitable job first” means priority of selection, not chronological execution: its slot is deliberately as late as possible.

## J — Mistakes

Do not use this rule with arbitrary processing times or release times, reserve enormous deadline-sized arrays, include negative-profit jobs just to fill slots, or assume caller IDs are unique. Latest-slot links represent free predecessors, not a conventional connected-component interpretation.

## K — Practice

Local deadline/profit task: compare backward scan with predecessor links on the same instance. Extend only after specifying changed constraints. No fabricated LeetCode ID. Shared heap scheduling and fractional job counterexamples are useful reviews. Not Started.

## L — Worked problem

Why schedule profit100 at slot2 rather than1? Slot1 remains available for a later job with deadline1. The slot2 choice does not make the accepted high-profit job less feasible and leaves maximum flexibility for tighter jobs. This explains feasibility preservation, while the exchange property separately establishes profit optimality.

## M — Exercises

1. Derive the deadline-prefix feasibility criterion.
2. Show how variable durations break the model.
3. Trace predecessor updates for the displayed instance. [Answers](../SOLUTIONS.md#4-jobs).

## N — Interview questions

Why clamp deadlines to n? A plan with≤n jobs never needs more than n ordered slots, and shifting earlier preserves deadlines. Does path compression alone imply union-by-rank complexity? No; use the stated conservative bound.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. The independent subset feasibility oracle validates optimization and the returned witness separately.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |
| [134. Gas Station](https://leetcode.com/problems/gas-station/) | Medium | Greedy, Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#134) | Not Started |

[Previous lesson](../03-fractional-knapsack/README.md) · [Next lesson](../05-jump-frontiers/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
