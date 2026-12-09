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

## Array contracts 1 — Counts and duplicates

`ArrayBasics.frequencies` increments a HashMap count for each visited value and returns an unmodifiable copy; `containsDuplicate` returns at the first failed HashSet insertion. For `[2,-1,2,0]`, counts are2→2,−1→1,0→1 and duplicate detection is true. Empty input produces an empty map/false. The test oracle counts each candidate by a direct full scan over bounded signed values, independently checking both map and offset-array outputs. A rescan for each distinct candidate has O(nd) work (quadratic when d grows with n), compared with expected O(n) map counting. Counter-array tests validate the full−5..5 domain; the production method supports any allocatable validated integer width.

## Array contracts 2 — Checked versus trusted missing0..n

`missingZeroToNChecked` validates range and uniqueness with a boolean array, then calls the constant-workspace XOR routine. `missingZeroToNTrusted` relies on caller-guaranteed distinctness; it checks range but intentionally does not allocate a uniqueness set. `[3,0,1]` returns2, empty returns0, and checked `[1,1]` is rejected. Generated tests remove one member of a full0..n range, shuffle the remainder and require both APIs to recover the removed member. Do not claim O(1) total space for the checked API.

## Array contracts 3 — Logical compaction

`moveZeros` writes nonzero values in input order, records the logical count and fills remaining slots with0. `compactNotEqual` retains every value except the requested one, returns the prefix length and leaves suffix unspecified. `[0,1,0,3,12]` becomes `[1,3,12,0,0]` for move-zero; remove-element callers inspect only the returned prefix. Since write≤read, writes cannot destroy unread positions. Both use Θ(n) time/O(1) working space; tests compare meaningful output against independent stream filtering and verify zero tails where required.

## Array contracts 4 — Stable sign interleaving

`alternateSignsStable` builds two input-order groups, treats zero as nonnegative, emits one of each while both exist, and appends the excess. The example `[3,-1,2,-5,-2,4]` gives `[3,-1,2,-5,4,-2]`; `[-1,-2,3]` gives `[3,-1,-2]`. The method returns a new array and uses O(n) buffer/output memory. Tests check sorted multisets, each group's preserved order and alternation over the first2·min(group sizes) positions. Full alternation is not promised when the group counts make it impossible under the chosen starting rule.

## Array contracts 5 — Count versus enumerate

For n0,1,2,3,4, nonempty subarray counts are0,1,3,6,10 and positional selection counts are1,2,4,8,16. `valuesAtMask([2,2],1)` and mask2 both return `[2]` but refer to different positions. The BigInteger count represents2^n without claiming that enumerating those outputs is efficient. The mask helper has an explicit62-position limit; the separate count does not use that fixed-width representation. Tests verify count formulas against nested range loops and selected values against index-bit membership.

## Reversal/rotation 1 — Two reversal contracts

`reverse` swaps symmetric positions and changes input; `reverseCopy` allocates an independent reversed result. Tests compare with direct mirrored indexing and then reverse again to require the original sequence. Empty/singleton and duplicate values are valid; no numeric comparisons or arithmetic on values are needed. Both use linear work, while only the in-place version has constant auxiliary workspace.

## Reversal/rotation 2 — Three approaches

`rotateRightRepeated` performs a normalized number of one-step shifts, making an O(nk) baseline. `rotateRightBuffered` places source i at its long-safe destination((long)i+shift)%n and copies back. `rotateRight` applies the proven three-reversal identity. The independent test reference computes destination positions directly and compares all three variants on500 generated arrays/offsets. Distance normalization handles negative values and avoids raw huge repeated work; empty arrays return before modulo.

## Reversal/rotation 3 — Safe inverse

Normalize shift first. For n>0 the inverse right offset is0 if shift0, otherwise n−shift. The core tests clone the rotated output, apply that inverse and compare with the original, including negative normalized shifts. Do not compute−distance as int when distance may be Integer.MIN_VALUE. Explicit extreme-offset tests on length5 expect `[4,5,1,2,3]` for the minimum int offset. Inverse construction uses a bounded normalized value, so no raw-negation overflow is needed.

## Partition/selection 1 — Stable and unstable boundaries

`ArrayBasics.partition` classifies with left/right swaps and returns a boundary. It preserves the multiset but not within-group order: negatives-first on `[3,-1,2,-5]` can give `[-5,-1,2,3]`. `partitionCopy` evaluates the pure predicate twice, first collecting matches and then failures in original order, giving `[-1,-5,3,2]` and boundary2. Tests compare the stable version with concatenated independent filters, the unstable sides with predicate truth, and both multisets with sorted originals. All-true/all-false boundaries may be n or0.

## Partition/selection 2 — Color classification

`sortColors` validates all values before mutation, then maintains zero/one/unknown/two regions. `sortColorsCounting` validates/counts into three counters, then rewrites colors by count. Both are Θ(n)/O(1) for a fixed three-label domain. Tests compare each with sorting on generated0/1/2 arrays and require invalid `[2,0,3,1]` to be rejected without mutation. All-twos termination depends on decreasing high, not on scan advancing every iteration.

## Partition/selection 3 — Rank oracles

For every rank of each small signed/duplicate array, tests compare deterministic middle-position quickselect and reproducible seeded quickselect with a fully sorted copy. The methods return the kth smallest value, mutate input, and do not promise to sort both sides. Three-way equality handles duplicate-heavy cases without repeatedly removing one duplicate at a time. The lesson's seed42 trace was obtained from the actual production method with temporary print instrumentation; no instrumented duplicate implementation is committed.

## Partition/selection 4 — Largest-rank adapter

For1-based kth-largest k, validate1≤k≤n, then select zero-based smallest rank n−k. `[7,2,5,2,9]`, k2 gives rank3 and value7. The isolated candidate215 adapter uses the seeded helper with a newly chosen seed; it retains quadratic worst-case behavior and only the random-pivot model supports the expected-linear statement. Invalid k is checked before subtraction. The color/rotation/membership/compaction adapters and their local interface programs are listed in the numbered submission directories; none has been claimed accepted online.
