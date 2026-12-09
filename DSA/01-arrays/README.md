# Chapter 01 — Arrays

An array stores a fixed number of same-typed values in indexed contiguous slots. Random access is O(1); inserting in the middle generally shifts Θ(n) items. Java arrays have fixed length; `ArrayList` adds resizing and amortized append. A subarray is contiguous, a subsequence preserves order with gaps allowed, and a subset ignores order.

## Core invariants and patterns

### In-place reversal and rotation

Reversal swaps symmetric positions while maintaining that the already-processed prefix and suffix match their final reversed positions. A right rotation by k uses three reversals: reverse all, reverse the first k, then reverse the remainder. Normalize k with `Math.floorMod(k,n)` so negative rotations and large k behave consistently; handle n=0 before modulo.

For `[1,2,3,4,5]`, rotate right by 2:

```text
[1 2 3 4 5] -> [5 4 3 2 1] -> [4 5 | 3 2 1] -> [4 5 | 1 2 3]
```

Each index participates in a constant number of swaps: O(n) time, O(1) auxiliary space.

### Kadane's maximum subarray

Let `bestEndingAtI` be the maximum sum of a nonempty subarray ending at i. Either extend the previous subarray or begin at i:

`bestEndingAtI = max(a[i], bestEndingAtI + a[i])`.

The global maximum is the max of these states. Initializing to zero is wrong for all-negative input; seed from the first value. The implementation uses `long` for sums.

| i | a[i] | extend | restart | best ending here | global best |
|---:|---:|---:|---:|---:|---:|
| 0 | -2 | — | -2 | -2 | -2 |
| 1 | 3 | 1 | 3 | 3 | 3 |
| 2 | -1 | 2 | -1 | 2 | 3 |
| 3 | 4 | 6 | 4 | 6 | 6 |

This is O(n) time and O(1) auxiliary space. Proof: every nonempty subarray ending at i either starts at i or extends one ending at i−1; the recurrence considers both exhaustive cases.

### Dutch National Flag partition

Maintain `[0,low)` as zeros, `[low,scan)` as ones, `(high,n)` as twos, and leave `[scan,high]` unknown. On 0, swap with `low` and advance both; on 1, advance scan; on 2, swap with high and decrement high **without** advancing scan because the incoming item has not yet been classified. Runs in O(n), O(1) space.

## Other major array algorithms

The runnable [ArrayAlgorithms.java](examples/ArrayAlgorithms.java) includes reversal, normalized rotation, Kadane, three-way color partition, product-except-self without division, and three-way quickselect. It throws on invalid k, invalid color values, empty Kadane input and long product overflow. The current test run is recorded in the validation report when executed.

Additional required lessons to expand include majority voting, generalized voting, cyclic sort, merge/insert/intersect intervals, next permutation, trapping rain water, maximum product subarray, matrix traversal/rotation/search, multidimensional prefix sums, array rearrangement, and proof/limitations for each approach. Do not infer their implementation from a topic name.

## Quickselect dry run

For `[7,2,5,2,9]`, k=2 (third smallest), pivot 7 partitions into `<7: [2,5,2]`, `=7`, `>7:[9]`; k lies left. Next pivot (middle index) partitions the remaining region; the equal band containing k fixes the answer at 5. Three-way partition handles duplicates without repeated one-at-a-time pivot progress. Expected time is O(n), worst O(n²) with poor pivots; this implementation uses a deterministic middle-position pivot, so no worst-case linear guarantee. Auxiliary space is O(1).

## Practice criteria

For every array problem, explicitly decide whether mutation is allowed, whether duplicates matter, whether empty input is valid, whether arithmetic can overflow, whether stable order is required, and whether the output indexes refer to original or sorted order. Compare a simple O(n²) oracle against optimized methods on small generated arrays.

- [Problem ledger](PROBLEMS.md) · [worked solutions](SOLUTIONS.md) · [cheat sheet](CHEAT_SHEET.md) · [revision](REVISION.md)

## Detailed array-family lessons

- [Boyer–Moore and generalized threshold voting](02-voting/README.md)
- [Maximum-sum and maximum-product endpoint states](03-subarray-extrema/README.md)
- [Closed-interval merge, insert and intersection](04-intervals/README.md)

[ArrayFamilies.java](examples/ArrayFamilies.java) adds voting, cyclic placement, next permutation, product extrema, interval operations, trapping water, matrix traversal/rotation/search and two-dimensional prefixes. Not all of these methods have their full dedicated lesson yet; the coverage ledger keeps code-only families open. [Generated family checks](tests/ArrayFamiliesChecks.java) cover their local behavior.

- [Product exclusion, zero/overflow handling and water-boundary methods](05-products-and-water/README.md)

- [Cyclic placement, missing positives and next permutation](06-cyclic-and-permutation/README.md)

- [Matrix traversal, rotation, search contracts and 2D prefix sums](07-matrices/README.md)
