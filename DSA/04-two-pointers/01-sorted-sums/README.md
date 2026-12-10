# Opposite pointers and sorted two/three/four/k-sum

## A — Discard a provably impossible region

Two pointers are useful when one state update can eliminate many candidates without losing an answer. For a nondecreasing array, opposite endpoints support pair-sum elimination. Fixing earlier values reduces three/four/k-sum to that pair base case. Sorting is essential to the elimination proof; moving endpoints arbitrarily on an unsorted array is not valid.

The shared kSum method accepts non-null int arrays, k≥2 and a long target, sorts a copy and returns unique nondecreasing value tuples in lexicographic order. It does not enumerate all index combinations or mutate input. k>n gives empty. Intended k is small; recursion depth for large k can exceed Java stack limits.

## B — Invariants and proofs

For pair sum with current left/right, all candidates outside the remaining interval have been disproved. If a[left]+a[right]<target, every pair using left and a smaller available partner is also too small; discard left. If the sum is too large, every pair using right and a larger available partner is too large; discard right. On equality emit and skip duplicates of both endpoints to enumerate unique value pairs.

For k>2, fix each distinct next value at increasing index, recurse on its strict suffix for k−1 values, then undo that path choice. Induction on k proves all increasing-index combinations are considered. Equal choices at the same recursion depth yield the same value tuples, so skip them; equal values at different depths remain valid distinct positions. Bound pruning compares target to the k smallest/largest remaining values. A target outside that interval cannot be achieved. Sorted traversal plus the pair scan yields lexicographic output without a final global sort.

## C — Elimination model

```text
sorted [-2,0,3,8], target6
left=-2, right=8 -> sum6, found
if sum were too small: no partner <=right can rescue this left
if sum were too large: no partner >=left can rescue this right
```

## D — Steps

For existence on trusted sorted input use the two-endpoint loop. For kSum clone/sort, recursively check enough remaining items and tight min/max sums, use a pair base, and accumulate immutable copies of completed paths. Promote before addition. Feasible int-array k-sums fit long, so bound-checked recursive target subtraction also stays safe. Extremely large long targets prune before subtraction.

## E — Java

[TwoPointerPatterns.java](../examples/TwoPointerPatterns.java) supplies hasPairSumSorted; it trusts sorting. [PointerApplications.java](../examples/PointerApplications.java) supplies kSum/search, including normal3/4-sum main examples. [PointerApplicationsChecks.java](../tests/PointerApplicationsChecks.java) independently enumerates all subsets for k2..5 on short arrays, canonicalizes tuples and compares exact sorted output, including duplicates/extremes and no input mutation.

## F — Two dry runs per major variant

Pair normal[-2,0,3,8],6: left0/right3 sum6→true. Tricky[1,2,4,8],7: sums9→right2; sum5→left1; sum6→left2; left==right stops→false. A single value cannot pair with itself. Two MAX_VALUEs match4294967294L safely.

Three-sum normal[-1,0,1,2,-1,-4],0 sorts[-4,-1,-1,0,1,2]. Fix−4: suffix maximum pair3<4, prune. Fix first−1: pair−1/2 hits0→[-1,-1,2], then0/1 hits→[-1,0,1]. Skip the repeated fixed−1; fixed0 has no feasible suffix sum0. Return two tuples. Tricky[0,0,0,0],0 emits[0,0,0] once; duplicate root and pair values skip. [0,0] has insufficient positions.

Four-sum normal[1,0,-1,0,-2,2],0 sorts[-2,-1,0,0,1,2]. Fix−2 then−1: residual3 finds1+2, emit[-2,-1,1,2]. Fix−2 then0: residual2 finds0+2, emit[-2,0,0,2]. Fix−1 then0: residual1 finds0+1, emit[-1,0,0,1]. Later choices prune/skip. Tricky four MAX_VALUEs and target8589934588L emit one all-MAX tuple; an int target/sum would overflow. A target Long.MAX_VALUE exceeds the upper sum bound and returns empty.

General k normal[1,2,3,4,5],k5,target15: successive fixed choices1→2→3 leave base pair4+5=9; emit[1,2,3,4,5]. Boundary k6 has too few values and returns empty before sorting; k1 rejects by contract. For k2 the recursion immediately uses the same tested pair base.

## G — Approaches

Brute pairs O(n²), triples O(n³), quadruples O(n⁴). Sorted pair scanning O(n) after sorting; fixing k−2 choices plus pair scan gives O(n^(k−1)) for fixed k≥2, plus O(n log n) sorting. Hash-based triplets use expected quadratic search plus output sorting, covered in [Hashing](../../03-hashing/04-frequency-complements/README.md). Choose value versus index outputs before comparing approaches.

## H — Complexity

For fixed small k: O(n log n+n^(k−1)+k*u) time for u output tuples; O(n+k) working storage including sorted copy/path/recursion plus O(k*u) output. Pruning spends O(k) per call, absorbed for fixed k; variable k must retain that factor and recursion/combination growth rather than claiming a universal polynomial. Existence on already-sorted input is O(n) time/O(1) workspace. Recursive depth O(k) can overflow the stack for unrealistic large k.

## I — Recognition

Sorted monotone comparison plus a target suggests endpoint elimination. Three/four-sum can fix values and reuse a smaller solver. Unsorted original-index requirements need an index-aware representation or a hash approach. Values may repeat; positions may not.

## J — Mistakes

Do not use int arithmetic then cast, skip duplicates across all depths, reuse the same position, or retain a mutable path in outputs. Sorting input in place violates this method's copy contract. A pointer movement needs an impossibility proof, not a heuristic about “getting closer.”

## K — Practice

[167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) (reported Medium), [15. 3Sum](https://leetcode.com/problems/3sum/) (Medium), [18. 4Sum](https://leetcode.com/problems/4sum/) (Medium). Official metadata/access unverified. Must Do167/15, Recommended18;25/40/45 minutes; Not Started.167 returns1-based indices, whereas generic kSum returns values.

## L — Worked task

Local18 summary uses the four-sum normal input in F and returns exactly its three canonical tuples. The two zeros may both be selected because they are distinct positions. Skipping every repeated value globally would incorrectly remove[-2,0,0,2]. Skip equal choices only within one recursion depth and equal endpoint outputs within the pair base.

## M — Exercises

1. Prove both pair pointer moves and compare the result with all index pairs on sorted short arrays.
2. Implement generic kSum and validate k2..5 against subset enumeration; include duplicates, long targets and input immutability.

[Answers](../SOLUTIONS.md).

## N — Interview checks

**Why sorted?** It proves entire discarded regions impossible. **Why two duplicate policies?** Same-depth choices repeat outputs, while different depths may require multiplicity. **Why copy path?** Later backtracking changes it. **Why fixed k in complexity?** The exponent and recursion costs depend on k.

## O — Revision

Derive elimination, recurse to a pair base, and test overflow before optimizing pruning. Code/proofs are original; Java numeric contracts and [research receipts](../../research/source-checks.json) support implementation assumptions. [Reference limitations](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [18. 4Sum](https://leetcode.com/problems/4sum/) | Medium | Array, Two Pointers, Sorting | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#18) | Not Started |
| [167. Two Sum II - Input Array Is Sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/) | Medium | Array, Two Pointers, Binary Search | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#167) | Not Started |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#141) | Not Started |

[Previous lesson](../../03-hashing/08-hash-designs/README.md) · [Next lesson](../02-compaction-partition/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
