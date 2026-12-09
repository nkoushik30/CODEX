# Array exercise solutions

Attempt the tasks in the detailed lessons before using these answers. Original Java source is in [ArrayAlgorithms.java](examples/ArrayAlgorithms.java) and [ArrayFamilies.java](examples/ArrayFamilies.java); independent small-input oracles are in [ArrayFamiliesChecks.java](tests/ArrayFamiliesChecks.java) and [core checks](../tests/CorePatternsChecks.java).

## Voting 1 — Strict majority

`majority` cancels unlike pairs using a candidate/balance, then counts the survivor. `[1,2,3]` must return no value; `[2,2,1]` returns2. OptionalInt distinguishes absence from valid negative/zero values. Cancellation proves no true majority is lost, and the second pass proves a returned candidate meets count>n/2. O(n) time/O(1) workspace.

## Voting 2 — General threshold

`frequentOverNByK` keeps at most k−1 candidates, decrements all on a full-map unseen value, then verifies survivors and sorts answers. The tests build an independent full frequency map and filter counts>n/k for k2..12. Empty input gives[]; k>n returns every distinct value; k<2 is rejected. Exact case `[1,2,3,1,2,1]`,k3 returns[1], not[1,2]. Counter values before verification are residual bookkeeping, not real frequencies.

## Subarray extrema 1 — Independent enumeration

For each left boundary, initialize sum0/product1 and extend right one position at a time, updating the best nonempty value. Compare with the endpoint scans. This oracle costs O(n²) time, O(1) working storage, and tests products only on small bounded values that stay within long. Sum tests include all-negative arrays and two Integer.MAX_VALUE values; product tests include signs and zero resets.

## Subarray extrema 2 — Boundaries with tie handling

`ArrayFamilies.maxSumSegment` retains an endpoint start as well as its sum. If restarting at i ties extending, restart because a singleton is shorter. When an endpoint sum improves or ties the global best, compare length then start. The returned Segment uses half-open [start,endExclusive). It rejects empty input; `[0,0,0]` returns [0,1) with sum0, `[0,1]` returns [1,2) with sum1, and `[-3,-1,-1]` returns [1,2) with sum−1. The family tests enumerate all subarrays independently and apply the same output contract; they check both optimal sum and tie-breaking. Time Θ(n), O(1) auxiliary space.

## Intervals 1 — Preserved ownership

`mergeIntervals` validates/clones then sorts, extends a tail end by maximum and leaves input untouched. `insertInterval` validates normalized coverage, copies a strict-before prefix, merges overlaps with the inserted range, then copies the suffix. `intersectIntervals` emits max-start/min-end overlaps and advances the smaller ending interval. Each result contains new endpoint arrays; closed touching ranges merge, and a closed one-point intersection is retained.

## Intervals 2 — Half-step oracle

For integer endpoints in a small range, evaluate membership at scaled coordinates x where actual coordinate=x/2. Test whether any interval satisfies2·start≤x≤2·end, and compare this boolean coverage against merged output. For intersection, expected membership is originalA(x)&&originalB(x). Testing x5 (actual2.5) distinguishes `[1,2]∪[3,4]` from an incorrect merged `[1,4]`, even though integer-only points would not. This bounded oracle uses small coordinates; multiplying arbitrary int endpoints by2 would need long promotion. The test code limits endpoints to−5..5.

## Product-except-self numeric correction

The original prefix/suffix implementation computed a full product not needed by any output; that could overflow even if every requested product fit long. It now handles zero multiplicity first and represents nonzero prefix/suffix **magnitudes as negative longs**, which can hold magnitude2^63. Output signs come from total negative parity excluding the current value. A negative magnitude2^63 is legal for a negative output; converting it to positive correctly throws.

Two zeros make every output zero without multiplying unrelated huge values. One zero requires only the nonzero product at that position; it uses negative magnitude and explicit sign. With no zeros, each stored result slot first holds a negative prefix magnitude, then is combined with a negative suffix magnitude and converted to its final sign. No full n-factor product is computed. This preserves O(n) time/O(1) scalar workspace beyond the result under fixed-width checked arithmetic.

Regression examples include three Integer.MAX_VALUE entries (each requested two-factor output fits even though the full product does not), two zeros after huge factors (all outputs zero), a single zero (empty product1), and signed-magnitude cases where a legal output is Long.MIN_VALUE. Every required nonzero output must fit long; unsupported magnitudes throw rather than wrap. Full dedicated instructional material for this extended numeric implementation remains a separate lesson task.

## Products/water 1 — Independent exact product oracle

