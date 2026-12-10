# Carry-only addition and shifted-subtraction division

## A — Purpose and contract

addWrap performs Java-style int addition modulo2^32; addChecked throws on signed overflow. divideChecked truncates towardzero and throws on zero divisor or MIN/−1overflow; divideClamped maps only that overflow toMAX for the practice interface. These deliberately differ from raw Java MIN/−1wrapping behavior. No arithmetic multiply/divide/modulo operators are used by the division loop.

## B — State and correctness

For each bit, a^b is the sum without carries and(a&b)<<1contains carries one position left. Replacing the operands by those preserves the modulo-word sum; carries move upward until none remain, at most32iterations. Signed overflow occurs when both inputs have the same sign but sum has the opposite sign.

Division widens before absolute value, then greedily subtracts divisor·2^bit from largest bit down whenever it fits. Remaining magnitude stays nonnegative and quotient bits record removed chunks; afterbit0the remainder is below the positive divisor. Apply sign afterward for truncation towardzero.

## C — State diagram

```text
5+3: (101,011)→(110,010)→(100,100)→(000,1000)→(1000,000)=8
7/3: subtract3<<1=6, quotient2,remainder1
-7/3 →-2, not floor -3
```

## D — Algorithm steps

Loop addition until carryzero; checked wrapper uses sign-bit overflow detection. For division rejectzero, cast dividend/divisor tolong before abs, scan bits31..0using long shifts, accumulate quotient bits, apply sign and range-check/clamp as the named API specifies.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Addition normal5+3returns8. Boundary MAX+1wrapsMIN but addChecked throws; −1+1returns0. Division normal−7/3returns−2. Boundary MIN/1returnsMIN, MIN/MINreturns1, MIN/−1throws checked or clampsMAX, divisor0throws. Widening before abs avoids abs(MIN) remaining negative.

## G — Approaches

Repeated subtraction takesO(quotient magnitude)and is impractical for large dividends; binary chunks take32steps. Primitive Java arithmetic is simpler when allowed, but its overflow policy differs from checked/saturated APIs. BigIntegeris another exact domain, not a fixed32-bit wrap substitute.

## H — Complexity

Addition≤32carry rounds/O(1)words; division32shift/subtract decisions/O(1)long state. Largest divisor magnitude2^31shifted31fits2^62, within long. Quotient overflow is handled explicitly rather than silently cast.

## I — Recognition

When arithmetic operators are restricted, binary positional representation exposes carries and powers-of-two quotient chunks. Define overflow/rounding semantics first; three plausible answers to MIN/−1belong to different APIs.

## J — Mistakes and failures

Do not use intabs onMIN, shift an intdivisor before widening, divide negative magnitudes directly without a rounding proof, add carry without moving it left, or confuse modular wrap with mathematical exactness.

## K — Practice

LC371 Sum of Two Integers(Medium),29 Divide Two Integers(Medium);35/50minutes. Reported metadata/access unknown;29 uses the clamped method. Newly generated code is not tested.

## L — Worked reasoning

For MIN/−1, magnitude quotient is2147483648, one aboveMAX. A cast would produceMIN; a checked API rejects and the clamped practice API choosesMAX. This is a contract decision, not a different quotient-bit algorithm.

## M — Exercises

5. Trace carries/chunks and all overflow/rounding boundaries. [Answers](../SOLUTIONS.md#5-arithmetic).

## N — Interview checks

Why at most32carry rounds? Carry bits only move toward discarded higher positions. Why long intermediate shifts? Valid intmagnitudes can include2^31.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [371. Sum of Two Integers](https://leetcode.com/problems/sum-of-two-integers/) | Medium | Bit Manipulation, Math | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#371) | Not Started |
| [29. Divide Two Integers](https://leetcode.com/problems/divide-two-integers/) | Medium | Bit Manipulation, Math | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#29) | Not Started |
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |

[Previous lesson](../04-masks-subsets-dp/README.md) · [Next lesson](../06-prefix-maximum-xor/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
