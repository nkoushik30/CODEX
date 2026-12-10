# Counting, signed radix and bounded-domain bucket sorting

## A — Purpose and contract

Non-comparison methods exploit key representation/distribution. Counting supports int values only when max−min+1 fits a positive caller-selected memory budget. Radix supports all signed ints with four stable8-bit passes. Bucket accepts finite doubles0≤x<1 (including−0.0), explicit positive bucket count, and Java Double.compare ordering. All mutate the supplied non-null array using extra storage; invalid domains reject before writes.

## B — Invariant and correctness

Counting counts each key, prefix-converts counts to starting offsets and stably scatters input in encounter order. Every output slot belongs to exactly one key interval. Radix treats key=value XOR MIN_VALUE so unsigned key order matches signed int order. Stable least-significant-byte passes preserve prior lower-byte ordering inside equal current-byte groups; induction gives full transformed-key order after four passes. Bucketing maps monotone value intervals to ordered buckets, sorts each bucket by insertion and concatenates; every earlier bucket's values precede later ones.

## C — Model

```text
count [-1,2,-1,0]: counts [2,1,0,1], starts [0,2,3,3]
radix signed key: MIN->00000000, -1->7fffffff, 0->80000000, MAX->ffffffff
bucket [0,1) -> monotone intervals, sort inside each
```

## D — Steps

Compute counting range in long before allocating; reject above budget, count/offset/scatter/copy. Radix count256 bytes, offset/scatter, swap buffers each pass; four passes end in original array. Bucket validate finite bounds, distribute, use strict Double.compare insertion, concatenate. Negative zero sorts before positive zero; clamped final bucket index guards floating endpoint rounding. Domain checks do not guarantee sufficient machine memory for an enormous requested budget.

## E — Complete Java

[DistributionSorts.java](../examples/DistributionSorts.java): countingSort,signedRadixSort,bucketSort. [SortingChecks.java](../tests/SortingChecks.java) compares with Arrays.sort, verifies every signed extreme/range rejection/unchanged invalid input, bucket boundaries/−0.0 and invalid NaN/infinity/1. Big positive range does not silently allocate a universe-sized table.

## F — Normal and boundary dry runs

Counting normal[-1,2,-1,0] has range4, counts[2,1,0,1], starts[0,2,3,3], scatter[-1,-1,0,2]. Tricky[MIN,MAX] range4294967296 exceeds any int budget, so rejects before mutation; empty with valid budget returns.

Radix normal[-1,0,1,MIN,MAX]: first low-byte pass gives[0,MIN,1,-1,MAX]; middle two byte passes retain that order; high-byte pass gives[MIN,-1,0,1,MAX]. Tricky all equal or empty still executes four bounded passes safely; stability of every pass is necessary even if only final primitive values are observable.

Bucket normal[.78,.17,.39,.26,.72],B5: buckets0=[.17],1=[.39,.26],3=[.78,.72]; sorted concatenation[.17,.26,.39,.72,.78]. Tricky[+0.0,-0.0,nextDown(1.0)] keeps zeros in bucket0 and orders−0.0 before+0.0; near1 stays in final bucket. NaN,1 and negatives reject. All items in one descending bucket give quadratic insertion work.

## G — Approaches

Comparison sorting has Ω(n log n) lower bounds for arbitrary distinct keys; these methods use stronger structure and do not contradict it. Counting is good for narrow ranges; radix for fixed-width integers with extra buffer; buckets for a known distribution/domain. A bucket-sort name alone does not promise linear time.

## H — Complexity

Counting O(n+R) time/O(n+R) extra, R key range within budget. Signed radix O(4(n+256)) time/O(n+256) extra for32-bit ints. Bucket O(n+B+sum bucketSize²) worst-work bound; under suitable independent uniform distribution expected O(n+B+n²/B), linear when B proportional to n; worst O(n²+B). Fixed-width pass claims change for arbitrary-length keys. Payload stability follows scattering/insertion rules, not mere sorted primitive equality.

## I — Recognition

Bounded integer alphabet suggests counts; fixed-width bits suggest radix; roughly uniform normalized real distribution suggests buckets. Very wide sparse ranges favor comparisons over counting memory. Key-domain validation is part of choosing the algorithm.

## J — Common mistakes

Do not compute max−min in int, use an unstable radix pass, forget signed-key transformation, call all bucket inputs linear, accept NaN with ordinary comparisons, or confuse input mutation with constant space. A caller memory budget is a guard, not an allocation-success promise.

## K — Practice

[912. Sort an Array](https://leetcode.com/problems/sort-an-array/) (reported Medium), [164. Maximum Gap](https://leetcode.com/problems/maximum-gap/) (Hard), [1122. Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) (Easy), [75. Sort Colors](https://leetcode.com/problems/sort-colors/) (Medium). Official metadata/access unverified. Recommended912/1122/75, Advanced164;25–50 minutes; Not Started.164/relative ordering require task-specific bucket/count reasoning beyond blindly calling this normalized-double routine.

## L — Worked task

Sort signed[MIN,-1,0,MAX]. Unsigned raw bytes would place nonnegative values before negative ones; XOR MIN flips the sign bit so transformed high-byte ranges put negatives first while preserving their internal order. Stable byte passes then recover exact Java int ascending order without subtracting keys.

## M — Exercises

1. Compare counting/radix with the library across negatives/extremes and validate memory guards.
2. Test buckets under uniform and concentrated distributions, including signed zero and rejected endpoints; explain expected versus worst cost. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why radix stable? Higher-byte grouping must retain lower-byte order. Why XOR MIN? Converts signed order to unsigned bit order. Why counting range guard? Space depends on universe span, not just n. Why buckets can be quadratic? One large insertion-sorted bucket.

## O — Revision and references

State domain, distribution, passes and memory before claiming linear time. Algorithms/proofs original; [Java/Princeton sources](../../research/source-checks.json) retrieved2026-12-09 support related comparison/library behavior. [Research limitations](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [164. Maximum Gap](https://leetcode.com/problems/maximum-gap/) | Medium | Array, Bucket Sort, Radix Sort, Sorting, Pigeonhole Principle | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#164) | Not Started |
| [1122. Relative Sort Array](https://leetcode.com/problems/relative-sort-array/) | Easy | Array, Hash Table, Bubble Sort, Counting Sort, Sorting, Quick Sort | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#1122) | Not Started |
| [169. Majority Element](https://leetcode.com/problems/majority-element/) | Easy | Array, Hash Table, Divide and Conquer, Counting, Sorting, Boyer-Moore Voting | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#169) | Not Started |

[Previous lesson](../04-heap-sort/README.md) · [Next lesson](../06-order-pair-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
