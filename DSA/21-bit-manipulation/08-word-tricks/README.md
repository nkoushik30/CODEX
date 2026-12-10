# Common bit tricks: range prefixes, reversal and safe domains

## A — Purpose and contract

xorZeroTo/xorRange and rangeAnd operate on unsigned32numeric values represented in long,0..2^32−1. reverseBits reverses all32positions and returns an intword. Hamming distance counts XOR bits. Lowbit x&−xand clear-lowbit x&(x−1)use intentional modulo-word arithmetic, even atMIN.

## B — State and correctness

XOR0..nrepeats by nmod4: n,1,n+1,0; four consecutive aligned values cancel. Range XOR is prefix(high)^prefix(low−1). Range AND keeps only the common high-bit prefix of low/high: every lower varying position becomes0somewhere in the interval. Shift both bounds to equality, then restore zeros. Reversal moves one input low bit into the accumulating output highward per iteration.

## C — State diagram

```text
XOR0..0/1/2/3 =0/1/3/0
AND5..7:101,110,111 →100=4
reverse000...0001 →100...0000 (signedMINword)
```

## D — Algorithm steps

Validate unsigned word bounds/order. Handle low0without invoking a negative prefix query. RangeAND uses long shifts (up to32, valid for long)and returns restored common prefix. Reversal performs exactly32zero-fill steps, preserving leading/trailing zeros.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normal XOR3..6=3xor4xor5xor6=4; AND5..7=4. Boundary single-value ranges returnthat value; range0..unsignedMAXhasAND0andXOR0. Reverse1givesMIN; reverse0gives0. LowbitMINisMINas a one-bit mask, not a positive signed magnitude.

## G — Approaches

Scanning a numeric range can take billions of iterations; prefix algebra/common-prefix collapse takes constant/fixed-width work. LibraryInteger.reverse/bitCountare practical alternatives. Do not claim manual bit loops outperform intrinsics without measurements, which were waived.

## H — Complexity

PrefixXORO(1), rangeAND≤32steps, reversal32steps/O(1)state. The longrepresentation avoids sign-order ambiguity and permits high2^32−1. Validation is part of the API; arbitrary64-bitvalues are outside this32-bitword helper.

## I — Recognition

Ask whether a range aggregate has a periodic prefix or common-bit invariant. Distinguish XORaggregate from maximumpairXOR; they answer different questions despite sharing symbols.

## J — Mistakes and failures

Do not use Java intshift32to restore a32-bit prefix, lose high+1in int, reverse only untilinput0and drop trailing outputzeros, compare unsigned endpoints with a signedintorder, or introduce width-free NOTwithout defining a mask.

## K — Practice

LC201 Bitwise AND of Numbers Range(Medium),190 Reverse Bits(Easy);35/25minutes, Not Started. Reported metadata/access unverified. Original full-unsigned examples are broader than the nonnegative practice range.

## L — Worked reasoning

Bounds5(101)/7(111)shift once to2(10)/3(11), twice to1/1; restoring two zeros gives4(100). The original interval contains values with each lower bit0, while the shared high bit stays1.

## M — Exercises

8. Derive all prefix/reversal identities and unsigned boundaries. [Answers](../SOLUTIONS.md#8-tricks).

## N — Interview checks

Why keep longfor unsigned32? It has room for every nonnegative word value. Is arithmetic lowbit negation safe mathematically atMIN? It is intentional fixed-width wrap, not ordinary positive abs.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [201. Bitwise AND of Numbers Range](https://leetcode.com/problems/bitwise-and-of-numbers-range/) | Medium | Bit Manipulation | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#201) | Not Started |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [136. Single Number](https://leetcode.com/problems/single-number/) | Easy | Bit Manipulation, Array | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#136) | Not Started |

[Previous lesson](../07-gray-code/README.md) · [Next lesson](../../22-mathematics/01-euclid-bezout/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
