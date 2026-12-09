# Chapter 24 — Advanced Algorithms

> **Coverage state: catalogued, instructional expansion in progress.** The checklist below records every minimum topic named in the supplied brief. It is not a claim that each item is already fully taught. Completed lessons, runnable code and verification are linked as they are authored.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] Sweep line algorithms.
- [ ] Meet in the middle.
- [ ] Monotonic stack optimization.
- [ ] Monotonic queue optimization.
- [ ] Offline query processing.
- [ ] Binary lifting.
- [ ] Lowest common ancestor optimization.
- [ ] Euler tour techniques.
- [ ] Randomized algorithms.
- [ ] Reservoir sampling.
- [ ] Fisher–Yates shuffle.
- [ ] String matching algorithms.
- [ ] Advanced graph algorithms.
- [ ] Divide and conquer DP optimization.
- [ ] Knuth optimization.
- [ ] Convex hull trick.
- [ ] Computational geometry.
- [ ] Convex hull algorithms.
- [ ] Line segment intersection.
- [ ] Fast Fourier Transform fundamentals.
- [ ] Number Theoretic Transform fundamentals.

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
