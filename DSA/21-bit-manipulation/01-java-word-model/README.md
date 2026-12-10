# Binary words, two’s complement and Java shifts

## A — Purpose and contract

Java int is a32-bit signed two’s-complement word, range−2^31..2^31−1. A bit pattern can also be interpreted unsigned0..2^32−1 by widening through Integer.toUnsignedLong. BitAlgorithms helpers validate bit/shift positions0..31; raw Java operators instead mask int shift counts by31 and long counts by63. Keep these two contracts distinct.

## B — State and correctness

For a negative int x, its word represents x modulo2^32; negation flips bits and adds1 modulo2^32. AND selects common1s, OR union1s, XOR unequal bits, NOT flips all32 positions. Left shift discards high bits/introduces low zeros; signed right replicates sign, unsigned right introduces high zeros. Set/clear/toggle/check with a one-bit mask follows the one-bit truth table independently at every position.

## C — State diagram

```text
-8 =11111111111111111111111111111000
-8>>1 =-4; -8>>>1 =2147483644
set bit1 of0101→0111; clear bit0→0100; toggle bit2→0001
```

## D — Algorithm steps

Construct masks with1<<position after helper validation. Set uses OR, clear AND complement, toggle XOR, check nonzero AND. binary32 pads Integer.toBinaryString to32 units. Use unsigned widening for numeric reporting; shifting is a word operation, not universally checked multiplication/division.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normal−8 right shifts give the displayed signed/unsigned values; setting bit1 of5 yields7. Boundary position31 mask isMIN (a valid one-bit WORD), and setting it changes the signed number’s sign. Raw1<<32 equals1 because Java masks the count; helperleftShift(1,32) rejects. MIN negation wraps toMIN in raw int arithmetic.

## G — Approaches

Convert to textual binary only for explanation/output; bit operators work directly on words. BigInteger gives arbitrary precision with different width/sign-extension semantics and cannot be substituted without defining a width. Boolean logical&&/|| are not per-bit integer operators.

## H — Complexity

Fixed-width operators areO(1); binary32 materializes32 characters. An algorithm looping over a variable-width BigInteger has different cost. No recursion/output beyond fixed text. Helpers prevent silent shift-distance masking from hiding an invalid index.

## I — Recognition

Use bit fields when every position has a defined flag/digit meaning. Ask whether the task wants signed numeric order or unsigned word order. A negative signed value does not imply many/only one stored bits.

## J — Mistakes and failures

Do not use>> to eventually clear a negative word, shift an int by32 expecting a new bit, compare bit31 masks as positive int, confuse~ with logical negation, or promise overflow-checked multiplication from<<.

## K — Practice

Local word-table exercises; related LC190 Reverse Bits/191 Number of1Bits, reported Easy,20–25minutes. Metadata/access unverified; examples cover the full int word domain.

## L — Worked reasoning

Two’s complement gives−1 as32ones. Unsigned shifting it once yields31ones=2147483647, while signed shift remains−1. The stored bits are identical before the operation; the operator determines the new high bit.

## M — Exercises

1. Draw operator truth tables and both shifts, including bit31/count32. [Answers](../SOLUTIONS.md#1-word-model).

## N — Interview checks

Why does raw int shift32 behave like0? Language masking, not a mathematical bit beyond the word. Is>>> an unsigned int type? No, its result is still int.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [190. Reverse Bits](https://leetcode.com/problems/reverse-bits/) | Easy | Bit Manipulation, Divide and Conquer | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#190) | Not Started |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |

[Previous lesson](../../20-tries/08-aho-corasick/README.md) · [Next lesson](../02-set-bit-counts/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
