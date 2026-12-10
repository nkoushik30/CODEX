# Array contracts: representation, counting and rearrangement

## A — What an array promises

An array gives fixed-length indexed slots. In Java, `int[]` stores primitive int elements, while an object array stores references. An index identifies a position, not a value; equal values may occur at different positions. Bounds are0..length−1, and an array's physical length does not change when a logical deletion compacts a prefix.

A dynamic array owns a backing array and a separate logical size; when full it allocates a larger backing array and copies elements. The [foundations implementation](../../00-foundations/examples/FoundationsLab.java) exposes both size/capacity and copied-element counts. Geometric growth gives amortized constant append, but an individual resize is linear. This teaching container doubles its capacity; that is not a promise about java.util.ArrayList. The pinned OpenJDK17 ArrayList source uses a preferred growth of half the old capacity, with minimum-required/limit handling. A fixed array is preferable when length is known and indexed primitive storage matters; dynamic storage is useful when an append count is not known in advance.

Prerequisites are references, equality and basic loops. This chapter emphasizes input/output contracts and invariants, not elementary syntax. Decide whether mutation is allowed and whether ordering, original indices, duplicates or physical length matter before selecting a pattern.

## B — Mathematical distinctions and invariants

### Subarray, subsequence and subset

A nonempty subarray is a contiguous index interval `[left,right)`. There are n(n+1)/2 because each left index has n−left possible right endpoints. A subsequence selects positions in increasing original order, allowing gaps. A positional subset selects which indices belong; it can be displayed in increasing index order but its membership concept has no sequence ordering. There are2^n positional selections including empty, because every position has an independent take/skip decision.

Equal values complicate **distinct value outputs**: `[2,2]` has two different one-position selections, but both print the value sequence `[2]`. Thus2^n counts choices of positions, not necessarily distinct printed subsequences or value sets. Multiset/subset deduplication is a separate contract. Copying all subarrays' values costs Θ(n³) total stored elements, while merely listing their start/end descriptors is Θ(n²).

### Frequencies and duplicates

A frequency map invariant is count[v]=occurrences of v in the processed prefix. Incrementing exactly the current value preserves it. A set only records membership; insertion failure reveals that a value appeared earlier. A bounded counter array is an alternative when every value lies in a small known[min,max] range; offset each value by min after validating the range and numeric width.

### Missing one value in0..n

Under the guarantee of n distinct values drawn from0..n, XOR all indices0..n−1, all values and n. Every present number cancels because x XOR x=0; the sole missing number remains. Distinctness is essential: `[1,1]` is not a valid instance. The checked API uses a boolean presence array to validate it, while the trusted API assumes distinctness and has constant working space. Their total memory costs differ intentionally.

### Logical modification and stable order

A compaction loop keeps a write index≤read index. Its prefix contains retained values in original order; writing earlier slots cannot corrupt unread positions. `compactNotEqual` returns the meaningful prefix length and leaves suffix unspecified. `moveZeros` compacts nonzeros then fills the remaining physical slots with zero. Stable alternating-sign rearrangement preserves order within the nonnegative and negative groups, alternates starting nonnegative while both groups exist, then appends any excess group. It does not promise full alternation when counts make that impossible.

## C — Representation sketches

```text
Fixed int array:   [3 | 0 | 4 | 0]    length4
Compacted prefix:  [3 | 4 | ? | ?]    logical size2, physical length4
Move zeros:       [3 | 4 | 0 | 0]

[5,6,7]: subarray indices[0,2) -> [5,6]
         subsequence mask101  -> [5,7]
```

A Java int[][] contains row references rather than one guaranteed rectangular block; matrix-specific contracts appear in [the matrix lesson](../09-matrices/README.md).

## D — Algorithms and contracts

Count with a map for arbitrary values, or an offset array for a small bounded domain. Detect duplicates with a set if order preservation matters. To find one missing0..n value, either validate then XOR or rely explicitly on a distinct-input precondition. For compaction, scan left-to-right and write retained elements into the earliest free slot. For sign rearrangement, collect both groups in original order, interleave while both remain, then append the remaining group.

