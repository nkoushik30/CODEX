# Rotated arrays, duplicate ambiguity and minimum search

## A — Purpose and contract

A rotated nondecreasing array has a sorted order cut at one position. With distinct values, at least one half is identifiable as sorted and permits logarithmic target elimination. Duplicates can hide which half crosses the cut, forcing conservative endpoint removal. Inputs are trusted valid rotations; arbitrary unsorted arrays are outside the contract. Distinct index returns−1 if absent, duplicate search returns boolean, and minimum returns OptionalInt for empty.

## B — Invariant and correctness

For distinct search, if a[left]≤a[mid], left half is sorted: retain it only when target lies[a[left],a[mid]), otherwise discard it. If not, right half is sorted and target must lie(a[mid],a[right]] to retain it. Equality at mid returns immediately; each retained region preserves any target. With duplicates, equal left/mid/right values cannot identify a half; after checking mid, target is different from those endpoints, so discarding both is safe but may remove only two positions.

Minimum compares mid to right: mid>right puts the minimum strictly right of mid; mid<right leaves a minimum at/before mid; equality may discard right because an equal mid remains. A minimum stays in[left,right] until one position remains.

## C — Model

```text
[4,5,6,7,0,1,2] : sorted left [4..7], sorted right [0..2]
[1,1,1,3,1] : equal endpoint/mid values hide the cut
```

## D — Steps

Check middle equality first; identify sorted half or shrink ambiguous equal endpoints. Use inclusive left/right with middle±1 for discarded positions. Minimum uses left<right and right=middle to retain a possible minimum. Empty behavior is explicit rather than reading a[0].

## E — Complete Java

[SearchExtensions.java](../examples/SearchExtensions.java): rotatedIndexDistinct,rotatedContainsDuplicates,minimumRotated. [SearchChecks.java](../tests/SearchChecks.java) rotates generated sorted distinct/duplicate arrays at every shift and compares target/minimum results with direct scans. Integer endpoints are compared without subtraction.

## F — Normal and boundary dry runs

Distinct normal[4,5,6,7,0,1,2],target0: mid3=7,left sorted but target outside→left4; mid5=1,left half[0,1] contains target→right4; mid4 hits0. Tricky singleton[1],target0 discards its only position then returns−1; empty−1.

Duplicate normal[1,1,1,3,1],3: left0/right4/mid2 all1→left1/right3; mid2=1 gives target outside sorted left→left3; mid3 hits3. Tricky all1s,target2 repeatedly discards equal ends and returnsfalse with linear worst-case work.

Minimum normal[2,2,2,0,1]: mid2=2>right1→left3; mid3=0<right1→right3; return0. Tricky all equal right-- until one remains, still correct but linear; empty OptionalInt.empty. A nonrotated strictly increasing array follows the same minimum logic and returns its first value.

## G — Approaches

Direct scan O(n) works without rotation structure. Distinct rotation search exploits identifiable sorted halves for O(log n). Finding a pivot then searching a sorted half is another approach, but duplicates complicate pivot detection and worst-case cost. A minimum-only query does not need target search or a separately stored pivot.

## H — Complexity

Distinct search O(log(n+1))/O(1). Duplicate target/minimum worst O(n), even though many inputs halve efficiently. Minimum is O(log n) on distinct values because ambiguous equality cannot arise while mid<right. No preprocessing/sortedness validation is included. Empty OptionalInt is distinct from a valid negative/minimum value.

## I — Recognition

A sorted sequence cut cyclically suggests rotated search. A binary-search label is insufficient to promise logarithmic work when duplicate ambiguity removes only one/two endpoints. Ask whether duplicates are allowed before choosing the proof.

## J — Common mistakes

Do not identify a sorted half from equal endpoints without considering duplicates, discard mid when minimum might be there, return a sentinel value that can be valid data, or claim O(log n) for all-equal absent searches. Target-domain comparisons do not require arithmetic differences.

## K — Practice

[33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) (reported Medium), [81. Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) (Medium), [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) (Medium), [154. Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) (Hard). Official metadata/access unverified; Must Do33/153, Recommended81/154;30–40 minutes; Not Started.

## L — Worked task

Local81 summary[2,5,6,0,0,1,2],target0 returns true and target3 false. Equal endpoints2 do not imply no rotation: they can surround the cut and duplicates. Local154[3,1,3] must retain the middle1 rather than discard all of one guessed sorted side.

## M — Exercises

1. Compare every rotation of short sorted arrays with scans for all nearby targets, including all-equal cases.
2. Prove minimum updates and explain why duplicates lose a worst-case logarithmic guarantee. [Answers](../SOLUTIONS.md).

## N — Interview checks

Why equal endpoints safe to shrink after mid mismatch? They equal a known non-target. Can minimum equal right? Yes, retaining an equal mid allows discarding that copy. Why OptionalInt? Empty is separate from any int payload. Is the rotation precondition validated? No, it is trusted.

## O — Revision and references

Draw the sorted half and explicit target interval; then trace all-equal ambiguity. Code/proofs original; [binary-search references](../../research/source-checks.json), retrieved2026-12-09.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#33) | Not Started |
| [153. Find Minimum in Rotated Sorted Array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/) | Medium | Array, Binary Search | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#153) | Not Started |
| [81. Search in Rotated Sorted Array II](https://leetcode.com/problems/search-in-rotated-sorted-array-ii/) | Medium | Array, Binary Search | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#81) | Not Started |
| [154. Find Minimum in Rotated Sorted Array II](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/) | Hard | Array, Binary Search | Advanced | 65 min | [Three prompts](../../PRACTICE_HINTS.md#154) | Not Started |

[Previous lesson](../01-bounds-invariants/README.md) · [Next lesson](../03-peaks-ternary/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
