# Chapter 04 — Two Pointers

Five A–O lessons cover the15 required topics, with Java17 implementations, proofs, normal/boundary traces, separate exercises/answers and nine conventional judge adapters. Linked array/string lessons provide substantive shared partition/water/palindrome implementations. These are base lessons pending the final topic-depth audit, not a claim of full handbook completion.

| Route | Scope | Runnable code |
|---|---|---|
| [1. Sorted sums](01-sorted-sums/README.md) | Opposite directions, sorted elimination,2/3/4/k-sum, movement proof | [PointerApplications](examples/PointerApplications.java), [TwoPointerPatterns](examples/TwoPointerPatterns.java) |
| [2. Compaction/partition](02-compaction-partition/README.md) | Same direction, duplicates, stable accepted prefixes, unstable partitions | [PointerApplications](examples/PointerApplications.java), [shared ArrayBasics](../01-arrays/examples/ArrayBasics.java) |
| [3. Palindromes/water](03-palindromes-water/README.md) | Exact mirrored checks, container bounds, rain-water boundary invariants | [PointerApplications](examples/PointerApplications.java), [shared water code](../01-arrays/examples/ArrayFamilies.java), [unit palindrome](../02-strings/examples/StringBasics.java) |
| [4. Merging](04-sorted-merging/README.md) | Front-minimum new output and back-maximum spare-capacity merge | [PointerApplications](examples/PointerApplications.java) |
| [5. Fast/slow](05-fast-slow/README.md) | Finite upper middle, cycle detection and entry, reference identity | [FastSlowPointers](examples/FastSlowPointers.java) |

```mermaid
flowchart TD
    A[State a maintained invariant] --> B[Prove a discarded region impossible]
    B --> C[Move pointers and preserve the invariant]
    C --> D[Bound total moves and include output costs]
```

Trusted sorted methods require nondecreasing input. kSum sorts a copy, accepts k≥2 and uses long targets; it returns unique value tuples, not index combinations. Heights must be nonnegative. Node algorithms compare identity, and finite middle rejects cycles. Exact palindrome methods compare UTF-16 units; filtering/casing/code-point policies are separate contracts.

Compile this chapter from the repository root:

```sh
mkdir -p /tmp/dsa-pointer-build
javac --release 17 -Xlint:all -Werror -d /tmp/dsa-pointer-build DSA/04-two-pointers/examples/*.java DSA/04-two-pointers/tests/*.java
java -cp /tmp/dsa-pointer-build PointerApplicationsChecks
java -cp /tmp/dsa-pointer-build FastSlowChecks
```

The [full validator](../scripts/README.md) also executes the shared array/string suites and isolates [nine judge adapters](leetcode-solutions/README.md), supplying temporary ListNode fixtures. Tests independently enumerate subset sums, endpoint areas and array outputs; an identity-set oracle checks every small finite-tail/cycle shape.

[Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice](PROBLEMS.md) · [Cheat sheet](CHEAT_SHEET.md) · [Revision](REVISION.md).

References: CP Algorithms Floyd/tortoise-and-hare source retrieved2026-12-09, pinned revision and hash in [source receipts](../research/source-checks.json); shared array/string lessons include their original references. Explanations, diagrams and implementations here are original. Official LeetCode metadata/current access/online acceptance remain unverified; [research limitations](../REFERENCES.md).

[Previous: hashing](../03-hashing/README.md) · [Handbook](../README.md) · [Next: sliding window](../05-sliding-window/README.md)

<!-- generated-chapter-index -->

## Complete subtopic index

- [Opposite pointers and sorted two/three/four/k-sum](01-sorted-sums/README.md)
- [Same-direction pointers, duplicate compaction and partition boundaries](02-compaction-partition/README.md)
- [Opposite endpoints for palindromes, containers and trapped water](03-palindromes-water/README.md)
- [Merging sorted sequences with forward and backward pointers](04-sorted-merging/README.md)
- [Fast/slow pointers: middle and Floyd cycle entry](05-fast-slow/README.md)

## References and evidence

Original explanations and Java implementations accompany the [attributed research references](../REFERENCES.md) and [dated source receipts](../research/source-checks.json). External metadata/access is not verified by local code or index generation. New code after the user’s testing waiver is unexecuted. [Exercises](EXERCISES.md) · [Separate answers](SOLUTIONS.md) · [Practice hints](../PRACTICE_HINTS.md).
