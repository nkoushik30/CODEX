# Linear/iterative/recursive search and boundary invariants

## A — Purpose and contract

Linear search checks each element and returns its first matching index or−1. Binary search exploits trusted nondecreasing random-access input. Our iterative and recursive exact APIs return the first occurrence, not an arbitrary equal position. Lower bound is the first index≥target, upper bound the first>target; either may return n. Bounds also define insertion and all equal occurrences. Inputs non-null/unmodified.

## B — Invariant and correctness

Lower-bound invariant: values before low are<target, values at/after high are≥target, and the unknown region is[low,high). Start0,n, evaluate middle=low+(high−low)/2; low=middle+1 on a low value, else high=middle. Each step preserves the partition and reduces its integer width. At convergence low is the first≥target. Upper changes the low-side test to≤target. Exact first checks equality at lower bound; equal positions form[lower,upper), so last=upper−1 if present. Recursive lower-bound maintains the same invariant and decreases high−low, providing both correctness and termination.

## C — Model

```text
[1,2,2,2,5], target2
before lower: [1] ; equal range [2,2,2] ; after upper: [5]
indices              1                 4
first/last =1/3; insertion lower=1
```

## D — Steps

Scan linearly for unsorted/one-off data. For bounds use a half-open unknown interval; never read index n. Check lower<n before reading equality. For first/last return[−1,−1] if absent. Recursive base low==high returns its boundary; midpoint formula is safe here because0≤low≤high≤n. It is not automatically safe with arbitrary negative sentinels/full signed ranges.

## E — Complete Java

[SearchAlgorithms.java](../examples/SearchAlgorithms.java): lowerBound/upperBound. [SearchExtensions.java](../examples/SearchExtensions.java): linearIndex,binaryFirst,recursiveBinaryFirst/recursiveLower,firstLast. [SearchChecks.java](../tests/SearchChecks.java) independently scans for boundaries/counts/first/last across duplicates, missing/extreme values. Root validator checks Java17; compile chapter examples/tests together for local checks.

## F — Normal and boundary dry runs

Lower normal[1,2,2,2,5],2: (low,high,middle)=(0,5,2)→high2;(0,2,1)→high1;(0,1,0)→low1; result1. Upper: (0,5,2)→low3;(3,5,4)→high4;(3,4,3)→low4; result4. Exact first1,last3,count3. Recursive lower follows[0,5)→[0,2)→[0,1)→[1,1), giving the same1; linear visits1 then2 at index1.

Tricky empty: bounds0, exact−1, first/last[−1,−1], recursive base[0,0) immediately0 without access. Missing target3 gives lower=upper=4 and absent exact, not value5. Singleton MAX with targetMAX has lower0/upper1 without computing target+1 (which would overflow). Linear missing inspects all n, unlike a successful early match.

## G — Approaches

Linear O(n) needs no sortedness and may beat preprocessing for one query. Binary O(log n) requires random access and sorting already available; sorting solely for one query costs O(n log n) and may lose original indices. Recursive binary uses call stack; iterative uses constant workspace. Hash lookup offers expected O(1) after a different preprocessing/space tradeoff.

## H — Complexity

Bounds/iterative first/first-last O(log(n+1)) comparisons/O(1) workspace; recursive O(log(n+1)) stack. Linear O(n)/O(1). First-last performs a constant number of bounds, still logarithmic. Comparison/hash payload costs are separate from index operations. Sorting validation is a precondition, not an O(n) hidden scan.

## I — Recognition

Sorted static membership, first/last duplicate, insertion position and boundary counting suggest lower/upper bounds. Unsorted input without preprocessing suggests linear search. A monotone boolean predicate is the deeper generalization; sorted values are one example.

## J — Common mistakes

Do not use mid=(low+high)/2 without overflow reasoning, update low=middle in a lower-mid loop, read n, return a bound as proof of equality, or implement upper as lower(target+1) at MAX. State which interval convention each line maintains.

## K — Practice

[704. Binary Search](https://leetcode.com/problems/binary-search/) (reported Easy), [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) (Easy), [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) (Medium). Official metadata/access unverified. Must Do all;20/20/30 minutes; Not Started.

## L — Worked task

Local34 summary[5,7,7,8,8,10],target8: lower3,upper5, output[3,4]. Missing6 has lower=upper1 but values[1]=7, so output[−1,−1]. Search insertion for6 is nevertheless1, showing absence and insertion are different outputs from the same boundary.

## M — Exercises

1. Implement iterative/recursive first and both bounds, comparing with direct scans on empty/duplicate/extreme arrays.
2. Derive first/last/insertion/count from boundaries and reproduce an infinite-loop bug caused by low=middle. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why logarithmic? Each unknown interval approximately halves. Why check equality? A bound locates a partition even if target absent. Why recursive stack? Each recursive call retains its frame. Is midpoint always safe? Only under its documented bound arithmetic.

## O — Revision and references

Write the invariant and interval before code, then test empty/single/MAX. CP binary-search source retrieved2026-12-09 at pinned9392ad98aabadd2bc2feab65b91881918dfe560e; [receipt](../../research/source-checks.json). Java/proofs are original.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [704. Binary Search](https://leetcode.com/problems/binary-search/) | Easy | Array, Binary Search | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#704) | Not Started |
| [35. Search Insert Position](https://leetcode.com/problems/search-insert-position/) | Easy | Array, Binary Search | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#35) | Not Started |
| [34. Find First and Last Position of Element in Sorted Array](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#34) | Not Started |

[Previous lesson](../../06-prefix-range/06-sweep-line/README.md) · [Next lesson](../02-rotated-arrays/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
