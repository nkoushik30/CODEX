# Activity selection, interval partitioning and train platforms

## A — Purpose and contract

Intervals have long endpoints and start<end. Selection/partitioning use half-open[start,end), so touching intervals can share a resource. `maximumActivities` returns a maximum-cardinality compatible subset. `partition` returns minimum rooms plus room IDs in original input order. `platforms` additionally accepts an explicit touching-conflicts flag; arrivals must precede paired departures, using one common absolute timeline. Overnight clock normalization is the caller's responsibility.

## B — Invariant and proof

Earliest-finish exchange: replace the first activity of an optimum by the globally earliest-finishing activity. It ends no later, leaving its suffix feasible; repeat on the compatible suffix.

Partitioning processes starts in order. Reuse the earliest-ending room if it is free; otherwise every existing room is busy at this start, so those intervals plus the new one form a simultaneous-overlap lower bound. Allocating one more room meets that bound. Keeping one latest end per allocated room suffices; stale-but-free rooms may remain in the heap and are reused later.

Platform sweeping orders equal-time departures before arrivals for half-open intervals, and arrivals before departures when touching conflicts. Active count is the exact number of simultaneous trains under that policy; its maximum is necessary and sufficient.

## C — Model

```text
intervals: 0:[0,3) 1:[1,2) 2:[2,4) 3:[4,5)
selected:             1 → 2 → 3
room IDs in input order: [0,1,1,0]
max simultaneous =2
```

## D — Steps

Selection: sort a copy by end/start/id and accept starts≥last end; use a first flag rather than a numeric sentinel. Partition: sort indexed intervals by start/input order, poll a free earliest-end room or create one, store assignment by original index. Platforms: independently sort arrival/departure copies and sweep according to the explicit tie rule.

## E — Java implementation

[GreedyScheduling.java](../examples/GreedyScheduling.java) methods `maximumActivities`, `partition`, `platforms`. [GreedyScheduleChecks](../tests/GreedyScheduleChecks.java) compares all subsets for selection and direct endpoint overlap counts for resources, then validates actual room assignments. Shared heap scheduling applications also appear in [Chapter15](../../15-heaps/06-scheduling-greedy-lazy/README.md).

## F — Normal and edge dry runs

Selection normal the four displayed intervals returns IDs1,2,3. Boundary empty returns[];[MIN,0),[0,MAX) both fit, showing why no MIN sentinel is needed.

Partition normal returns2 rooms and assignment[0,1,1,0]. At start2, room1 ended at2 and is reused; at start4, room0 ended at3 and is reused. Boundary empty returns0/[]; equal intervals[1,2),[1,2) require two rooms.

Platforms normal arrivals1,2/departures2,3 require1 when touching does not conflict but2 when it does. Boundary empty arrays yield0; mismatched arrays or arrival≥paired departure are rejected before sorting.

## G — Approach comparison

Selection by earliest start or shortest duration can block more later activities. Enumerating all subsets is an exponential reference. Pairwise conflict checks can validate a partition but do not find the optimal resource count efficiently. The heap gives a concrete assignment; two sorted endpoint lists suffice if only the count is required.

## H — Complexity

All three methods take O(n log n) time and O(n) auxiliary copied arrays/lists/heap, with O(n) assignment/subset output where applicable. Java object sorting may use temporary O(n) storage. No subtraction compares long endpoints. Heap room count never exceeds n; no recursive search frames are used.

## I — Pattern recognition

Maximize the number on one resource → earliest finish. Cover every interval with minimum resources → overlap depth and earliest available room. These objectives differ even though both sort intervals. Time ties are part of the problem statement.

## J — Mistakes

Do not compare only consecutive original intervals, assume input is sorted, mix closed and half-open conventions, or use arrival/departure local clock times across midnight without normalization. Releasing every ended room is unnecessary for this one-entry-per-room heap model; it would be necessary in a distinct active-interval counting model.

## K — Practice

LC435 Non-overlapping Intervals (reported Medium): removals=n−maximum compatible count,40 minutes. LC253 Meeting Rooms II (reported Medium) has a shared Chapter15 adapter. Official metadata/access unknown; Not Started. Local platform task asks you to implement both tie conventions explicitly.

## L — Worked problem

Why removals=n−maximum kept? Every removal plan leaves a compatible subset and every compatible subset can be kept by deleting its complement. Optimizing one is exactly the other. This reduction requires the same overlap convention.

## M — Exercises

1. Trace both platform tie policies for[1,2],[2,3].
2. Explain why room count equals peak overlap.
3. Give a counterexample to earliest-start activity selection. [Answers](../SOLUTIONS.md#2-intervals).

## N — Interview questions

Is every maximum subset unique? No. Can you use one heap per interval instead of one per room here? Only with changed invariants/counting logic. Why keep original input indices? IDs can repeat, but each input interval still needs its own assignment.

## O — Revision and references

Original proof and implementation; [recorded source receipts](../../research/source-checks.json) distinguish retrieved references from unavailable official metadata. Local tests are not online submissions. Read tie policies before comparing this chapter with any external platform formulation.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [435. Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/) | Medium | Greedy, Array, Dynamic Programming, Sorting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#435) | Not Started |
| [45. Jump Game II](https://leetcode.com/problems/jump-game-ii/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#45) | Not Started |
| [55. Jump Game](https://leetcode.com/problems/jump-game/) | Medium | Greedy, Array, Dynamic Programming | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#55) | Not Started |

[Previous lesson](../01-exchange-counterexamples/README.md) · [Next lesson](../03-fractional-knapsack/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
