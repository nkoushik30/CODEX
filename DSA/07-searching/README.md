# Chapter 07 — Searching

## Binary search as a boundary proof

Searching a sorted array is not merely halving indices: maintain a precise interval invariant. For a lower bound, use half-open `[lo,hi)`. At every step, indices before `lo` are known `< target`; indices at/after `hi` are known `>= target`. Choosing `mid=lo+(hi-lo)/2`, then moving `lo=mid+1` if `a[mid]<target` or `hi=mid` otherwise, strictly shrinks the interval. Termination `lo==hi` identifies the first not-less element. Upper bound changes `<` to `<=`.

Dry run: `[1,2,2,2,5]`, target 2. Lower-bound states `(lo,hi)`: `(0,5)`→`(0,2)`→`(1,2)`→`(1,1)`, answer 1. Upper bound ends at 4. Both take O(log n) time and O(1) extra space. Empty input returns boundary 0.

## Binary search on answer

A capacity feasibility function is monotone: if capacity C can ship the sequence within D days, every capacity greater than C can too. Search the smallest feasible C between maximum package weight and total weight. The feasibility scan greedily fills each day until the next package would exceed capacity; because order is fixed and weights positive, this uses the minimum number of contiguous day-loads for that capacity. The included `minCapacity` uses `long` boundaries and rejects nonpositive weights/days.

## Sorting example

The chapter's [SearchAlgorithms.java](examples/SearchAlgorithms.java) also includes stable merge sort. It copies sorted halves into a reusable auxiliary array and merges in linear time per recursion level: O(n log n) time, O(n) auxiliary storage, O(log n) call stack. `Arrays.sort` and `Collections.sort` should generally be preferred in application code; learn the algorithm for reasoning and constraints, not to replace optimized library routines without evidence.

The coverage matrix separately lists iterative/recursive search, rotated arrays, matrices, exponential/ternary search, comparison and non-comparison sorts, partition variants, inversion/reverse-pair counting and Java sort APIs. Each needs its own invariant and tests before marked complete.
