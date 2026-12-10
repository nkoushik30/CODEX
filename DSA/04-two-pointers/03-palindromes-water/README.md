# Opposite endpoints for palindromes, containers and trapped water

## A — Similar shape, different proofs

A left/right loop alone is not an algorithmic justification. Exact palindrome checking compares mirrored units. Container maximization discards a shorter wall using a geometric upper bound. Trapping water determines a bar's contribution from boundary maxima. The pointer directions look similar but their correctness arguments differ.

Palindromes here use exact UTF-16 units, with no case/punctuation filtering; [the Strings lesson](../../02-strings/02-frequency-order/README.md) covers code-point distinctions. Heights are nonnegative ints, and results use long. Empty/single heights produce area/water0. Input arrays are unmodified.

## B — Invariants and correctness

Palindrome: every removed outer pair agrees. A mismatch disproves the property; reaching the center proves every pair. Container: area=(right−left)*min(h[left],h[right]). If left is no taller, any narrower container keeping left has no higher limiting height and cannot beat the area just considered; discard left. If right is shorter, symmetrically discard right. This proves a globally optimal pair is either evaluated or safely dominated.

Trapping water differs: water[i]=max(0,min(maxLeft,maxRight)−h[i]). The shared two-pointer implementation advances the side whose known boundary maximum is smaller, because the other side already supplies a boundary at least that high. Its bar contribution is then fixed independently of the unknown interior. [Array water lesson](../../01-arrays/07-products-and-water/README.md) gives the exact implementation-specific traces and proof for the shared source; do not substitute the container's width argument.

## C — Picture

```text
palindrome:  a b b a -> compare outside pairs
container:   |             | -> width * shorter wall
trapped:     |__|_|__|       -> per-bar min(leftMax,rightMax)-height
```

## D — Steps

Palindrome checks units at left/right then moves both. Container validates nonnegative heights, records current area, then advances one endpoint at the shorter wall (left on ties). Water maintains left/right maxima and adds only a finalized bar's nonnegative contribution; use the shared prefix-max alternative as an independent conceptual comparison.

## E — Complete Java

[PointerApplications.java](../examples/PointerApplications.java): maxContainer. [StringBasics.java](../../02-strings/examples/StringBasics.java): palindromeUnits (standalone; main includes Unicode contrast). [ArrayFamilies.java](../../01-arrays/examples/ArrayFamilies.java): trappedWaterPrefix/trappedWater, detailed in [water instruction](../../01-arrays/07-products-and-water/README.md). [Pointer tests](../tests/PointerApplicationsChecks.java) independently enumerate all endpoint areas; existing string/array suites validate palindrome/water behavior. The root script compiles/runs all these named classes.

## F — Two dry runs per algorithm

Palindrome normal abba compares a/a then b/b→true. Tricky abca compares a/a then b/c→false; empty has no pairs and returns true. A lone emoji is not a unit palindrome, while its one-point representation is a point palindrome under the different method.

Container normal[1,8,6,2,5,4,8,3,7]: (left,right,area) states(0,8,8),(1,8,49),(1,7,18),(1,6,40),(2,6,24),(3,6,6),(4,6,10),(5,6,4), then stop; best49. Tricky[3,3,3]: first endpoints yield6, tie moves left; next yields3; return6. Empty/single return0. Heights[MAX,0,MAX] return4294967294L, requiring promotion before multiplication.

Water normal[2,0,2]: left/right maxima bound middle at2, so middle contributes2 and endpoints0; total2. Tricky[3,2,1] has no right retaining wall for any bar beyond its own level, so total0 despite a high left wall. Equal walls[2,2] trap0. The shared lesson traces its exact pointer order on longer/zero/boundary inputs and contrasts prefix storage with O(1) workspace.

## G — Approaches

Palindrome reversal needs O(n) storage; mirrored scan O(1). Container brute all pairs O(n²); shorter-endpoint scan O(n). Water brute scan both sides per bar O(n²), prefix maxima O(n) time/space, boundary-pointer method O(n) time/O(1) workspace. Returning area and trapped volume are different problems; a container does not sum per-bar water.

## H — Complexity

Palindrome O(n) time/O(1) auxiliary space. Container Θ(n) including full height validation and at most n endpoint changes, O(1) space. Shared two-pointer water Θ(n) time/O(1) extra space, prefix alternative O(n) space. Maximum int-indexed height/width products and totals fit long but can exceed int. Reusing the shared standalone sources does not certify online acceptance.

## I — Recognition

“Reads identically backward” suggests mirrored checks. “Choose two walls for maximum area” suggests a shorter-endpoint bound. “Total retained rain over all positions” suggests boundary maxima. Explain the output quantity before selecting a familiar loop.

## J — Mistakes

Moving the taller container wall has no safe-discard proof. Negative heights violate the geometric model and are rejected. Cast before multiplying; casting an overflowed int area is too late. Palindrome normalization/filtering is a separate task policy. Water maxima are not container endpoints' width calculation.

## K — Practice

[11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) (reported Medium), [42. Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/) (Hard), [125. Valid Palindrome](https://leetcode.com/problems/valid-palindrome/) (Easy). Official metadata/access unverified. Must Do11/42, Recommended125;30/45/20 minutes; Not Started.125 requires problem-specific filtering/casing beyond the exact method; do not submit it unchanged.

## L — Worked task

For local11 summary[1,8,6,2,5,4,8,3,7], indices1/8 give width7 and limiting height7→49. Discarding left index0 after area8 is safe: every pair keeping its height1 has smaller width and area≤8. This first elimination illustrates why the eventual optimum is never discarded unseen.

## M — Exercises

1. Compare maxContainer with exhaustive endpoint enumeration; include empty/equal/extreme heights and invalid negatives.
2. State separate invariants for palindrome, container and water, then use the shared sources to test one normal/one tricky case for each.

[Separate answers](../SOLUTIONS.md).

## N — Interview checks

**Why move shorter?** Its retained-endpoint alternatives are dominated. **Can both move on equal heights?** A justified variant may, while this code moves left for reproducibility. **Does rain volume include width between just two selected walls?** It sums per-bar contributions. **Does char palindrome mean human text palindrome?** Only under an explicitly chosen text policy.

## O — Revision

Reproduce the three different proofs and their edge cases. [Array water lesson](../../01-arrays/07-products-and-water/README.md) and [String contracts](../../02-strings/01-java-text/README.md) supply full related source/trace depth; research status is in [references](../../REFERENCES.md).

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Solutions](../SOLUTIONS.md) · [Handbook](../../README.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [11. Container With Most Water](https://leetcode.com/problems/container-with-most-water/) | Medium | Greedy, Array, Two Pointers | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#11) | Not Started |
| [141. Linked List Cycle](https://leetcode.com/problems/linked-list-cycle/) | Easy | Hash Table, Linked List, Two Pointers, Floyd Cycle Detection | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#141) | Not Started |
| [283. Move Zeroes](https://leetcode.com/problems/move-zeroes/) | Easy | Array, Two Pointers | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#283) | Not Started |

[Previous lesson](../02-compaction-partition/README.md) · [Next lesson](../04-sorted-merging/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
