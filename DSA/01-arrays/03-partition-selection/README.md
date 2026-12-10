# Predicate partition, Dutch National Flag and quickselect

## A — Partitioning is weaker than sorting

A partition groups values satisfying a relation into a region and leaves order inside regions unspecified. For a predicate partition, all matching values go before nonmatching ones. Dutch National Flag specializes to three known colors0,1,2. Quickselect repeatedly partitions around a chosen pivot value until a target rank lies in its equal band; it does not need the entire array sorted.

Use partitioning to organize a boundary cheaply when internal order is irrelevant. If relative order must survive, select a stable copied method or a more sophisticated stable algorithm; the ordinary swapping routines are unstable. Prerequisites are index intervals, comparator/predicate meaning, and mutation permission.

## B — Invariants and correctness

### Predicate partition

Maintain `[0,left)` satisfying the predicate, `(right,n)` failing it, and `[left,right]` unknown. If the current left value satisfies, advance left. Otherwise swap it with right and decrement right without advancing left: the incoming value is unclassified. Each iteration reduces the unknown region by one. On termination left is the boundary; all positions before it satisfy and all at/after it fail. Predicate must be pure, deterministic and defined for every input value. If it throws, mutations may already have occurred.

### Dutch National Flag

Maintain `[0,low)` zeros, `[low,scan)` ones, `[scan,high]` unknown and `(high,n)` twos. For0, swap low/scan and advance both; any displaced value from the ones region is safe to include as a one. For1, advance scan. For2, swap scan/high and decrement high, leaving scan for reclassification. Initial regions are empty except unknown. The unknown region decreases on each iteration, so the final concatenated regions are sorted0/1/2. The implementation first validates the entire domain, rejecting invalid values before mutation.

### Three-way quickselect

Partition active indices[left,right] into less-than-pivot, equal and greater regions using the same classify/recheck idea. At the end, let equal band be[less,greater]. If k<less, keep only the lower region; if k>greater, keep the upper; otherwise the kth smallest value equals the pivot. Discarded regions cannot contain the required global rank because every value on their side of the pivot has the corresponding rank bound. Induction retains the target within the active interval. Copy the pivot **value** before swaps; an element stored at the original pivot index can change during partitioning.

## C — Region and decision diagrams

```text
Predicate: [ true | unknown | false ]
             left->       <-right
DNF:       [ zeros | ones | unknown | twos ]
                    low-> scan->  <-high
Selection: [ <pivot | =pivot | >pivot ]
                     less..greater
```

```mermaid
flowchart TD
  a["Partition active interval"] --> b{"Where is rank k?"}
  b -->|before equal band| c["Keep lower interval"]
  b -->|inside equal band| d["Return pivot value"]
  b -->|after equal band| e["Keep upper interval"]
  c --> a
  e --> a
```

Partition boundary is not evidence that either side is internally sorted.

## D — Algorithms

Predicate: scan/swap/shrink until unknown empty; return boundary. Stable copy: scan matching values into a new array, record boundary, then scan nonmatching values; preserve each group's order. DNF: validate colors then classify four regions. Counting alternative: count each color then rewrite the array by counts.

Quickselect: validate zero-based rank; choose a pivot value; classify the active interval with less/scan/greater; keep the appropriate strict region or return in the equal band. Both implemented variants are iterative. The deterministic version picks the middle-position value. The reproducible randomized variant accepts a seed and draws a pivot index from each active interval.

## E — Complete Java

[ArrayBasics.java](../examples/ArrayBasics.java) provides `partition` and `partitionCopy`, returning an unstable boundary or a stable copied result/boundary respectively. [ArrayAlgorithms.java](../examples/ArrayAlgorithms.java) provides `sortColors`, `sortColorsCounting`, `quickselect` and `quickselectRandomized`. Returned selection values are original int values; rank is0..n−1. Inputs are mutated except the copied partition.

[Core checks](../../tests/CorePatternsChecks.java) compare all selection ranks with sorted copies, including fixed-seed randomized paths, duplicate values and negative values. They test color methods against sorting and invalid-input nonmutation. [Array basics checks](../tests/ArrayBasicsChecks.java) validate partition sides, stable order and preserved multisets. Run the root verifier on Java17.

## F — Two dry runs per major method

### Predicate normal: negatives first

