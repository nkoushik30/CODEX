# Reversal and rotation: preserve a permutation of positions

## A — Different transformations

Reversal maps index i to n−1−i. A right rotation by k maps it to(i+k) mod n; order within the wrapped suffix/prefix is preserved, unlike reversal. Both rearrange the same values and can mutate the input without allocating another result, but that depends on the selected algorithm. “Mutates input” and “O(1) auxiliary space” are separate claims: a buffered routine may copy results back while still using O(n) temporary memory.

Use reversal for symmetry/order inversion and rotation for cyclic offsets. These routines do not sort values, so duplicates and negative values need no special numeric ordering. Prerequisites are index bounds, modulo normalization and two-pointer swaps.

## B — Invariants and algebra

Reversal keeps an unprocessed interval[left,right]. Before each swap, elements outside it already equal their final reversed values. Swap both ends, move inward, and preserve the invariant. The interval length shrinks by two; every position is handled at most once, proving termination and linear work. A middle singleton stays in place.

For right rotation, split input into A followed by B, where B is the last k normalized elements. The target is BA. Reversing all gives reverse(B)reverse(A). Reversing the first k gives B reverse(A), and reversing the rest gives BA. This proof depends on k being normalized into0..n−1 and handles repeated values without identifying them uniquely.

Normalize with Math.floorMod(distance,n), not a remainder expression that leaves negative offsets negative. Handle n=0 **before** modulo. The implementation returns immediately when normalized shift is0. A caller converting a left distance should avoid negating Integer.MIN_VALUE in int; promote to long when deriving the equivalent right offset, then normalize to the array size.

## C — Step frames

```text
Reversal:      [1 2 3 4 5] -> [5 2 3 4 1] -> [5 4 3 2 1]
Right by2:    [1 2 3 | 4 5]
Reverse all:  [5 4 | 3 2 1]
First2:       [4 5 | 3 2 1]
Rest:         [4 5 | 1 2 3]
```

The bar shows the post-reversal split at the normalized shift, not the original array's split position.

## D — Algorithms

`reverse` swaps symmetric endpoints in place. `reverseCopy` writes each source value into its reversed destination in a new array. For rotation, the repeated-shift baseline moves the last value to the front k times; the buffered approach writes source i to normalized destination using long arithmetic in the index sum, then copies back; the optimal-space approach uses the three reversals proven above.

All mutation methods act on the same caller-owned array; copying methods return a separate array. No method recursively calls itself, and private reverseRange is only called with valid internally constructed ranges.

## E — Runnable implementations

[ArrayAlgorithms.java](../examples/ArrayAlgorithms.java) provides `reverse`, `reverseCopy`, `rotateRightRepeated`, `rotateRightBuffered` and `rotateRight`. [CorePatternsChecks.java](../../tests/CorePatternsChecks.java) compares all rotation variants with an independent destination-index reference and verifies reversal against direct indexing plus the reverse-twice identity.

Run the root verification script with a Java17 JDK. The examples are not timing benchmarks; asymptotic comparisons below derive from work counts.

## F — Two dry runs per operation

### Reversal normal

| left/right before | Values swapped | Array after | New bounds |
|---|---|---|---|
| 0/4 | 1 and5 | [5,2,3,4,1] | 1/3 |
| 1/3 | 2 and4 | [5,4,3,2,1] | 2/2 |

Center3 needs no swap. Result is the reverse of the input at every mirrored index.

### Reversal boundary/repeats

For `[]`, left0/right−1 prevents entering the loop. For `[7]`, left=right=0, so it remains7. For `[2,2]`, one swap preserves equal values and terminates; the algorithm operates on positions rather than distinct-value identities. Reversing any of these twice restores the original.

### Right rotation normal

Input `[1,2,3,4,5]`, distance2. The repeated baseline produces `[5,1,2,3,4]`, then `[4,5,1,2,3]`. The buffer writes original positions0,1,2,3,4 to destinations2,3,4,0,1 respectively. Three-reversal frames in C produce the same result. These are different implementations of the same contract.

### Negative, zero and extreme offsets

For distance−2 and n5, normalized shift3 gives `[3,4,5,1,2]`; rotating left2 and right3 coincide. Distance0 or a multiple of5 is a no-op. Integer.MIN_VALUE normalizes to2 for n5, so the expected result is `[4,5,1,2,3]`, verified by the tests without an overflowing manual negation. Empty input returns before normalization, and a singleton always normalizes to0.

## G — Three useful approaches

One-step repeated shifting costs Θ(nk) for normalized k>0; it is an understandable baseline but quadratic worst case. Direct destination mapping uses Θ(n) work and Θ(n) temporary space. Three reversals retain Θ(n) work with O(1) scalar workspace, and its block algebra proves correctness. A cycle/juggling method is another linear/constant-space alternative, not needed to invent an intermediate performance tier; it requires its own cycle-coverage reasoning if added later.

For reversal, copy versus in-place swapping is the meaningful tradeoff; no artificial third algorithm is necessary.

