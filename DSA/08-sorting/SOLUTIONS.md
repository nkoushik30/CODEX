# Sorting — separate worked answers

Attempt [EXERCISES.md](EXERCISES.md) first. Full original sources are linked per family; all target Java17. Local checks are not online accepted submissions.

## 1. Elementary passes and gaps

Bubble[3,1,2] swaps to[1,3,2] then[1,2,3]; a later no-swap pass proves ordered adjacency and terminates. Reverse[3,2,1] needs every inversion swap. Strict>keeps equal identities stable. Selection picks the suffix minimum: [3,1,2]→[1,3,2]→[1,2,3]; [2a,2b,1]→[1,2b,2a] proves instability. Selection still scans n(n−1)/2 pairs on sorted input.

Insertion holds the next value and shifts strictly larger prefix values; [3,1,2]→[1,3,2]→[1,2,3]. Sorted input has no shifts and linear comparisons, reverse has quadratic shifts; work relates to inversion count. Shell[4,1,3,2] gap2→[3,1,4,2], gap1→[1,2,3,4]. [2a,3,1,2b] gap2 produces[1,2b,2a,3], retaining reversed equals at final insertion, so not stable.

Full [SortingAlgorithms.java](examples/SortingAlgorithms.java). Bubble/insertion Θ(n) best/O(n²) worst, selection Θ(n²), halving-gap Shell O(n²) worst with gap-dependent behavior. All O(1) workspace; Shell's sorted passes are not the same linear best case as insertion. Independent library comparisons cover empty/sorted/reverse/duplicate/extreme ints.

## 2. Stable/adaptive merge

Recursively sorted halves merge by choosing the smaller front, left on equality. [3]|[1,2] gives[1,2,3]; [2a]|[1b,2c] gives[1b,2a,2c]. Within-half stability holds inductively and the left tie preserves cross-half identity order. If last left≤first right, concatenation is already ordered; skip the merge. On sorted input every internal node needs only that boundary comparison, giving O(n) work including tree traversal/allocation; worst O(n log n).

Full int/generic merge in [SortingAlgorithms.java](examples/SortingAlgorithms.java), one O(n) buffer plus O(log n) stack. Generic typed clone avoids unchecked array casts and only copies references. [JavaSortLab.Entry](examples/JavaSortLab.java) identities verify key-only stability, with explicit comparator-call bound on sorted records. This boundary skip is simpler than full natural-run TimSort; the library implementation/contract is discussed separately. Shared public int merge assumes valid sorted halves, a distinct sufficient buffer and valid bounds.

## 3. Partition contracts and quicksort

Lomuto[4,2,5,1,3] with last pivot3 gives[2,1,3,4,5], final pivot index2. Recurse excluding2. Hoare with middle value5 gives[4,2,3,1,5], split3/value1; recurse0..3 and4..4 because the split is not a finalized pivot. Three-way pivot3 gives[2,1,3,5,4], equal[2,2]; only outer regions need sorting. A right-swapped value remains unclassified, so do not advance scan on the greater case.

Actual seed42 random-three-way trace for[3,1,3,2,3,0]: pivot index5/value0→[0,3,2,3,1,3], equal[0,0]; range1..5 pivot index2/value2→[0,1,2,3,3,3], equal[2,2]; range3..5 pivot index3/value3→equal[3,5], done. All equal forms one band; last-pivot Lomuto all equals keeps a size n−1 side and can be quadratic. Hoare[2,2] still returns split0 after equal swaps/crossing.

Full [PartitionSorts.java](examples/PartitionSorts.java). Every partition linear/O(1); quicksort expected/average O(n log n) under its stated pivot assumptions, O(n²) worst. Recursing on the smaller side and iterating the larger bounds stacked depth O(log n) independently of balance/time. None promises stability. Tests check all inequalities, outside cells, permutations and no failure on large equal/sorted-stack cases. A random seed is reproducibility, not a deterministic balance guarantee.

## 4. Heap build and extraction

Build[4,1,3,2] bottom-up to[4,2,3,1]. Swap4 to the end, repair to[3,2,1,4]; swap3/repair→[2,1,3,4]; swap2→[1,2,3,4]. Heap prefix always dominates children; sorted suffix stores final largest values. Sift follows only the displaced root branch, choosing the larger child. Empty/single loop bounds prevent dereferences; all equals can stop sifts early but identity stability is not guaranteed.

Full heapSort/sift in [SortingAlgorithms.java](examples/SortingAlgorithms.java). Build O(n) by summing node heights, extraction O(n log n) worst, O(1) auxiliary storage and no recursion. This source can do less work on equal values, so an unconditional per-input Θ(n log n) claim would be wrong. [Adapter912](leetcode-solutions/912/Solution.java) is a complete efficient deterministic sort.

## 5. Domain-based methods

Counting[-1,2,-1,0]: range4, counts[2,1,0,1], starts[0,2,3,3], stable scatter[-1,-1,0,2]. Compute span in long and reject above the positive caller budget before mutation. [MIN,MAX] span4294967296 rejects, avoiding overflow/unbounded allocation. Complexity O(n+range) time/space; output buffer is not constant workspace.

