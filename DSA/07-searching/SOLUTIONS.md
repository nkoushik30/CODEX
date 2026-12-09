# Searching — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Complete original Java17 sources are linked below. Local tests/compilation are not online accepted submissions; official current metadata/access remain unverified.

## 1. Search and bounds

Linear returns the first exact match while scanning and requires no sorting. Lower bound partitions<target from≥target; upper partitions≤target from>target. Both use unknown[low,high), midpoint low+(high−low)/2 and a strictly decreasing width. Recursion uses the same partition with base low==high and O(log n) stack; iterative uses O(1) workspace. Exact first checks lower<n and equality, while first/last is[lower,upper−1] only if present. Insertion returns lower even when absent.

On[1,2,2,2,5],2, lower states[0,5)→[0,2)→[0,1)→[1,1), returning1; upper states[0,5)→[3,5)→[3,4)→[4,4), returning4. Exact first1,last3,count3. Missing3 has lower=upper4 but is absent; empty bounds0 and exact−1. MAX input needs no target+1 overflow workaround. Full [SearchAlgorithms.java](examples/SearchAlgorithms.java), [SearchExtensions.java](examples/SearchExtensions.java); binary O(log(n+1)), linear O(n). [SearchChecks.java](tests/SearchChecks.java) independently scans every result.

## 2. Rotated structure

Distinct target search identifies a sorted half, retaining it only when target lies in its closed/open value range. [4,5,6,7,0,1,2],0 moves left to4 after mid7, then right to4 after mid1, finding index4. Singleton missing/empty return−1. Duplicates with equal left/mid/right cannot identify the half; after middle mismatch those endpoints are known non-targets and can be removed safely.

[1,1,1,3,1],3 first removes equal ends, then finds3 at3. All1s looking for2 removes only a few positions per round and has Θ(n) worst-case. Minimum compares mid to right, retaining mid when smaller and dropping one duplicate right when equal. [2,2,2,0,1] narrows to0; empty OptionalInt.empty; all equal also linear worst-case. Full rotated methods in [SearchExtensions.java](examples/SearchExtensions.java). Distinct logarithmic; duplicate variants worst linear. Tests compare every small rotation with scans. Conventional153/154 adapters require nonempty minimum and call orElseThrow instead of inventing a missing value.

## 3. Peaks and ternary

Binary weak peak follows a rising middle edge right; otherwise a weak peak remains at/before mid. [1,2,3,1] returns index2/value3. [1,2,2,3] may return index1/value2, which is locally≥neighbors but is not global3. Adjacent-unequal inputs make weak peaks strict; global monotonic/unimodal structure is a separate stronger premise.

Ternary assumes strict increase, optional global maximum plateau, strict decrease. Compare thirds; lower first value rules out the left region, higher first rules out right, equality retains between them. Scan the final≤4 positions. [1,3,7,9,8,4,0] compares7<8 then scans3..6, returning9 at3. [1,3,9,9,9,4,0] retains plateau2..4 and returns any9. Invalid[0,0,0,0,0,1] can lose the far-right maximum after equal comparisons, showing why flat low shoulders are excluded.

Full `weakPeakIndex`/`ternaryMaximumIndex`: [SearchExtensions.java](examples/SearchExtensions.java), O(log n)/O(1) under their distinct contracts. Tests verify neighbors on arbitrary arrays and global maxima only on constructed valid mountains. A linear global scan is the safe O(n) alternative without unimodality. Continuous ternary needs explicit numerical error/stopping policy and is not claimed by this discrete API.

## 4. Predicate direction and arithmetic

First feasible has false→true predicate and checks high for existence; use lower middle, true→high=mid, false→low=mid+1. Last has true→false, checks low, uses upper middle, true→low=mid,false→high=mid−1. x≥7 on0..10 returns7 after mids5,8,7,6; x≤7 after5,8,6,7. All false returns empty, singleton true that endpoint.

`lastFeasible` computes upper middle using difference/2+difference%2, avoiding overflow in difference+1 on0..Long.MAX_VALUE. Nonnegative bounds ensure subtraction fits; arbitrary signed full-domain intervals are outside the contract. Predicates must be pure/consistent and monotone; a generic search cannot validate those properties in logarithmic work. Full methods in [SearchExtensions.java](examples/SearchExtensions.java), O(predicateCost*log(range+1))/O(1) search storage. OptionalLong distinguishes missing from feasible0.

