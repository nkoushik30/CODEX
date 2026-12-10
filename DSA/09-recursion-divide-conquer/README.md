# Chapter 09 — Recursion and Divide and Conquer

Six A–O lessons cover the23 required topics with explicit contracts/base/progress, call frames/trees, recurrence and space analysis, recursive/iterative Java17 examples, paired traces and separate exercises/answers. Canonical recursive search/sorting sources remain in their substantive chapters. These are base lessons pending final per-topic audit.

| Route | Scope | Complete Java |
|---|---|---|
| [1. Functions/frames](01-functions-frames/README.md) | Bases, direct/indirect/tail, accumulators, stack resources | [RecursionLab](examples/RecursionLab.java) |
| [2. Trees/recurrences](02-trees-recurrences/README.md) | Multiple children, call counts, local work versus live depth | [RecursionLab](examples/RecursionLab.java), [shared sorts](../08-sorting/README.md) |
| [3. Arrays/strings](03-arrays-strings/README.md) | Functional/parameterized sums, max, unit reverse/palindrome | [RecursionLab](examples/RecursionLab.java) |
| [4. Pick/not-pick](04-pick-not-pick/README.md) | Positional subsequences/subsets, copies/undo, output budgets | [RecursionLab](examples/RecursionLab.java) |
| [5. Divide/conquer](05-divide-conquer/README.md) | Balanced sum, recursive binary/merge/quick contracts | [RecursionLab](examples/RecursionLab.java), [search](../07-searching/examples/SearchExtensions.java), [sort](../08-sorting/README.md) |
| [6. Iteration/stack](06-iteration-stack/README.md) | Loop conversions, explicit continuation/return frames | [RecursionLab](examples/RecursionLab.java) |

```mermaid
flowchart TD
    A[Define recursive contract] --> B[Correct base and decreasing measure]
    B --> C[State before and after child calls]
    C --> D[Prove result and recurrence]
    D --> E[Separate total work from live stack and output]
    E --> F[Choose recursion, loop or explicit frames]
```

Inputs are non-null. Factorial/parity require nonnegative n; exact BigInteger arithmetic does not remove stack/numeric resource costs. Ordinary Java does not guarantee tail-call elimination. Recursive chain examples are intended for bounded learning inputs; iterative/balanced methods handle deep cases safely without guessing a universal recursion threshold. Text operates on raw UTF-16 units. Generation is positional/exclude-first, retains equal-content multiplicity, returns immutable copies and checks a positive output-count budget before traversal; a count budget is not a guarantee of available bytes.

From repository root:

```sh
mkdir -p /tmp/dsa-recursion-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-recursion-build DSA/09-recursion-divide-conquer/examples/*.java DSA/09-recursion-divide-conquer/tests/*.java
java -cp /tmp/dsa-recursion-build RecursionChecks
```

The [full validator](../scripts/README.md) also checks shared search/sorts and [two judge adapters](leetcode-solutions/README.md): subset generation and an iterative reverse conversion for long char arrays. Independent checks use product loops, parity arithmetic, direct range/max/unit mappings and positional masks; safely test20,000-element explicit/balanced/iterative alternatives. They do not deliberately overflow the JVM stack or claim a universal safe depth.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References retrieved2026-12-09: OpenJDK17 StackOverflowError plus shared CP binary and Princeton Merge/Quick sources. [Receipts](../research/source-checks.json); [actual local Java17 bytecode](../research/recursion-bytecode.txt) shows recursive invokes/returns without making a universal JIT claim. Code/proofs/traces/diagrams are original. Official LeetCode metadata/access/online acceptance remain unverified; [research limits](../REFERENCES.md).

[Previous: sorting](../08-sorting/README.md) · [Handbook](../README.md) · [Next: linked lists](../10-linked-lists/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Recursive contracts, base/progress cases, frames, direct/indirect and tail calls](01-functions-frames/README.md)
- [Recursion trees, multiple calls, recurrences and live stack depth](02-trees-recurrences/README.md)
- [Recursive array/string problems and parameterized versus functional state](03-arrays-strings/README.md)
- [Subsequences/subsets, pick/not-pick and exponential output budgets](04-pick-not-pick/README.md)
- [Divide/conquer contracts, recursive binary search, merge and quicksort](05-divide-conquer/README.md)
- [Stack overflow, loop conversion and explicit return-frame simulation](06-iteration-stack/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
