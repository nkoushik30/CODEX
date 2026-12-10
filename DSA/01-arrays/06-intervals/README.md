# Closed intervals: merge, insert and intersect

## A — Define endpoint semantics first

An interval `[start,end]` is closed here: both endpoints belong to it and start≤end. Thus `[1,3]` and `[3,5]` overlap at3 and merge into `[1,5]`; `[1,2]` and `[3,4]` do not overlap over real coordinates even though integer endpoints are consecutive. Half-open `[start,end)` scheduling uses different tie rules. State this before writing comparisons.

Use interval algorithms for coverage, time windows and ranges. Merge normalizes an arbitrary collection into sorted disjoint coverage. Insert preserves that form while adding one interval. Intersection returns coverage shared by two already normalized collections. These are different contracts with different available optimizations. Prerequisites are sorting, copying and pointer invariants.

## B — Correctness invariants

### Merge

Sort by start. Before processing the next interval, the output is the normalized union of all processed intervals. If its start exceeds the last output end, it cannot overlap any earlier output, so append it. Otherwise it overlaps the last interval and extends its end to the maximum. Because starts are sorted, no earlier disjoint interval can suddenly need merging. This preserves sorted disjoint coverage by induction.

### Insert

Input is sorted and pairwise disjoint under closed semantics. Copy intervals whose end<newStart. Merge every following interval whose start≤the growing newEnd, expanding both boundaries. Append the merged interval, then copy the remaining suffix. The invariant is three zones: definitely before, overlapping current merged range, and definitely after. As newEnd grows, more intervals may join the middle zone, so recheck the updated boundary.

### Intersection

For current intervals a,b, overlap is `[max(a.start,b.start), min(a.end,b.end)]` when start≤end. Advance the interval with the smaller end: it cannot overlap any later interval from the opposite list because those start after the opposite current end. Equal ends can advance either safely; the implementation advances b. Every emitted overlap belongs to both inputs; every possible overlap is considered before an exhausted interval is discarded.

## C — Coverage sketch

```text
A: [1-------4]         [8------10]
B:       [3-------6]       [9------12]
A ∩ B:   [3--4]           [9--10]
A ∪ B: [1-----------6] [8-----------12]
```

The gap(6,8) remains uncovered. An interval algorithm must not fill it just because the endpoints are integers.

## D — Algorithms

Merge validates and clones every pair, sorts the clones, and sweeps one output tail. Insert validates normalized input and the new interval, then uses three linear phases. Intersection validates both normalized lists, then uses two monotone indices. All outputs own new endpoint arrays, so modifying a result does not change the caller's input.

## E — Complete Java

[ArrayFamilies.java](../examples/ArrayFamilies.java) contains `mergeIntervals`, `insertInterval` and `intersectIntervals`. Invalid pair shape, start>end, or an unsorted/overlapping input where normalized input is required is rejected before result construction. Empty lists are supported. Comparator uses `Comparator.comparingInt`, not subtraction that can overflow. [Array-family checks](../tests/ArrayFamiliesChecks.java) compare coverage at both integer and half-integer points on generated small intervals, so incorrect merging across a real gap is detectable.

## F — Two dry runs per algorithm

### Merge normal

Input `[[1,3],[2,6],[8,10],[9,12]]`, already sorted in this example.

| Current interval | Last output before | Decision | Output after |
|---|---|---|---|
| [1,3] | none | Append | [[1,3]] |
| [2,6] | [1,3] | 2≤3: merge | [[1,6]] |
| [8,10] | [1,6] | 8>6: append | [[1,6],[8,10]] |
| [9,12] | [8,10] | 9≤10: merge | [[1,6],[8,12]] |

### Merge touching/contained

Input `[[3,5],[1,3],[2,2]]` sorts to `[1,3],[2,2],[3,5]`. The contained interval leaves end3 unchanged; the touching3 extends end5. Result `[[1,5]]`. Empty input gives `[]`.

### Insert normal

Normalized input `[[1,2],[4,5],[7,9]]`, insert `[3,8]`:

| Phase | Current | State |
|---|---|---|
| Before | [1,2] ends<3 | Copy it |
| Merge | [4,5] starts≤8 | Merged range remains[3,8] |
| Merge | [7,9] starts≤8 | Expand to[3,9] |
| Finish | No suffix | Return[[1,2],[3,9]] |

### Insert bridging endpoint equality

Input `[[1,2],[4,5]]`, insert `[2,4]`. First interval is not strictly before because end2 is not<start2. Merge it into[1,4], then merge[4,5] because start4≤end4. Return `[[1,5]]`. Inserting into empty input returns a cloned one-interval result.

### Intersection normal

A=`[[1,4],[8,10]]`, B=`[[3,6],[9,12]]`:

