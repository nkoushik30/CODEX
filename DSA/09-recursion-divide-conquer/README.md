# Chapter 09 — Recursion and Divide and Conquer

> **Coverage state: catalogued, instructional expansion in progress.** The checklist below records every minimum topic named in the supplied brief. It is not a claim that each item is already fully taught. Completed lessons, runnable code and verification are linked as they are authored.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Recursive functions.
- [ ] Base cases.
- [ ] Recursive cases.
- [ ] Call stack.
- [ ] Stack frames.
- [ ] Recursion trees.
- [ ] Direct and indirect recursion.
- [ ] Tail recursion.
- [ ] Multiple recursive calls.
- [ ] Parameterized recursion.
- [ ] Functional recursion.
- [ ] Recursive array problems.
- [ ] Recursive string problems.
- [ ] Subsequence generation.
- [ ] Subset generation.
- [ ] Pick and not-pick approach.
- [ ] Divide and conquer.
- [ ] Recursive binary search.
- [ ] Merge sort recursion.
- [ ] Quick sort recursion.
- [ ] Recurrence complexity.
- [ ] Stack overflow.
- [ ] Converting recursion into iteration.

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
