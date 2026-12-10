# Chapter 24 — Advanced Algorithms

> All 21 minimum topics now have dedicated instruction and complete canonical/new source links, with manual traces and explicit optimization hypotheses. New execution checks were waived. Learner boxes remain unchecked.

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

## Dedicated lessons

1. [Sweep lines and event semantics](01-sweep-line/README.md)
2. [Meet in the middle with multiplicity-aware subset counts](02-meet-in-middle/README.md)
3. [Monotonic stacks and queues as dominance optimizations](03-monotonic-optimization/README.md)
4. [Offline last-occurrence queries versus Mo ordering](04-offline-queries/README.md)
5. [Binary lifting, LCA and Euler intervals](05-tree-indexing/README.md)
6. [Randomized selection, reservoir sampling and Fisher–Yates](06-randomized-sampling/README.md)
7. [Selecting exact string matching algorithms](07-string-matching/README.md)
8. [Advanced graph selection and invariant boundaries](08-advanced-graphs/README.md)
9. [Divide-and-conquer optimization for Monge partition DP](09-divide-conquer-dp/README.md)
10. [Knuth optimization for adjacent merging](10-knuth/README.md)
11. [Convex hull trick and discrete Li Chao envelopes](11-line-envelopes/README.md)
12. [Exact geometry, convex hulls and inclusive intersections](12-geometry/README.md)
13. [FFT fundamentals and approximate convolution](13-fft/README.md)
14. [NTT fundamentals and exact modular convolution](14-ntt/README.md)

## New Java sources

- [Offline, sweep, subset and randomized algorithms](examples/OfflineRandomAlgorithms.java)
- [DP optimizations and Li Chao](examples/OptimizedDynamicPrograms.java)
- [FFT/NTT](examples/FourierTransforms.java)

Each new source is independently compilable Java17; no execution checks were run.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Sweep lines and event semantics](01-sweep-line/README.md)
- [Meet in the middle with multiplicity-aware subset counts](02-meet-in-middle/README.md)
- [Monotonic stacks and queues as dominance optimizations](03-monotonic-optimization/README.md)
- [Offline last-occurrence queries versus Mo ordering](04-offline-queries/README.md)
- [Binary lifting, LCA and Euler intervals](05-tree-indexing/README.md)
- [Randomized selection, reservoir sampling and Fisher–Yates](06-randomized-sampling/README.md)
- [Selecting exact string matching algorithms](07-string-matching/README.md)
- [Advanced graph selection and invariant boundaries](08-advanced-graphs/README.md)
- [Divide-and-conquer optimization for Monge partition DP](09-divide-conquer-dp/README.md)
- [Knuth optimization for adjacent merging](10-knuth/README.md)
- [Convex hull trick and discrete Li Chao envelopes](11-line-envelopes/README.md)
- [Exact geometry, convex hulls and inclusive intersections](12-geometry/README.md)
- [FFT fundamentals and approximate convolution](13-fft/README.md)
- [NTT fundamentals and exact modular convolution](14-ntt/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