`nonemptySubarrayCount` promotes before arithmetic; `positionalSubsetCount` uses BigInteger for the count rather than silently overflowing long. `valuesAtMask` displays selected positions in original order and supports nonnegative masks for at most62 positions. It is an example selector, not a promise to enumerate all subsets at large n.

## E — Complete Java

[ArrayBasics.java](../examples/ArrayBasics.java) implements frequencies, bounded counts, duplicate lookup, trusted/checked missing-number routines, count formulas, mask selection, compaction, partition and stable sign rearrangement. The [dynamic array](../../00-foundations/examples/FoundationsLab.java) is canonical shared code, avoiding an unnecessary duplicate container implementation here. [ArrayBasicsChecks.java](../tests/ArrayBasicsChecks.java) compares results with independent counts, filtering, sorted multisets and generated valid missing-number inputs.

Run `DSA_JAVA_HOME=/path/to/jdk17 bash DSA/scripts/verify.sh` from the repository root.

## F — Normal and boundary dry runs

### Frequency/duplicate normal

For `[2,-1,2,0]`, count-map states are `{2:1}`, `{2:1,-1:1}`, `{2:2,-1:1}`, then `{2:2,-1:1,0:1}`. Set insertion of the second2 fails and reports a duplicate. With empty input, map/set are empty and duplicate result is false. Map iteration order is not part of the contract.

### Missing-number normal and invalid

Input `[3,0,1]`, n3. Seed answer3; index0/value3 gives3 XOR0 XOR3=0; index1/value0 gives1; index2/value1 gives2. Return2. Empty input has missing0. The checked method rejects duplicate `[1,1]`; the trusted method must not be used without its distinctness precondition.

### Compaction/move-zero normal

| Read position/value | Write position before | Action | Retained prefix |
|---|---:|---|---|
| 0 / 0 | 0 | Skip zero | [] |
| 1 / 1 | 0 | Write1 at0 | [1] |
| 2 / 0 | 1 | Skip zero | [1] |
| 3 / 3 | 1 | Write3 at1 | [1,3] |
| 4 / 12 | 2 | Write12 at2 | [1,3,12] |

Fill suffix with0 to obtain `[1,3,12,0,0]`; return nonzero count3. All zeros remain zeros with count0. Removing value0 through `compactNotEqual` returns the same prefix but does not promise the suffix contents.

### Stable sign rearrangement normal and imbalance

`[3,-1,2,-5,-2,4]` produces nonnegative group[3,2,4] and negative group[-1,-5,-2], giving `[3,-1,2,-5,4,-2]`. For `[-1,-2,3]`, output `[3,-1,-2]`: once nonnegative values are exhausted, append the stable negative tail. Zero belongs to the nonnegative group. An all-negative input remains in original order rather than inventing a nonnegative starting value.

### Positional counts and repeated values

For n3, nonempty subarrays=6 and positional selections=8. For `[2,2]`, masks01 and10 select different positions but both return `[2]`; mask00 returns empty. For n0, subarray count0 and positional selection count1. These edge values distinguish contiguous nonempty counting from positional selection with an empty choice.

## G — Multiple approaches

Duplicate detection by all pairs is O(n²)/O(1) space; sorting costs O(n log n) and changes order unless copied; hashing gives expected O(n) with O(n) space. Frequency arrays cost O(n+W) time/O(W) space for width W, and can be wasteful for a huge sparse range. Map counting costs expected O(n) time/O(d) space for d distinct values. Stable filtering into a new list is simple; in-place compaction removes that auxiliary result when the output contract permits a logical prefix.

A stable alternating result can use group buffers in O(n) extra space; a constant-space unstable predicate partition is a different contract, taught in [partition/selection](../03-partition-selection/README.md). Do not describe it as a stable replacement.

## H — Complexity and memory

Frequency/set scans are expected O(n), with key-count/membership storage O(d). Bounded counters allocate/initialize W slots, so O(n+W), not merely O(n) if W varies. Trusted XOR is O(n) time/O(1) workspace; checked validation adds O(n) space. Compaction/moveZeros are Θ(n) time/O(1) working space; alternateSignsStable is Θ(n) time/O(n) extra group/output storage. Count arithmetic for int n fits long for subarrays; constructing2^n as BigInteger stores O(n) bits, so it is not constant-space merely because it is one object. Mask selection is O(n) time and O(k) returned values, with n≤62 by this example's representation contract.

