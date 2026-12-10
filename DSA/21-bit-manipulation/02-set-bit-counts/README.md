# Power tests, popcounts and Kernighan clearing

## A — Purpose and contract

powerOfTwo asks about positive signed integers. countOnes counts every1in a32-bit word, including negative inputs; hammingDistance counts differing positions via XOR. bitCounts builds0..n counts with a numeric cap1million. These are separate signed-value versus bit-pattern questions.

## B — State and correctness

For nonzero x, subtracting1 flips its lowest1to0 and all lower zeros to1; x&(x−1) therefore clears exactly the lowest set bit. Repetition terminates after popcount iterations even for negative words under modulo2^32 arithmetic. A positive power of two has exactly one1, so x>0 and x&(x−1)==0. Table count[i]=count[i>>>1]+(i&1) removes its final bit and uses an earlier state.

## C — State diagram

```text
x=1100 →x-1=1011 →AND1000 →next0
counts0..5:0,1,1,2,1,2
hamming(0101,0011)=popcount0110=2
```

## D — Algorithm steps

Guard positivity for power test. Loop while word nonzero, clearing one bit/counter. Table initializes count0=0 and fills increasing i. Hamming applies the same count to a^b; no textual conversion is required.

## E — Executable Java

[BitAlgorithms.java](../examples/BitAlgorithms.java), standalone with a main. Newly generated without compilation or execution under the user instruction.

## F — Normal and boundary dry runs

Normal12(1100) clears to8then0, count2; powerOfTwo8true,12false. Boundary0 has count0/powerfalse,−1 has count32/powerfalse, MIN has count1 but is negative so powerfalse. bitCounts0 gives[0]; above table cap throws rather than returning incomplete counts.

## G — Approaches

A32-step scan and Integer.bitCount are useful alternatives; Kernighan does work proportional to set bits. Intrinsic/library implementation may be faster on hardware, so operation-count elegance is not a measured benchmark. A table shares half-index counts for many queries.

## H — Complexity

Kernighan O(popcount)≤32time/O(1)space, tableO(n)time/O(n)ints, Hamming same fixed-word bound. Fixed32does not imply the same bounds for arbitrary-length binary strings/BigInteger.

## I — Recognition

Count flags/sparse bits, compare words or recognize one-hot positive values. Define whether signedMIN is considered an unsigned2^31 power; this API’s positive-int power test deliberately says no.

## J — Mistakes and failures

Do not accept0 as a power, loop using signed>> until0for negative input, count decimal1digits, or assume one set bit means positive. Subtract-one wrap is intentional word arithmetic in this trick.

## K — Practice

LC231 Power of Two(Easy),191 Number of1Bits(Easy),338 Counting Bits(Easy);20/20/25minutes. Reported metadata/access unknown, Not Started.

## L — Worked reasoning

ForMIN, MIN−1 wraps toMAX; their AND is0, proving popcount1. The separate value>0 condition prevents a negative signed number being accepted as a positive mathematical power.

## M — Exercises

2. Trace12/−1/MIN and derive the half-index table. [Answers](../SOLUTIONS.md#2-counts).

## N — Interview checks

Why one iteration per1? Exactly one is removed. Why table source earlier? i>>>1<i for i>0. Does bitCount(−1) return an infinite count? No, int has32bits.

## O — Revision and references

Original explanations, complete generated Java17 and manually derived traces. Further testing/execution was waived on2026-12-10. [Validation policy](../../VALIDATION_REPORT.md) distinguishes prior results from new code. No official metadata/access or online acceptance is claimed; all learner practice statuses remain Not Started.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [338. Counting Bits](https://leetcode.com/problems/counting-bits/) | Easy | Bit Manipulation, Dynamic Programming | Must Do | 25 min | [Three prompts](../../PRACTICE_HINTS.md#338) | Not Started |
| [191. Number of 1 Bits](https://leetcode.com/problems/number-of-1-bits/) | Easy | Bit Manipulation, Divide and Conquer | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#191) | Not Started |
| [231. Power of Two](https://leetcode.com/problems/power-of-two/) | Easy | Bit Manipulation, Recursion, Math | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#231) | Not Started |

[Previous lesson](../01-java-word-model/README.md) · [Next lesson](../03-xor-occurrences/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
