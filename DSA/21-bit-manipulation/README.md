# Chapter 21 — Bit Manipulation

> Instruction for every minimum topic is linked below. Learner checklist boxes remain unchecked. See the coverage matrix for historical versus skipped execution evidence.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Binary number representation.
- [ ] Two's complement.
- [ ] AND, OR, XOR and NOT.
- [ ] Left and right shift.
- [ ] Signed and unsigned right shift in Java.
- [ ] Set, clear, toggle and check bits.
- [ ] Power of two.
- [ ] Counting set bits.
- [ ] Brian Kernighan's algorithm.
- [ ] XOR properties.
- [ ] Single Number variations.
- [ ] Missing number.
- [ ] Bitmask representation.
- [ ] Subset enumeration.
- [ ] Submask enumeration.
- [ ] Bitwise addition.
- [ ] Bitwise division.
- [ ] Maximum XOR.
- [ ] Bitmask DP.
- [ ] Gray code.
- [ ] Common bit-manipulation tricks.

## Lesson workflow

1. **Model the problem.** Record input size, constraints, required output, mutation rules and edge behavior. Write a small example and draw its state.
2. **Establish a baseline.** Describe a direct solution first; identify the operation that dominates its cost.
3. **Choose an invariant.** State what must remain true before/after each loop, recursion step or data-structure operation. Prove termination and correctness.
4. **Implement and trace.** The `examples/` directory contains standalone Java 17 programs. Match every dry-run table to executable behavior.
5. **Validate.** Cover empty/singleton/duplicate/extreme cases and compare optimized code with a brute-force oracle on generated small inputs when practical.
6. **Practice and review.** Use [chapter problems](PROBLEMS.md), separate [worked solutions](SOLUTIONS.md), [cheat sheet](CHEAT_SHEET.md) and [revision prompts](REVISION.md).

## Correctness and complexity checklist

For each algorithm, state assumptions and a loop/recursion invariant; explain why every valid candidate is considered and why no invalid candidate is returned. Derive the runtime from loop counts or recurrence. Separate auxiliary storage from output storage and count recursive frames. Use `long` when intermediate integer operations can exceed the 32-bit range; do not compare integers by subtraction in a comparator.

## Practice and navigation

- [Problems](PROBLEMS.md) · [Solutions](SOLUTIONS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md)
- [Chapter home](README.md) · [Main handbook](../README.md)

## Complete bit instruction

1. [Java word/shift model](01-java-word-model/README.md)
2. [Power tests and set-bit counts](02-set-bit-counts/README.md)
3. [XOR occurrence models](03-xor-occurrences/README.md)
4. [Masks, enumeration and shared subset DP](04-masks-subsets-dp/README.md)
5. [Bitwise arithmetic](05-bitwise-arithmetic/README.md)
6. [Prefix maximum XOR](06-prefix-maximum-xor/README.md)
7. [Gray transforms](07-gray-code/README.md)
8. [Word tricks and range prefixes](08-word-tricks/README.md)

All21 minimum topics now have content and complete [BitAlgorithms.java](examples/BitAlgorithms.java). Worked traces are manual and new code is untested at the user's explicit request. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice interfaces](leetcode-solutions/README.md). Fixed-width signed/unsigned/checked/clamped policies and occurrence-model assumptions are explicit.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Binary words, two’s complement and Java shifts](01-java-word-model/README.md)
- [Power tests, popcounts and Kernighan clearing](02-set-bit-counts/README.md)
- [XOR cancellation, Single Number variants and missing values](03-xor-occurrences/README.md)
- [Bitmask representation, subsets, submasks and state DP](04-masks-subsets-dp/README.md)
- [Carry-only addition and shifted-subtraction division](05-bitwise-arithmetic/README.md)
- [Maximum XOR through prefix sets and binary tries](06-prefix-maximum-xor/README.md)
- [Gray codes and invertible bit transforms](07-gray-code/README.md)
- [Common bit tricks: range prefixes, reversal and safe domains](08-word-tricks/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