## I — Recognition

Ask whether positions or values are distinct, whether contiguity is required, and whether order must survive mutation. Fixed-index access suggests an array; growing append sequences suggest dynamic arrays; repeated arbitrary-key counts suggest hashing; small dense key ranges suggest direct counters. A static prefix after compaction is meaningful only with its returned length; reading the old full array can reintroduce removed values.

## J — Common mistakes

An array's length never shrinks after compaction. Distinct positions do not imply distinct value outputs. XOR missing-number logic needs exact range and uniqueness assumptions. Integer subtraction can overflow in offset calculation; boundedFrequencies computes width/offset in long before casting. Hash iteration order is unspecified. Reordering to alternate signs can preserve each group's order without preserving the entire original global order; define what stable means.

## K — Direct practice candidates

All official metadata/access is unverified; reported titles/difficulty come from the pinned secondary catalog. Related rows identify adaptations rather than claiming one unchanged method solves every problem.

| Candidate official link | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [217. Contains Duplicate](https://leetcode.com/problems/contains-duplicate/) | Easy | Membership/duplicate detection | Recommended | 20 min | Not Started |
| [268. Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Distinct0..n XOR contract | Recommended | 20 min | Not Started |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Stable zero compaction | Must Do | 20 min | Not Started |
| [27. Remove Element](https://leetcode.com/problems/remove-element/) | Easy | Logical retained prefix | Must Do | 20 min | Not Started |

[Attributed candidate data](../../problems.json) and [self-contained local adapters](../leetcode-solutions/README.md) record available examples. No online acceptance is claimed.
## L — Worked representative task

For candidate283's local task, move zeros to the end while preserving nonzero order. The prefix invariant and trace in F give `[1,3,12,0,0]` from `[0,1,0,3,12]`. For candidate27, remove a chosen value but return only the logical retained length; filling the suffix is unnecessary. For candidate268, `[3,0,1]` returns2 under the distinct0..n contract. The code deliberately exposes checked and trusted variants so validation cost is honest.

## M — Exercises

1. Implement map counts and duplicate detection, then compare with quadratic counting for signed arrays including zero and repeats.
2. Implement checked/trusted missing0..n variants; generate a full range, remove one value and shuffle, then test duplicates/range violations separately.
3. Implement move-zero and remove-value compaction; verify only the contractually meaningful prefix and, where specified, the zero suffix.
4. Implement stable sign interleaving with unequal groups; test both one-group-only cases and zero classification.
5. Count subarrays and positional subsets for n0..4, and show two masks of `[2,2]` that print equal value sequences.

Executable answers and independent oracle reasoning appear in [SOLUTIONS.md](../SOLUTIONS.md). Learner attempts remain unchecked by default.

## N — Interview questions

**Does remove-element change Java array length?** No; it returns a logical size. **Why map instead of counter array?** It depends on key range/density. **Why can XOR fail on malformed input?** Pair cancellation relies on exact uniqueness/range. **Follow-up:** adapt counting to a stream or an adversarial-memory budget and state which guarantees change.

## O — Revision

Remember physical versus logical size, positional versus value uniqueness, bounded versus sparse domains, and stable versus unstable rearrangement. Five checks: derive n(n+1)/2, distinguish2^n choices from distinct outputs, explain checked-XOR space, trace compaction, and handle unequal sign counts.

References: [OpenJDK17 ArrayList source](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/util/ArrayList.java) was retrieved and its grow/size implementation read on 2026-12-09. Its concrete growth policy is an implementation detail, distinct from the doubling teaching lab. [Research receipts](../../REFERENCES.md). Examples compile/execute on Java17.

[Previous: chapter home](../README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: reversal/rotation](../02-reversal-rotation/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../../00-foundations/04-problem-solving/README.md) · [Next lesson](../02-reversal-rotation/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