## 5. Minimum shipping capacity

Bounds are max weight and total; strictly positive weights, nonempty input and days>0. Greedily pack each day as far as capacity permits in original order. Any feasible partition can shift its first boundary to that greedy endpoint without leaving more suffix work; induction proves minimum days for the tested capacity. Higher capacity never hurts, giving a valid false→true predicate.

[1,2,3,1,1],days4, capacities5/4/3 use2/3/3 days, narrowing answer3. A smaller capacity cannot fit the weight3, so optimum is proved. [MAX,MAX],days1 needs4294967294L, while days2 needsMAX. Full `minCapacity`/`canShip`: [SearchAlgorithms.java](examples/SearchAlgorithms.java), O(n log(sum−max+1))/O(1). [AnswerSearchChecks.java](tests/AnswerSearchChecks.java) enumerates every small contiguous partition. Sorting weights is invalid because shipping order is part of the task. Adapter1011 checks long-to-int output narrowing.

## 6. Maximum minimum separation

Sort a copy and greedily choose the earliest next coordinate at least distance away. Moving a feasible choice earlier leaves at least as much room for the remaining choices; induction proves feasibility. Larger distance cannot improve placement, yielding true→false search. Duplicate input positions are separate available slots and may make optimum0. Require2≤count≤n.

[1,2,3,4,7],count3, distance3 permits1,4,7;5 and4 permit only two, so optimum3. [7,7,7],count3 gives0. [MIN,MAX],count2 gives4294967295L, using promotion before subtraction. Full `maximumMinimumDistance`/`canPlace`/`lastFeasible`: [SearchExtensions.java](examples/SearchExtensions.java), O(n log n+n log(width+1)) time/O(n) copy. Independent tests inspect all selected subsets and every pair distance, checking no input mutation. Adapter1552 narrows checked output to conventional int.

## 7. Exact sqrt and finite exponential search

For nonnegative n, largest r with r²≤n is found through equivalent positive comparison r≤n/r, avoiding square overflow. Upper midpoint is positive whenever the loop runs. n8 tries4(reject),2(accept),3(reject)→2; n0/1 give0/1; Long.MAX_VALUE gives3037000499. Independent BigInteger checks establish r²≤n<(r+1)². Negative n rejects.

Exponential bracketing doubles until bound value≥target or capped n, then lower-bounds the safe interval. [1,2,2,5,9],2 stops at bound1 and finds first1. Target10 grows1→2→4→5(cap) and returns−1. Every passed bound was strictly below target, so duplicates cannot hide an earlier equal outside the bracket. Empty−1, singleton present0. This finite-array implementation does not promise an unbounded stream/accessor protocol.

Full `floorSqrt`/`exponentialFirst`: [SearchExtensions.java](examples/SearchExtensions.java), O(log n) numeric steps/O(log(p+2)) comparisons near a found first position p, respectively; O(1) storage. Sqrt's bounded long domain takes about32 iterations at most. Random access is part of exponential-search cost. Adapter69 preserves exact floor within its int input domain.

## 8. Matrix ordering

Global row-major[[1,3,5],[7,9,11]],9 lower-bounds flattened positions0..6 and finds4→row1,col1. Matrix[[1,4],[2,5]] is only row/column sorted: target2 uses top-right4→left1→down2. Flattening1,4,2,5 is unsorted and invalidates binary elimination. Missing3 exits after4→1→2; empty/zero-column returnsfalse; ragged/null rows reject.

Canonical `searchRowMajor` and `searchRowsAndColumns`: [ArrayFamilies.java](../01-arrays/examples/ArrayFamilies.java), [matrix A–O instruction](../01-arrays/09-matrices/README.md), [tests](../01-arrays/tests/ArrayFamiliesChecks.java), [adapters74/240](../01-arrays/leetcode-solutions/README.md). Shape validation scans rows, so total costs include O(rows): global O(rows+log(rows*cols+1)), staircase O(rows+cols), O(1) workspace. Long flattened bounds avoid int dimension-product overflow. Ordering itself remains a trusted precondition.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
