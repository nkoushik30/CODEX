# Chapter 22 — Mathematical Algorithms and Number Theory

> **Instruction generated for all 26 minimum topics.** Manual derivations and Java 17 sources are included. New execution checks were skipped at the user’s request. Inventory boxes describe learner progress and remain unchecked.

## Learning outcomes

By the end of this chapter, explain when its structures and patterns apply, derive correctness from an invariant or recurrence, implement the core operations in Java 17, dry-run normal and boundary inputs, compare brute-force and optimized approaches, and justify time, auxiliary-space and recursion-stack costs.

## Complete minimum topic inventory

- [ ] GCD.
- [ ] Euclidean algorithm.
- [ ] Extended Euclidean algorithm.
- [ ] LCM.
- [ ] Prime number testing.
- [ ] Sieve of Eratosthenes.
- [ ] Segmented sieve.
- [ ] Prime factorization.
- [ ] Divisors.
- [ ] Modular arithmetic.
- [ ] Binary exponentiation.
- [ ] Modular exponentiation.
- [ ] Modular inverse.
- [ ] Fermat's Little Theorem.
- [ ] Euler's totient function.
- [ ] Chinese Remainder Theorem.
- [ ] Permutations and combinations.
- [ ] Pascal's triangle.
- [ ] Catalan numbers.
- [ ] Inclusion-exclusion principle.
- [ ] Pigeonhole principle.
- [ ] Matrix exponentiation.
- [ ] Fast Fibonacci.
- [ ] Basic probability.
- [ ] Nim game and Grundy numbers.
- [ ] Computational geometry fundamentals.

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

1. [GCD, Euclid, Bézout coefficients and LCM](01-euclid-bezout/README.md)
2. [Primality, sieves, factorization and divisors](02-primes-sieves-factors/README.md)
3. [Modular arithmetic, binary powers and Fermat inverses](03-modular-powers-inverses/README.md)
4. [Euler totient and compatible noncoprime congruences](04-totient-general-crt/README.md)
5. [Permutations, combinations, Pascal and Catalan counts](05-exact-combinatorics/README.md)
6. [Inclusion–exclusion and constructive pigeonholes](06-inclusion-pigeonhole/README.md)
7. [Associative matrix powers and fast-doubling Fibonacci](07-matrix-fast-fibonacci/README.md)
8. [Exact probability and impartial games](08-probability-nim-grundy/README.md)
9. [Exact computational geometry predicates](09-exact-geometry/README.md)

## Java sources

- [CombinatorialMath.java](examples/CombinatorialMath.java)
- [ExactGeometry.java](examples/ExactGeometry.java)
- [LinearGames.java](examples/LinearGames.java)
- [NumberTheory.java](examples/NumberTheory.java)

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md). These sources have not been compiled or executed after the testing waiver.

<!-- generated-chapter-index -->

## Complete subtopic index

- [GCD, Euclid, Bézout coefficients and LCM](01-euclid-bezout/README.md)
- [Primality, sieves, factorization and divisors](02-primes-sieves-factors/README.md)
- [Modular arithmetic, binary powers and Fermat inverses](03-modular-powers-inverses/README.md)
- [Euler totient and compatible noncoprime congruences](04-totient-general-crt/README.md)
- [Permutations, combinations, Pascal and Catalan counts](05-exact-combinatorics/README.md)
- [Inclusion–exclusion and constructive pigeonholes](06-inclusion-pigeonhole/README.md)
- [Associative matrix powers and fast-doubling Fibonacci](07-matrix-fast-fibonacci/README.md)
- [Exact probability and impartial games](08-probability-nim-grundy/README.md)
- [Exact computational geometry predicates](09-exact-geometry/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
