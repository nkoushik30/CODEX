# XOR cancellation, Single Number variants and missing values

## A — Purpose and contract

Occurrence-model preconditions matter: singlePairs assumes one singleton/others twice; singleTriples assumes one singleton/others three times; singleAmongK generalizes the latter to k; twoSingles assumes two distinct singletons/others twice. They do not build a full frequency validation map. missing expects distinct input values from0..n with one missing, checks range but not distinctness. Full signed int bits are supported.

## B — State and correctness

XOR is associative/commutative, x^x=0and x^0=x, so pairs cancel. For triples, each bit’s occurrence count modulo3is encoded by ones/twos; updating ones then twos cycles00→01→10→00when that input bit is1. General k counts each bit modulo k.

For two singles a,b, totalXOR=a^b≠0. Its lowest1is a bit on which they differ; partition by that bit and pairs still cancel within a group, leaving one exceptional value each. Missing XOR cancels both the complete index range0..n and present input values.

## C — State diagram

```text
[4,1,2,1,2] →4
[2,2,3,2] modulo3bits →3
[1,2,1,3,2,5] →singletons3,5
[3,0,1] from0..3 →missing2
```

## D — Algorithm steps

Apply the matching occurrence model, not a universal XOR recipe. Triples use two parallel-bit state registers; general k scans32 bit positions. Two-singles isolate all&−all, XOR within groups and return numeric-sorted results. Missing starts with n then XORs each index and value.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normal arrays produce the displayed outputs. Boundary singleton[MIN] remainsMIN in pair/triple models; negative exceptional values are reconstructed by their sign bit as well. Empty occurrence-model input rejects; empty missing-array returns0. Two-singles total0rejects, while invalid nonstandard multiplicities are otherwise a precondition violation rather than fully diagnosed.

## G — Approaches

Frequency HashMap solves general multiplicities with expectedO(n)space; sorting usesO(n log n)time and copying/mutation choices. Specialized bit cancellation usesO(1)word state only under exact multiplicity assumptions. Pair XOR cannot solve triples because three copies do not cancel.

## H — Complexity

Pairs/two-singles/missing/triple FSM O(n)time/O(1)words; general kO(32n). Counting a bit’s residue fits int under the per-stepmod invariant. Full frequency validation would require additional state/work not claimed by these constant-space APIs.

## I — Recognition

A rigid duplicate-frequency promise may permit algebraic cancellation or finite bit-state counting. If the promise is absent, choose an ordinary counting structure instead of guessing the exceptional multiplicity.

## J — Mistakes and failures

Do not deduplicate before XOR, use pair cancellation for triples, forget bit31, compute negative absolute values to reconstruct signed results, or call the range-only missing check a proof of input uniqueness.

## K — Practice

LC136/137/260/268, reported Easy/Medium/Medium/Easy;25/40/35/25minutes, Not Started. Official metadata/access unverified. Standalone practice interfaces preserve these model assumptions.

## L — Worked reasoning

Two exceptional3(011)and5(101)have XOR110; its isolated010bit places them in different groups. Every repeated value has the same partition bit on both copies, so it still cancels. Even when isolated bit isMIN, the word-mask argument remains valid.

## M — Exercises

3. Prove all cancellations and the two-register state cycle. [Answers](../SOLUTIONS.md#3-occurrences).

## N — Interview checks

Can XOR reveal which multiplicity promise was broken? Not generally. Why groups preserve pair cancellation? Equal values always choose the same group. Does a negative result mean failure? No.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |
| [137. Single Number II](https://leetcode.com/problems/single-number-ii/) | Medium | Bit Manipulation, Array | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#137) | Not Started |
| [260. Single Number III](https://leetcode.com/problems/single-number-iii/) | Medium | Bit Manipulation, Array | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#260) | Not Started |
| [268. Missing Number](https://leetcode.com/problems/missing-number/) | Easy | Bit Manipulation, Array, Hash Table, Math, Binary Search, Sorting | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#268) | Not Started |

[Previous lesson](../02-set-bit-counts/README.md) · [Next lesson](../04-masks-subsets-dp/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