`ProductExceptSelfChecks` forms each output by multiplying all other input values with BigInteger. It determines whether every required output lies within signed-long range, then requires the production method either to return exactly those longs or to throw only when a required result is out of range. Inputs draw from zero,±1,±2,Integer.MIN_VALUE/MAX_VALUE; the dedicated cases include a legal negative2^63 output and an illegal positive2^63 output. This oracle tests the numeric contract independently from the prefix/suffix implementation.

## Products/water 2 — Three water approaches

The brute oracle scans left/right maxima for each bar, O(n²). `trappedWaterPrefix` stores both max arrays, O(n) time/O(n) extra space. `trappedWater` compares known leftMax/rightMax, finalizing the smaller side, O(n) time/O(1) workspace. For `[3,0,2,0,4]`, all yield7; monotone arrays yield0; `[MAX,0,0,MAX]` yields4294967294. The family tests compare both production variants with the independent scans on500 generated arrays. Negative heights are rejected rather than assigning a physically undefined below-ground interpretation.

## Submission wrappers

[The numbered wrapper directories](leetcode-solutions/README.md) contain self-contained Solution classes for candidates42,53,56,57,152,169,229,238,986. Each directory has its own local interface check; they must be compiled independently. Computational helpers are copied from the shared original code so the submission does not depend on repository-only classes. The root data index links available solution paths. No online acceptance is claimed.

## Cyclic/permutation 1 — Homes, duplicates and missing members

`cyclicSortPermutation` validates every value is in1..n, then swaps each value to its home until the current index is correct. A destination already holding the same value proves a duplicate; rejection may follow earlier mutations. Valid `[3,1,2]` becomes `[1,2,3]`; `[3,3,1]` is rejected after becoming `[1,3,3]`. The missing-home variant permits arbitrary integers and duplicates, ignores values outside1..n and avoids swapping a value into an identical home. `missingInRange([1,1])` returns `[2]`; `firstMissingPositive` returns the first such home or n+1. The family tests compare all missing members against an independent full membership map on generated signed arrays.

## Cyclic/permutation 2 — Unique enumeration

`allDistinctPermutations` clones/sorts the input, emits a clone of the first arrangement, then calls nextPermutation until it wraps. The lexicographic successor proof ensures all distinct arrangements appear exactly once before returning to the first. `[1,1,2]` yields `[1,1,2]`, `[1,2,1]`, `[2,1,1]`; empty input yields one empty arrangement. Returned arrays are independent snapshots, though callers may still mutate each array; the outer list is immutable. P arrangements require O(Pn) output, so bound n according to the memory/time budget. The tests compare individual successor operations against a separate recursive enumeration/sorted-set oracle through six distinct values and check duplicate enumeration explicitly.

## Matrices 1 — Spiral comparison

`spiral` peels guarded boundaries, while `spiralOracle` in the family tests keeps visited cells and changes a direction vector when blocked. Both yield `[1,2,3,6,9,8,7,4,5]` on the3×3 example and never repeat a one-row/column cell. The independent mechanisms help detect boundary mistakes. `spiralCoordinates(rows,cols)` now emits Cell(row,column) records through the same primitive-coordinate visitor used by value traversal. This shares boundary logic without constructing an extra full matrix; duplicate values do not need to be mapped back to positions. Tests check unique/in-bounds coordinates and their exact value order against the visited-grid oracle.

## Matrices 2 — Rotation coordinates

`rotateClockwiseCopy` allocates cols×rows and sets result[c][rows−1−r]=input[r][c], preserving input. For `[[1,2,3],[4,5,6]]` it returns `[[4,1],[5,2],[6,3]]`. `rotateClockwise` validates square shape, transposes and reverses rows in place. Generated tests check the coordinate formula directly, including empty/singleton shapes. A rectangular source cannot use the square in-place method under the same Java row-array layout contract.

## Matrices 3 — Search preconditions

`searchRowsAndColumns` discards rows/columns from top-right. The oracle scans every cell in independently generated monotone grids (new value=max(up,left)+nonnegative increment), including duplicates. `searchRowMajor` is tested on a separate globally ordered construction. The matrix `[[1,4],[2,5]]` is a counterexample to treating the weaker sortedness as a global flattened order; the algorithms are not interchangeable.

## Matrices 4 — Prefix queries

`prefix2D` adds the current row prefix to the already-computed area above; `rectangleSum` applies inclusion-exclusion over padded half-open corners. The tests enumerate every valid rectangle on100 small signed matrices and compare with nested-loop direct summation. Empty rectangles give0 and negative cells are retained. The table is a snapshot: changing the original matrix does not update it. Rebuild for rare updates or select a dynamic range-query structure when updates are frequent.