| a / b | Emitted | Pointer movement |
|---|---|---|
| [1,4] / [3,6] | [3,4] | a ends first→next a |
| [8,10] / [3,6] | none | b ends first→next b |
| [8,10] / [9,12] | [9,10] | a exhausted→stop |

### Intersection touching

A=`[[1,3]]`, B=`[[3,5]]` emits `[3,3]`, a one-point closed interval. A=`[]` with any normalized B returns `[]`. A point interval is not empty under this contract; using start<end would incorrectly drop it.

## G — Multiple approaches

For merging, repeatedly scan all interval pairs and combine overlaps until stable; this is a costly baseline and easy to implement incorrectly. Sorting plus a single sweep avoids repeated global searches. For insert, concatenating the new pair then running merge costs O(n log n); normalized input permits O(n) insertion. For intersection, all m·n pairs are a correct baseline, but normalized disjoint inputs permit O(m+n) pointer work.

## H — Complexity

Merge: O(n log n) sort plus O(n) scan, O(n) copied/result storage; the input is preserved. Insert: Θ(n) validation/copy/scan work and O(n) returned storage, O(1) scalar auxiliary work beyond result. Intersection: Θ(m+n) validation plus O(m+n) pointer work, returned output O(m+n) worst case and constant scalar workspace. If validation is omitted under a trusted precondition, some empty-list cases can terminate sooner; these implementations include validation in stated bounds. No recursion is used.

## I — Recognition

Range coverage with arbitrary overlaps suggests sorting/merging. One addition to normalized coverage suggests three-phase insertion. Shared coverage of two normalized lists suggests pointer intersection. Counting simultaneous events rather than union coverage suggests a sweep line with explicit tie semantics; the output is different, so do not reuse merging blindly.

## J — Mistakes

Sorting caller arrays in place can violate a preservation contract. Reusing endpoint arrays in output can create unexpected aliasing. Updating merged end to current end instead of maximum shrinks coverage for contained intervals. Wrong endpoint inequality loses one-point overlaps or fills gaps. Insert assumes sorted disjoint inputs; skipping this requirement can silently miss a range that should merge.

## K — Practice

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) | Medium | Sort and union sweep | Must Do | 30 min | Not Started |
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Normalized three-phase insertion | Must Do | 35 min | Not Started |
| [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) | Medium | Two normalized streams | Recommended | 30 min | Not Started |

*Official metadata/access is unverified. All listed candidates are included in the central catalog; local implementations/tests do not depend on live page access. Check current official endpoint constraints before submitting.

## L — Worked coverage task

Candidate [56. Merge Intervals](https://leetcode.com/problems/merge-intervals/) motivates union normalization; [986. Interval List Intersections](https://leetcode.com/problems/interval-list-intersections/) motivates shared coverage. Given A,B in C, compute union and shared coverage. Merge their concatenation for union `[[1,6],[8,12]]`; intersect normalized A,B for shared ranges `[[3,4],[9,10]]`. The output gap and closed endpoints are preserved. The Java methods are intentionally separate so a caller cannot confuse “covered by either” with “covered by both.” Correctness comes from the sweep/pointer invariants, not merely matching this picture.

## M — Exercises

1. Implement all three methods with preserved input arrays; test unsorted merge input, touching endpoints and a contained interval.
2. Build a half-step coverage oracle for small integer endpoints and compare merge/intersection results. Explain why testing only integer coordinates could miss an incorrect merge between `[1,2]` and `[3,4]`.

Separate implementation explanations and expected results are in [SOLUTIONS.md](../SOLUTIONS.md). The test oracle and original methods provide executable answers.

## N — Interview questions

**Closed versus half-open?** Endpoint equality changes overlap. **Why smaller end advances?** That interval cannot reach any later opposite interval. **Why clone pairs?** To preserve caller ownership and avoid aliasing. **Follow-up:** support interval deletions or online updates; this generally needs a maintained ordered structure rather than repeatedly sorting all ranges.

## O — Revision

State endpoint semantics, input normalization, mutation policy, tail-merge maximum and pointer-advance proof. Five checks: trace a contained interval, merge touching ranges, insert across several intervals, retain a one-point intersection, and derive validation-plus-algorithm complexity.

References: [Princeton sorting resources](https://algs4.cs.princeton.edu/20sorting/) are further research targets, not claimed current page verification. [Source status](../../REFERENCES.md).

[Previous: subarray extrema](../05-subarray-extrema/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: array practice](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

[Self-contained judge wrappers](../leetcode-solutions/README.md) are compiled in isolation. Official current constraints and online acceptance remain unverified.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../05-subarray-extrema/README.md) · [Next lesson](../07-products-and-water/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