Input `[3,-1,2,-5]`, predicate value<0:

| left/right | Current action | Array after | Updated bounds |
|---|---|---|---|
| 0/3 | 3 fails, swap with−5 | [-5,-1,2,3] | 0/2 |
| 0/2 | −5 matches | unchanged | 1/2 |
| 1/2 | −1 matches | unchanged | 2/2 |
| 2/2 | 2 fails, self-swap | unchanged | 2/1 |

Boundary2; negative order is now−5,−1, showing instability. Stable copy returns−1,−5,3,2 with the same boundary.

### Predicate boundary

All-matching `[-2,-1]` advances left to2 without swaps, returning2. All-failing `[1,2]` repeatedly shrinks right and returns0. Empty input returns0. A boundary can legally equal array length; it is not necessarily a valid element index.

### DNF normal: `[2,0,1,2,1,0]`

| low,scan,high before | Classified value | Array after | New state |
|---|---:|---|---|
| 0,0,5 | 2 | [0,0,1,2,1,2] | 0,0,4 |
| 0,0,4 | 0 | unchanged | 1,1,4 |
| 1,1,4 | 0 | unchanged | 2,2,4 |
| 2,2,4 | 1 | unchanged | 2,3,4 |
| 2,3,4 | 2 | [0,0,1,1,2,2] | 2,3,3 |
| 2,3,3 | 1 | unchanged | 2,4,3 |

### DNF tricky: only twos/invalid domain

For `[2,2]`, scan stays0 while high moves1→0→−1; termination still occurs because unknown length decreases. For `[2,0,3,1]`, the preliminary validation rejects3 and leaves the entire input unchanged. Empty input validates/scans nothing and returns normally.

### Deterministic selection normal

Input `[7,2,5,2,9]`, k2. Middle-position pivot is5. The first two greater-than swaps transform the start to`[9,2,5,2,7]`, then`[2,2,5,9,7]`. Two smaller values advance less/scan; equal5 closes band[2,2]. k lies there, return5. The suffix9,7 remains unsorted, which is acceptable for selection.

### Randomized selection and all-equal boundary

The exact seed42 path on the same input was generated from an instrumented copy of the production method:

| Active interval | Pivot | Equal band | Array after partition | Decision for k2 |
|---|---:|---|---|---|
| 0..4 | 7 | 3..3 | [2,5,2,7,9] | Keep0..2 |
| 0..2 | 2 | 0..1 | [2,2,5,7,9] | Keep2..2 |
| 2..2 | 5 | 2..2 | unchanged | Return5 |

For `[4,4,4]`, every value goes into one equal band[0,2], so any valid k returns4 after one partition. Invalid k, including rank0 in an empty array, is rejected before mutation. A kth-largest request with1-based k maps to zero-based smallest rank n−k after validating1≤k≤n.

## G — Multiple approaches

A stable buffer makes predicate partition O(n) time/O(n) space; unstable in-place scanning gives O(n)/O(1). They solve different ordering contracts. Color counting/rewrite and DNF both achieve O(n)/O(1) for a fixed three-value domain; DNF avoids a separate rewrite pass but adds swap/classification reasoning. Neither automatically handles arbitrary distinct values as a general sort.

For kth selection, sorting is O(n log n), retaining a heap of k candidates is O(n log k) with O(k) memory, and partition selection has linear expected work under random pivots but quadratic worst case. Deterministic middle-position pivots do not provide a worst-case linear guarantee. Median-of-medians is a separate deterministic selection technique; it is not implemented or implicitly claimed by this routine.

## H — Complexity derivation

Predicate and DNF each reduce unknown length once per iteration, so Θ(n) work, even though a pointer may stay fixed after a swap. DNF includes a preliminary Θ(n) domain check; counting also counts then writes Θ(n). In-place auxiliary memory is O(1); stable copy returns O(n) storage.

A selection pass costs Θ(m) on active size m. Worst-case one-sided reductions give n+(n−1)+…=Θ(n²). Under uniform independent random pivots, a pivot in the middle half has constant probability and leaves at most3n/4 candidates; a constant expected number of passes per geometric reduction gives n+3n/4+(3n/4)²+…=O(n) expected work. A fixed seed is reproducible and can still realize an unlucky/adversarial path; no per-run guarantee is made. Valid selection must inspect the first active array, so best-case full-array work is Θ(n). The iterative versions retain O(1) scalar/Random state, no recursion stack. Clones used by tests are outside production workspace.

