# Chapter 00 — Foundations and Preparation

## Learning path

An algorithm is a finite, precise procedure that maps input to output. A useful solution states preconditions, guarantees termination, and explains resource use. DSA work begins with constraints: they bound input size, numeric range, memory, and repeated operations. Java's syntax matters less than the representation and invariant.

### Asymptotic notation

- `O(g(n))` is an eventual upper bound up to a constant factor.
- `Ω(g(n))` is an eventual lower bound.
- `Θ(g(n))` is both an upper and lower bound.

Big-O is not synonymous with worst case: state which input distribution and case are analyzed. For example, linear search is O(1) best case when the first item matches, and O(n) worst case; its worst-case bound is also O(n). Average-case claims require a stated probability model. Auxiliary space excludes input/output only when that convention is made explicit.

Amortized complexity bounds a sequence of operations, not a probability. Dynamic-array append is O(1) amortized: most appends write one slot; occasional resizing copies Θ(n) items, but geometric capacity growth spreads those copies across many appends.

### Recurrences and Master Theorem

For divide-and-conquer recurrence `T(n)=aT(n/b)+f(n)`, compare `f(n)` with `n^(log_b(a))` and verify the theorem's regularity conditions before applying a case. Example: merge sort has `2T(n/2)+Θ(n)=Θ(n log n)`. A recurrence outside theorem assumptions needs another method, such as a recursion tree or substitution proof.

Constraint estimation is a filter: 10^5 elements suggests one or `n log n` passes before quadratic pair enumeration, but runtime depends on constants, test-case multiplicity, memory and machine. Use `long` after deriving upper bounds on intermediate values; casting after an overflowing `int` multiplication is too late.

## Java-specific DSA basics

`int` is 32-bit signed and `long` 64-bit signed. `Integer`/`Long` wrappers can be null and incur boxing; compare values by value, not object identity. `HashMap`/`HashSet` require stable, consistent `equals` and `hashCode`. `TreeMap` keeps order; `HashMap` does not promise sorted iteration. `Comparable` defines natural order; `Comparator` custom order. Do not implement comparison as `a - b`, which can overflow. For queues and stacks, prefer `ArrayDeque` where null elements are not needed; `Stack` is legacy.

For command-line input, `BufferedInputStream` plus a small parser is useful at high volume; `BufferedReader` and `StringTokenizer` are simpler for ordinary constraints. Batch output with `StringBuilder` and `BufferedWriter`. Explain assumptions about whitespace and numeric range in a custom scanner.

## Interview method

Clarify input/output and edge behavior, construct a baseline, calculate its complexity, identify the bottleneck, propose an invariant-driven improvement, prove it, implement, test boundaries, then communicate complexity and tradeoffs. Keep the brute-force method as a small-input oracle when testing.

## Example: estimate before coding

For n=100,000, an all-pairs algorithm has roughly 5×10^9 comparisons and is unsuitable in ordinary time limits. Sorting plus a linear two-pointer scan takes O(n log n), while a hash-based scan is expected O(n) time and O(n) extra space. Which choice fits depends on whether sorting/mutation is allowed, whether original indices matter, and the required worst-case guarantees.

| Strategy | Time | Extra space | Tradeoff |
|---|---:|---:|---|
| All pairs | O(n²) | O(1) | Simple correctness baseline for small n. |
| Sort + two pointers | O(n log n) | sort-dependent | May mutate/lose original positions. |
| Hash lookup | Expected O(n) | O(n) | Hash collision and memory considerations. |

## Reference

Use [Java DSA reference](../JAVA_DSA_REFERENCE.md), [complexity sheet](../COMPLEXITY_CHEAT_SHEET.md), [pattern guide](../PATTERN_RECOGNITION_GUIDE.md) and the chapter problem ledger. LeetCode metadata remains unverified until source access is restored.

## Detailed foundation lessons

- [Algorithm characteristics, asymptotic cases, amortization and recurrences](01-analysis/README.md)
- [Java collections, generics, ordering and numeric safety](02-java-collections/README.md)
- [Fast input/output with exact sign, overflow and EOF handling](03-fast-io/README.md)
- [Learning and interview problem-solving method](04-problem-solving/README.md)

[Runnable examples](examples/FoundationsLab.java), [fast parser](examples/FastIO.java), [separate exercises/solutions](SOLUTIONS.md) and [checks](tests/FoundationsChecks.java) accompany these lessons.

<!-- generated-chapter-index -->

## Complete subtopic index

- [Algorithm analysis: bounds, cases and amortization](01-analysis/README.md)
- [Java 17 collections, types and ordering for DSA](02-java-collections/README.md)
- [Fast ASCII input and buffered output](03-fast-io/README.md)
- [Learning and interview problem-solving method](04-problem-solving/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
