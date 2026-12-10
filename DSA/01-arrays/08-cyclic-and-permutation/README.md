# Cyclic placement and next permutation

## A — Two uses of array positions

Cyclic placement exploits a value-to-index mapping: value v in1..n belongs at index v−1. For a genuine permutation this sorts values by repeatedly sending each to its home. For missing-positive tasks, ignore out-of-range values and stop on duplicates, then inspect which home slots are unfilled. No general comparison sort is needed because the valid rank range is already known.

Next permutation asks for the smallest lexicographically larger arrangement of the same multiset. It changes the rightmost position that can be increased, uses the smallest possible increase, then minimizes the remaining suffix. It is about order among arrangements, not sorting an arbitrary set by sending values to indexed homes.

Prerequisites are in-place swaps, lexicographic comparison and loop invariants. All methods below require non-null arrays. Integer values can be negative in next permutation; only relative order matters.

## B — Correctness and termination

### Cyclic sorting of a permutation

If values are a permutation of1..n and values[i] is not i+1, swap it with values[values[i]−1]. The destination becomes correct. A correct home slot is never displaced by a different value because only that slot's own value targets it. Each successful swap fixes at least one new home; there are at most n homes, so the nested while loops perform O(n) total swaps. The implementation checks the range before mutation and detects a duplicate when the destination already contains the same value. Duplicate rejection can occur after earlier swaps; invalid-input rejection is not a transactional undo guarantee.

### Smallest missing positive

The answer lies in1..n+1: n elements cannot contain all n+1 distinct candidates. For each position, move an in-range value to its home only when that home does not already hold it. This final condition is essential for duplicate termination. Out-of-range/negative/zero values need no home. At completion every positive value present in1..n has its home filled; the first index i with values[i]≠i+1 therefore identifies the smallest missing positive i+1. If all homes match, return n+1. The same arrangement can report every unfilled home for the all-missing variant.

### Next permutation

Find the longest nonincreasing suffix. That suffix is already the greatest arrangement of its values, so a larger arrangement must increase a position before it. Choose the rightmost pivot immediately preceding the suffix; it is the rightmost position that can increase, preserving the longest possible prefix. Swap it with the rightmost value strictly greater than it in the nonincreasing suffix: that is the smallest possible successor. The remaining suffix stays nonincreasing, so reversing it makes it ascending and therefore minimal. This proves both “larger” and “no smaller larger arrangement.” If no pivot exists, the entire array is greatest and reversing yields the first arrangement, returning false.

## C — State sketches

```text
Cyclic homes: value 1 -> index0; value2 -> index1; value3 -> index2
[3,1,2] -> [2,1,3] -> [1,2,3]

Next permutation:
[1 | 3,2]  pivot1, maximal suffix[3,2]
[2 | 3,1]  swap with smallest larger value2
[2 | 1,3]  minimize suffix by reversal
```

The cyclic destination is a numeric home index; the permutation pivot is chosen by lexicographic order. They should not be conflated.

## D — Algorithms

`cyclicSortPermutation`: validate1..n; at each i, while its value differs from i+1, detect duplicate-at-home or swap to home. `firstMissingPositive`: guard positive/in-range/not-already-home before swapping; scan first mismatch. `missingInRange`: use the same placement then collect every mismatched index+1.

`nextPermutation`: scan pivot from n−2 leftward while a[pivot]≥a[pivot+1]; if a pivot exists, scan successor from the end until strictly greater, swap; reverse suffix after pivot; return whether a pivot existed. `allDistinctPermutations`: sort a cloned input, emit a cloned arrangement, repeatedly advance until wrap; factorial output must fit the caller's budget.

## E — Complete Java

[ArrayFamilies.java](../examples/ArrayFamilies.java) implements all five methods. Cyclic placement and nextPermutation mutate input; the enumeration method preserves input by cloning and produces independent result arrays. `nextPermutation` returns false on wrap, including empty/singleton arrays. Smallest missing positive of an empty array is1; all missing in1..0 is an empty list.

[ArrayFamiliesChecks.java](../tests/ArrayFamiliesChecks.java) compares missing results with full membership maps, sorts generated valid permutations cyclically, and compares next permutations against independently enumerated/sorted arrangements through six distinct elements. Duplicate permutations are checked explicitly. Run the root verification script with Java17.

## F — Two dry runs per major pattern

### Cyclic permutation normal: `[3,1,2]`

| i | Current value/home | Action | Array after |
|---:|---|---|---|
| 0 | value3→index2 | Swap0,2 | [2,1,3] |
| 0 | value2→index1 | Swap0,1 | [1,2,3] |
| 0..2 | Every value at home | Advance | [1,2,3] |

### Cyclic invalid/duplicate behavior

For `[3,3,1]`, the initial range check passes. At i0 swap value3 with index2→`[1,3,3]`. At i1, value3 targets index2, which already holds3; reject a duplicate. The input may now be partially changed. For a valid empty permutation, no swap occurs and the empty array remains valid.

### Missing positive normal: `[3,4,-1,1]`

| i | Action | Array after |
|---:|---|---|
| 0 | Send3 to index2 | [-1,4,3,1] |
| 0 | −1 has no home | Advance |
| 1 | Send4 to index3 | [-1,1,3,4] |
| 1 | Send1 to index0 | [1,-1,3,4] |
| 1..3 | Ignore−1;3 and4 already home | [1,-1,3,4] |

First mismatch is index1, so return2.

### Missing positive duplicate boundary

For `[1,1]`, both attempts to place1 see index0 already contains1, so neither swaps indefinitely. Scan index0 correct, index1 wrong→answer2. For `[MIN,MAX]`, both values are outside1..2 and are ignored; answer1. For the all-missing variant on `[1,1]`, output `[2]`.