Radix transforms value XOR MIN to unsigned-order keys, then performs four stable low-to-high byte passes. [-1,0,1,MIN,MAX] first pass→[0,MIN,1,-1,MAX], middle bytes preserve those groupings, final high byte→[MIN,-1,0,1,MAX]. Stability of each pass preserves already-resolved lower bytes. Complexity O(4(n+256)), O(n+256) extra for32-bit values; arbitrary-length keys have different costs.

Bucket[.78,.17,.39,.26,.72],B5 goes into buckets0=[.17],1=[.39,.26],3=[.78,.72], sorting to[.17,.26,.39,.72,.78]. Finite0≤x<1 validates before writes, Java Double.compare handles−0.0 before+0.0, and endpoint1/NaN/infinity rejects. Expected O(n+B+n²/B) under independent uniform distribution, O(n²+B) worst with one descending bucket, O(n+B) extra. Caller count/budget still needs available memory.

Full [DistributionSorts.java](examples/DistributionSorts.java), independently compared with Arrays.sort. Non-comparison structure explains why these domain-specific bounds do not contradict a comparison-sort lower bound. Their associated-payload stability follows scatter/insertion rules; primitive duplicate equality alone cannot empirically demonstrate payload stability.

## 6. Original-index pair counting

Split original positions into left/right. Recursive counts handle internal pairs; sorted halves make eligible right values a monotone prefix for every increasing left value. Add right−middle then merge to preserve sortedness for callers. Clone input so original order remains available externally. Inversions use left>right; reverse uses(long)left>2L*right.

[2,4,1,3,5] has inversions(2,1),(4,1),(4,3)=3. [1,3,2,3,1] has two reverse pairs from the3s to final1. Already sorted[-4,-3] has one reverse pair but no inversion, because−4>−6. Therefore compute reverse cross count before deciding an ordinary-sorted boundary can skip the merge. [2,4,3,5,1] reverse count3; equality2>2*1 is false. Promoting before doubling protects MIN/MAX.

Full [OrderPairCounts.java](examples/OrderPairCounts.java), explicit dependency on SortingAlgorithms.merge. O(n log n) time/O(n) arrays/O(log n) stack; counts use long up to n(n−1)/2. [PartitionPairChecks.java](tests/PartitionPairChecks.java) directly checks every original pair and unchanged input. [Adapter493](leetcode-solutions/493/Solution.java) includes all helpers and checks long-to-int output narrowing.

## 7. Library contracts and selection

Sort[(2,0),(1,1),(2,2),(1,3)] by key-only comparingInt. Stable result[(1,1),(1,3),(2,0),(2,2)] retains original tie order. Adding thenComparingInt(originalOrder) defines new unequal keys rather than testing stability. Integer.compare safely orders MIN/MAX; subtraction can reverse them by overflow. Null requires explicit nullsFirst/Last. Primitive comparator overloads require an object/boxed representation or a different algorithm; int[] is not T[].

Arrays.asList(3,1,2) is fixed-size but replaceable, so Collections.sort works. List.of is immutable and throws. OpenJDK17 implementation observations: primitive path is a DualPivotQuicksort hybrid with depth-limited heap fallback; object defaults include stable adaptive TimSort, and Collections.sort delegates List.sort. API stable-object/list requirements persist even when implementation details change. [JavaSortLab.java](examples/JavaSortLab.java), [library/source references](../research/source-checks.json).

Choose insertion for tiny/nearly-sorted prefixes, stable library/merge for associated records, heap for strict O(1) workspace with worst bound, random3way for duplicate-heavy comparison sorting under expected-bound assumptions, counting for narrow ranges, radix for fixed-width ints, buckets for a justified normalized distribution. Include comparator cost, allocation, mutation and current order; no one algorithm wins every contract.

## 8. Restricted cyclic placement

Canonical [ArrayFamilies.cyclicSortPermutation](../01-arrays/examples/ArrayFamilies.java) maps1..n values to index value−1. [3,1,2]→[2,1,3]→[1,2,3]; every useful swap fixes a destination, giving O(n) time/O(1) workspace. Range validation precedes swaps. Duplicates are detected through same-value destinations during placement and may leave partial mutation: [2,3,2]→[3,2,2]→[2,2,3], then reject duplicate2. Out-of-range[2,0] rejects before changes; [1,1] rejects without a needed swap.

[Full cyclic lesson](../01-arrays/08-cyclic-and-permutation/README.md) also teaches related missing/duplicate contracts; this permutation sorter is not a general sorting API. Shared array checks now enumerate all permutations through6 for cyclic output, and separately verify range prevalidation and the allowed partial mutation fixture. Stronger “reject every invalid input unchanged” would need another validation policy. No membership table is used by this canonical method.

[Lessons](README.md) · [Exercises](EXERCISES.md) · [Adapters](leetcode-solutions/README.md)
