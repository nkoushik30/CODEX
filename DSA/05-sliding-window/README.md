# Chapter 05 — Sliding Window

Six A–O lessons cover the16 required topics with explicit validity/monotonicity proofs, Java17 sources, paired normal/boundary traces, exercises and separate answers. Shared substantive Strings lessons provide minimum cover/unique-window depth. This is base instruction pending final audit; catalog rows, passing tests and online acceptance are separate claims.

| Lesson | Scope | Code |
|---|---|---|
| [1. Fixed/variable](01-fixed-variable/README.md) | Rolling sums, expansion/contraction, shortest nonnegative threshold | [WindowPatterns](examples/WindowPatterns.java), [WindowApplications](examples/WindowApplications.java) |
| [2. Distinct counts](02-distinct-counts/README.md) | Longest valid, at-most suffix counts, exactly-K subtraction | [Both example classes](examples/WindowApplications.java) |
| [3. Frequency windows](03-frequency-windows/README.md) | Permutation existence/all starts, minimum cover | [WindowApplications](examples/WindowApplications.java), [shared StringWindows](../02-strings/examples/StringWindows.java) |
| [4. Positive products](04-positive-products/README.md) | Exact strict-bound product counts without overflow | [WindowApplications](examples/WindowApplications.java) |
| [5. Monotonic deque](05-monotonic-deque/README.md) | Fixed minimum/maximum, expiry and dominance | [WindowApplications](examples/WindowApplications.java) |
| [6. Failure/signed sums](06-failure-signed/README.md) | Counterexamples, shortest nonempty signed prefix/deque | [WindowApplications](examples/WindowApplications.java) |

```mermaid
flowchart TD
    A[Contiguous range task] --> B{Fixed size or monotone validity?}
    B --> C[Fixed: roll exact state]
    B --> D[Monotone: prove expansion and contraction]
    B --> E[Signed sum: ordinary feasibility may fail]
    E --> F[Prefix relation plus proven map or deque]
```

All arguments are non-null. Distinct array counters permit every int. Text routines use UTF-16 units, including raw surrogate units. Products require factors>0, nonnegative sums require values≥0, while signed shortest uses a different prefix invariant. Nonnegative minimum permits empty length0 when target≤0; signed shortest always requires nonempty ranges and returns0 only for no answer. Adapter862 translates that missing0 to−1.

From repository root:

```sh
mkdir -p /tmp/dsa-window-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-window-build DSA/05-sliding-window/examples/*.java DSA/05-sliding-window/tests/*.java
java -cp /tmp/dsa-window-build WindowChecks
```

The [full Java17 validator](../scripts/README.md) also runs shared Strings minimum-cover tests and compiles [eight isolated adapters](leetcode-solutions/README.md). Independent checks enumerate ranges/windows, use sets/sorting for distinct/permutation facts and BigInteger for exact product classification. They do not use the same pointer state as the optimized methods.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Problems](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

Reference retrieved2026-12-09: CP Algorithms minimum stack/queue and indexed candidate expiry; [pinned URL/revision/hash](../research/source-checks.json). Related Java/Strings sources are linked by the shared lessons. Proofs/implementations/traces are original. Official LeetCode metadata/access and online acceptance remain unverified; [research limitations](../REFERENCES.md).

[Previous: two pointers](../04-two-pointers/README.md) · [Handbook](../README.md) · [Next: prefix/range](../06-prefix-range/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Fixed windows, monotone variable windows and shortest nonnegative sums](01-fixed-variable/README.md)
- [Distinct windows, at-most counting and exactly-K subtraction](02-distinct-counts/README.md)
- [Frequency windows: permutations and minimum covering substrings](03-frequency-windows/README.md)
- [Positive-product windows with pre-multiplication overflow guards](04-positive-products/README.md)
- [Monotonic deque for fixed-window minimum and maximum](05-monotonic-deque/README.md)
- [When ordinary windows fail: shortest signed sum via prefix deque](06-failure-signed/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
