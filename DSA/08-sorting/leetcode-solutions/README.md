# Isolated sorting judge adapters

Each folder contains one self-contained Solution.java and JudgeChecks.java. Compile separately because class names repeat; the root [Java17 validator](../../scripts/README.md) isolates them and runs local interface checks. No online submission/acceptance is claimed; official current metadata/constraints/access remain unverified.

| Candidate | Method | Complete approach |
|---:|---|---|
|912|sortArray|Iterative heap sort, input-mutating O(n log n) worst/O(1) auxiliary|
|493|reversePairs|Cloned merge-based strict pair count, negative/extreme safe|

493 includes the merge helper and checks long-to-int narrowing rather than wrapping.912 returns the supplied sorted array. Every educational sort has complete standalone Java and differential tests even when no separate duplicate judge wrapper is necessary. Shared Arrays adapters215/75/41/448/268 retain their own contracts and worked lessons.

[Answers](../SOLUTIONS.md) · [Lessons](../README.md) · [Metadata provenance](../../problems.json).