### Next permutation normal: `[1,3,2]`

Pivot scan passes3≥2 and stops at1<3, so pivot index0. Successor scan selects rightmost2>1. Swap→`[2,3,1]`; reverse suffix→`[2,1,3]`; return true. No arrangement between the old and new one can preserve a longer prefix or use a smaller valid increase.

### Next permutation duplicate wrap

`[1,1,2]→[1,2,1]` true, then `[1,2,1]→[2,1,1]` true, then `[2,1,1]→[1,1,2]` false. Equal values must not qualify as a strictly greater successor. Enumeration from a sorted clone emits exactly the three distinct arrangements. Empty input has one mathematical arrangement, so enumeration returns `[[]]`, while advancing that arrangement returns false.

## G — Baselines and improvements

A HashSet can find the smallest missing positive in expected O(n) time with O(n) storage. Sorting can find it in O(n log n) time, with mutation/sort-memory tradeoffs. Cyclic placement reaches O(n) time/O(1) scalar workspace by using input slots as presence information. It relies on the bounded home mapping; general integers cannot be cyclically sorted this way without a valid rank transformation.

A next-permutation baseline enumerates all distinct arrangements, sorts lexicographically and chooses the next; this is factorial work/storage for distinct elements. The pivot/suffix proof reduces one advance to a linear worst-case scan. Enumeration still necessarily has output-size cost; repeatedly using a fast successor does not make listing all permutations polynomial.

## H — Complexity

Permutation sorting and missing placement validate/scan n items and perform at most O(n) successful home swaps, hence Θ(n) total time/O(1) scalar workspace. `missingInRange` adds O(m) output for m missing values. Invalid duplicate input may terminate earlier, but valid-array bounds include every scan.

One nextPermutation has O(n) worst-case time and O(1) extra space; the best case can be O(1) when the last two values form the needed ascent and suffix size is one. No distribution-based average is asserted. Enumerating P distinct arrangements with cloned outputs costs O(n log n+Pn) time and O(Pn) result storage plus O(n) current copy. For duplicates, P=n!/product(frequency!), and empty/singleton P=1. No production method recurses; the bounded independent test oracle does.

## I — Recognition

Values in a known index-sized range plus missing/duplicate questions suggest using slots as homes. Check mutation permission first. Lexicographic successor of a fixed multiset suggests the longest nonincreasing suffix. “Kth permutation” may call for factorial counting/unranking rather than advancing k times; these are different complexity requirements.

## J — Mistakes

Removing the duplicate-home guard loops forever on `[1,1]`. Compute the destination only after checking positive/in-range, or MIN/negative values produce invalid indices. Advancing i immediately after one swap leaves the incoming value unprocessed. For next permutation, choose a strictly larger successor, reverse the entire suffix, and handle missing pivot by wrapping. Reusing one mutable array object for every emitted arrangement corrupts the entire enumeration result; clone each output.

## K — Practice candidates

| Candidate official link | Reported difficulty* | Pattern | Priority | Time | Status |
|---|---|---|---|---|---|
| [41. First Missing Positive](https://leetcode.com/problems/first-missing-positive/) | Hard | Guarded home placement | Recommended | 45 min | Not Started |
| [31. Next Permutation](https://leetcode.com/problems/next-permutation/) | Medium | Pivot and minimal suffix | Must Do | 35 min | Not Started |
| [448. Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/) | Easy | All unfilled homes | Recommended | 25 min | Not Started |

*Current official metadata/access is unverified; the central catalog records secondary-source candidates. The local exercises below provide explicit contracts independently of live judge constraints.

## L — Worked representative tasks

Candidate41 asks for the smallest missing positive; the local signed-array task `[3,4,-1,1]` returns2 through the exact home-placement trace in F. The O(n) swap accounting plus first-unfilled-home proof establish correctness and cost. Empty input returns1 under this standalone extension contract; check current official bounds before submitting.

Candidate31 asks for the next lexicographic arrangement in place. The local task `[1,3,2]` becomes `[2,1,3]`; an extra boolean tells whether the operation advanced or wrapped. A conventional judge method may return void, so its adapter discards that boolean while preserving mutation. Duplicate and greatest-order cases are explicitly traced above.

## M — Exercises

1. Implement full1..n permutation sorting and the all-missing-home variant. Test a valid scrambled permutation, a duplicate causing rejection, and `[1,1]` giving missing `[2]`.
2. Enumerate unique arrangements starting from a sorted clone; test `[1,1,2]` gives three arrays and empty input gives one empty arrangement. Explain factorial output cost and verify entries do not share the same mutable array.

Separate executable answers and oracle explanations are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why can a nested loop be linear?** Successful swaps permanently fill homes; total swaps are bounded, not n per outer iteration. **Why verify range first?** The value becomes an index. **Why the rightmost ascent?** Any later suffix is already maximal, so changing an earlier prefix would be unnecessarily large. **Follow-up:** adapt to kth lexicographic arrangement or a read-only input; state new resource tradeoffs.

## O — Revision

Remember home=value−1, range and duplicate guards, first mismatch, rightmost ascent and smallest greater successor. Five checks: prove swap termination, trace duplicate handling, derive n+1 answer bound, prove successor minimality, and distinguish a single advance from factorial enumeration.

References: [Princeton Algorithms resources](https://algs4.cs.princeton.edu/) are a further research target, not a claim of current direct-page retrieval. [Research status](../../REFERENCES.md). All Java implementations and explanations here are original.

[Previous: products/water](../07-products-and-water/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: array practice](../PROBLEMS.md) · [Practice](../PROBLEMS.md)

[Self-contained judge adapters](../leetcode-solutions/README.md) cover candidates31,41 and448, with local interface checks.

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../07-products-and-water/README.md) · [Next lesson](../09-matrices/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
