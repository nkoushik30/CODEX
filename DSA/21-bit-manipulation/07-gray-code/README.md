# Gray codes and invertible bit transforms

## A — Purpose and contract

binaryToGray treats an intas an unsigned32-bit word and returns its reflected Gray encoding g=b^(b>>>1); grayToBinary inverts it using prefix XORs. graySequence materializes0..2^n−1encodings for0≤n≤20. n0has one0word; the cyclic one-bit-neighbor claim is for n>0.

## B — State and correctness

At bit i, Gray stores b_i xor b_(i+1). XORing Gray bits from the most significant down telescopes all interior terms, recovering b_i. Thus inverse is g xor(g>>>1)xor(g>>>2)... untilzero. Consecutive binary integers flip a suffix of ones and its preceding0; under adjacent-bit XOR this changes exactly one Gray bit. The reflected construction also joins last tofirst by one bit for positive width.

## C — State diagram

```text
binary0,1,2,3 →Gray00,01,11,10
adjacent XORs01,10,01 and wrap10 each have one1
```

## D — Algorithm steps

Use unsigned right shift in the transform/inverse so negative words eventually clear. Sequence scans binary ranks and applies the transform. Enforce output width cap before1<<nallocation. Gray is an ordering/encoding, not a numerical monotonic representation.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normaln2gives[0,1,3,2]; inverseGray3(11)→binary2(10). Boundaryn0gives[0], not an empty list. Full-wordbinary−1encodesMINand inverseMINrecovers−1as a bit pattern. Negative width rejects, above20throws output-domain limit.

## G — Approaches

A reflected recursive construction creates the same order but needs copying/reversal conventions. Direct rank transform is simpler for random access. Gray can enumerate subsets with one membership change per step, while ordinary mask order may change many bits; neither changes the exponential output count.

## H — Complexity

ForwardO(1)word work, inverse≤32shifts/O(1)state; materializedn-bit sequence O(2^n)time/ints. No recursion. A constant-width formula does not make enumeration polynomial in n.

## I — Recognition

Use when neighboring ranks should change one flag, e.g.transition-state enumeration. Do not substitute Gray order into a DP that requires increasing subset cardinality or numeric mask dependencies without a new proof.

## J — Mistakes and failures

Do not use signed>>in the inverse untilzero, interpret Gray integers as sortedbinaryvalues, claim the n0self-cycle changes one bit, or allocate1<<32for a32-bit sequence.

## K — Practice

LC89 Gray Code(Medium),35minutes; metadata/access unknown, Not Started. Keep binary/Grayrepresentation distinctions explicit in any learner trace.

## L — Worked reasoning

For Gray11,11xor01=10, so binaryrank2. Forward10xor01=11verifies the inverse algebra manually. This is a transform identity, not a newly executed test.

## M — Exercises

7. Derive telescope, trace n2and explain wrap/empty-width behavior. [Answers](../SOLUTIONS.md#7-gray).

## N — Interview checks

Is a Gray sequence sorted by numeric value? No. Does one-bit adjacency mean every Gray code has the same convention? This API uses reflectedbinaryGray.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [89. Gray Code](https://leetcode.com/problems/gray-code/) | Medium | Bit Manipulation, Math, Backtracking | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#89) | Not Started |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |

[Previous lesson](../06-prefix-maximum-xor/README.md) · [Next lesson](../08-word-tricks/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