## H — Complexity

In-place reversal performs floor(n/2) swaps, Θ(n) time/O(1) space; reverseCopy performs n writes and returns O(n) storage. Rotation repeated shifting is O(nk), k≤n−1, O(1) space. Buffer and reversal rotations take O(n) time when k≠0; both return in O(1) for n=0 or normalized k=0. Buffer allocates O(n) auxiliary space in the nontrivial case; reversal uses O(1). Read/write arithmetic is constant-width; value magnitudes do not affect position operations. No recursion stack is used.

## I — Recognition

A cyclic shift with preserved relative order suggests normalization plus block/cycle reasoning. Reversed order suggests symmetric positions. In-place rotation of an immutable view is impossible without changing the contract or returning a representation of an offset. If the array is extremely large and only reads are required, an index-offset view may avoid physically moving data, but must define mutation/lifetime semantics separately.

## J — Common mistakes

Modulo by zero on empty input is an error. Negative Java remainder is not a valid destination index. `i+shift` can overflow int before modulo, so the buffered implementation promotes first. Reversing the wrong blocks produces reverse(A)B rather than BA. Repeated shifting by the raw huge distance wastes time; normalize first. Filling a new buffer does not meet O(1) workspace even if it is later copied back into input.

## K — Direct practice candidates

All official metadata/access is unverified; reported titles/difficulty come from the pinned secondary catalog. Related rows identify adaptations rather than claiming one unchanged method solves every problem.

| Candidate official link | Reported difficulty* | Pattern / adaptation | Priority | Suggested time | Status |
|---|---|---|---|---|---|
| [189. Rotate Array](https://leetcode.com/problems/rotate-array/) | Medium | Normalized cyclic offset; local negative-distance extension | Must Do | 35 min | Not Started |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Related stable rearrangement, not rotation | Must Do | 20 min | Not Started |
| [48. Rotate Image](https://leetcode.com/problems/rotate-image/) | Medium | Coordinate rotation on square matrices; a different algorithm | Must Do | 35 min | Not Started |

[Attributed candidate data](../../problems.json) and [self-contained local adapters](../leetcode-solutions/README.md) record available examples. No online acceptance is claimed.
## L — Worked representative task

For candidate189's local task, rotate `[1,2,3,4,5]` right2 in place. Identify A=[1,2,3], B=[4,5], derive BA, then use the three reversals in C/F. The proof accounts for every position, not just endpoints. The standalone returns void with the array mutated; its judge adapter follows the same convention. Empty, singleton, duplicate and negative-offset cases are explicitly defined rather than inferred from one sample.

## M — Exercises

1. Implement in-place and copied reversal; verify mirrored indexing and the reverse-twice identity on empty/repeated/signed arrays.
2. Implement all three rotation approaches and compare outputs against direct destination mapping for small arrays.
3. Demonstrate an inverse rotation without negating a raw Integer.MIN_VALUE: normalize shift first, then use0 or n−shift as the inverse right offset.

Separate answers and relevant executable oracle code are in [SOLUTIONS.md](../SOLUTIONS.md).

## N — Interview questions

**Why do three reversals work?** Reverse the block order, then restore each block's internal order. **Why normalize first?** Equivalent offsets share the same permutation and avoid unnecessary work/invalid indices. **Can mutation still use extra memory?** Yes; distinguish ownership from workspace. **Follow-up:** design a lazy offset view for read-heavy usage and explain how an update is mapped.

## O — Revision

Remember mirrored indices, BA block target, floorMod normalization, empty handling and separate workspace costs. Five checks: prove a swap invariant, derive the block reversal identity, trace negative distance, avoid offset-addition overflow, and construct a safe inverse shift.

References: [OpenJDK17 Math source](https://github.com/openjdk/jdk17u/blob/fc0500fdcd9a31d4c7292a2fc98a5e68ade21e4a/src/java.base/share/classes/java/lang/Math.java) was retrieved and floorMod implementation/docs read on 2026-12-09, corroborating sign normalization and zero-divisor behavior. The public Oracle page remains unverified; used APIs compile/execute on Java17. [Research receipts](../../REFERENCES.md).

[Previous: array foundations](../01-array-foundations/README.md) · [Chapter home](../README.md) · [Main handbook](../../README.md) · [Next: partition/selection](../03-partition-selection/README.md) · [Practice](../PROBLEMS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [57. Insert Interval](https://leetcode.com/problems/insert-interval/) | Medium | Array | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#57) | Not Started |
| [994. Rotting Oranges](https://leetcode.com/problems/rotting-oranges/) | Medium | Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#994) | Not Started |
| [417. Pacific Atlantic Water Flow](https://leetcode.com/problems/pacific-atlantic-water-flow/) | Medium | Depth-First Search, Breadth-First Search, Array, Matrix | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#417) | Not Started |

[Previous lesson](../01-array-foundations/README.md) · [Next lesson](../03-partition-selection/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
