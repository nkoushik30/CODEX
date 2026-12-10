# Sweep line, grouped events, overlap and exact union length

## A — Purpose and contract

A sweep processes sparse interval boundaries in sorted order instead of allocating every coordinate. Intervals are half-open[start,end), endpoints are any long, reversed intervals reject and empty intervals contribute nothing. Return maximum simultaneous overlap, BigInteger union length and positive constant-coverage slabs. Slabs are event-delimited, not necessarily merged into maximal equal-count spans.

## B — Invariant and correctness

Each start adds1 and each end subtracts1. Group all equal-coordinate deltas. Before processing coordinate x, active is the overlap throughout[previous,x); if positive, that slab contributes x−previous to the union. Apply the grouped delta, giving the correct count for[x,next). Recording peak after the group prevents false overlap between an interval ending at x and one starting there. Every coordinate gap is visited once and intervals cover it iff active>0, proving union and slab correctness. BigInteger subtraction avoids overflowing long endpoint distance.

## C — Model

```text
[1,4),[2,5),[5,7)
events: 1:+1,2:+1,4:-1,5:0,7:-1
slabs: [1,2):1 [2,4):2 [4,5):1 [5,7):1
union6, peak2
```

## D — Steps

Insert deltas in TreeMap<Long,Long>, skipping empties. Iterate ordered events; measure the previous positive slab with BigInteger(end)−BigInteger(start), then apply the net delta and update peak. Append immutable slabs to the output. Do not subtract long coordinates before converting to BigInteger.

## E — Complete Java

[SweepLine.java](../examples/SweepLine.java): Interval/Slab/Result and coverage. [DifferenceSweepChecks.java](../tests/DifferenceSweepChecks.java) independently checks small integer intervals by unit cells, including touching/duplicate/empty intervals, slabs, union and overlap. A full-long-span fixture verifies exact length2^64−1.

## F — Normal and boundary dry runs

Normal intervals in the diagram give events active1 at1,2 at2,1 at4,still1 at5,0 at7. Positive lengths1+2+1+2=6, peak2. Tricky[1,3),[3,5): net delta0 at3, peak stays1 rather than2, union4. A single[MIN_LONG,MAX_LONG) has union18446744073709551615 (2^64−1), which cannot fit signed long; endpoints remain valid. Only empty intervals give peak0/union0/slabs[].

## G — Approaches

A dense difference array costs coordinate-universe memory, excellent for small bounded coordinates. Sorting2n explicit events costs O(n log n); TreeMap grouping gives the same asymptotic bound while combining equal points. Merging sorted intervals also computes union length, but peak counts/slabs require additional state. Two-dimensional rectangle union needs a more advanced sweep/data structure, not this one-dimensional code unchanged.

## H — Complexity

O(n log n+s) ordered-map/iteration work and O(n+s) space for s≤2n−1 slabs. Coordinates and union length use at most about65 bits for long-domain union, so BigInteger arithmetic stays bounded here, unlike growing prefix products. Peak≤number of nonempty intervals. Output includes every positive event gap, so account for its size.

## I — Recognition

Sparse batched time/coordinate events, simultaneous occupancy and interval union suggest sweeping. Closed endpoint overlap has different tie semantics; half-open end/start events must be grouped consistently. Weighted passengers require weighted deltas and a capacity threshold, an explicit adaptation.

## J — Common mistakes

Do not process equal starts/ends separately while updating peak, allocate a universe-sized array for arbitrary long coordinates, cast an already-overflowed distance to BigInteger, or confuse union length with total interval-length sum. Touching endpoints have zero measure but may change overlap semantics under a closed model.

## K — Practice

[56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) (reported Medium), [1094. Car Pooling](https://leetcode.com/problems/car-pooling/) (Medium), [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/) (Medium). Official metadata/access, including premium state, unverified. Recommended56/1094/253;30–40 minutes; Not Started. These require their own output/weight conventions; original union/slab exercises below directly match the shared implementation.

## L — Worked task

For meetings[1,4),[2,5),[5,7), peak2 means two resources suffice under half-open time semantics; a meeting ending at5 frees its resource before another begins at5. Union6 means time covered by at least one meeting, while summing durations3+3+2=8 counts overlaps twice. The same event stream answers two distinct measurements.

## M — Exercises

1. Compare union/peak/slabs with direct unit-cell coverage on short integer intervals, including duplicates/touching/empties.
2. Test the full long endpoint span without subtracting in long first; explain grouped-event semantics and why this is a sparse difference array. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why group ties? Half-open activity changes by the net boundary event. Why BigInteger? The difference between valid long endpoints may exceed long. Does union determine peak? No. Is a slab list necessarily minimal? No, neutral event boundaries may split equal-count slabs.

## O — Revision and references

Trace coverage before applying the current delta and peak after the grouped delta. CP segment-union source retrieved2026-12-09, pinned revision9392ad98aabadd2bc2feab65b91881918dfe560e; [receipt](../../research/source-checks.json). Java/diagram/traces are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [1094. Car Pooling](https://leetcode.com/problems/car-pooling/) | Medium | Array, Prefix Sum, Sorting, Simulation, Heap (Priority Queue) | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#1094) | Not Started |
| [238. Product of Array Except Self](https://leetcode.com/problems/product-of-array-except-self/) | Medium | Array, Prefix Sum | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#238) | Not Started |
| [724. Find Pivot Index](https://leetcode.com/problems/find-pivot-index/) | Easy | Array, Prefix Sum | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#724) | Not Started |

[Previous lesson](../05-search-hashing/README.md) · [Next lesson](../../07-searching/01-bounds-invariants/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