## I — Recognition

A classification boundary suggests partitioning. Exactly three small labels suggest DNF/counting. A single rank/extremum threshold rather than full order suggests selection. If sorted output is required, quickselect alone is insufficient. If stability or strict worst-case latency is required, choose an approach whose contract/bound matches it rather than calling any efficient method “optimal.”

## J — Common mistakes

Advancing scan after swapping an unknown rightmost value skips classification. Re-reading a pivot from a moving array index changes the comparison relation mid-pass. Using k directly for kth-largest confuses rank conventions. Testing against a fully sorted array by exact array equality is wrong for partition selection; compare the returned rank value and multiset/properties. Randomized expected time is an expectation over pivot choices, not a guarantee for a fixed seed. A side-effecting predicate invalidates the partition invariant.

## K — Direct practice candidates

All official metadata/access is unverified; reported titles/difficulty come from the pinned secondary catalog. Related rows identify adaptations rather than claiming one unchanged method solves every problem.

| Candidate official link | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [75. Sort Colors](https://leetcode.com/problems/sort-colors/) | Medium | Fixed three-color classification | Must Do | 35 min | Not Started |
| [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | Medium | Largest rank converted to smallest rank | Must Do | 35 min | Not Started |
| [973. K Closest Points to Origin](https://leetcode.com/problems/k-closest-points-to-origin/) | Medium | Distance-key selection adaptation required | Must Do | 35 min | Not Started |
| [347. Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/) | Medium | Frequency-key selection adaptation required | Must Do | 35 min | Not Started |

[Attributed candidate data](../../problems.json) and [self-contained local adapters](../leetcode-solutions/README.md) record available examples. No online acceptance is claimed.
## L — Worked representative problems

Candidate75's local task sorts the six colors traced in F into0,0,1,1,2,2. Its four-region invariant proves correctness and handles duplicate labels. Candidate215's local task asks for a kth-largest value; on[7,2,5,2,9], kLargest2 corresponds to rank3 and answer7, while the median-style rank2 trace returns5. A judge adapter validates the1-based k and converts it. Both standalone algorithms expose mutation; no online accepted-submission claim is made.

## M — Exercises

1. Implement unstable and stable predicate partitions and verify side conditions, multisets and each group's order; include all-true/all-false inputs.
2. Implement counting/rewrite and DNF color methods; test all twos and invalid-domain nonmutation.
3. Compare deterministic/randomized quickselect with sorting for every rank on small duplicate/signed arrays.
4. Adapt the rank convention to kth-largest with explicit k validation; explain why the output array may remain unsorted.

Separate implementation answers and oracle reasoning are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why recheck scan after a right swap?** The replacement was unknown. **Why a three-way equal band?** Duplicate-heavy inputs can finish in one pass instead of repeatedly rediscovering equal values. **Does randomized mean worst-case linear?** No. **Follow-up:** select records by a long-safe distance/frequency key and specify ties, or investigate deterministic median-of-medians.

## O — Revision

State regions, decrease unknown length, freeze pivot value, convert ranks and distinguish expected/worst bounds. Five checks: prove a safe swap, trace all-twos termination, show unstable order, follow seed42 selection, and explain why selection is not sorting.

References: [Princeton Quick.select source](https://github.com/kevin-wayne/algs4/blob/7bb62c32f03fec900f0cc796a548ab992feffe4e/src/main/java/edu/princeton/cs/algs4/Quick.java) and [CP-Algorithms order-statistic source](https://github.com/cp-algorithms/cp-algorithms/blob/9392ad98aabadd2bc2feab65b91881918dfe560e/src/sequences/k-th.md) were retrieved/read on 2026-12-09. They corroborate rank-guided interval shrinkage and randomization qualifications. The sources use different partition/index conventions; this handbook uses original three-way primitive-int code and explicit zero-based ranks. With duplicates, selecting k smallest may need some pivot-equal values, not merely all strictly smaller values. [Research receipts](../../REFERENCES.md).

[Previous: reversal/rotation](../02-reversal-rotation/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: voting](../04-voting/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../02-reversal-rotation/README.md) · [Next lesson](../04-voting/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
