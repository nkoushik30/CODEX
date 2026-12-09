# Isolated searching judge adapters

Each numbered folder has a standalone Solution.java and local JudgeChecks; compile folders separately because names repeat. Root verification uses strict Java17 and conventional interfaces. Shared computational methods are included, with no repository dependency. No online submission/acceptance is claimed; official current metadata/constraints/access remain unverified.

| Candidate | Method | Approach |
|---:|---|---|
|704|search|First exact match via lower bound|
|35|searchInsert|Lower-bound insertion|
|34|searchRange|Lower/upper and first equality|
|33|search|Distinct rotated half elimination|
|81|search|Duplicate-aware rotated existence|
|153|findMin|Rotated optional minimum, nonempty judge input|
|154|findMin|Same minimum with duplicate ambiguity|
|162|findPeakElement|Weak peak, strict under adjacent-unequal judge premise|
|69|mySqrt|Division-safe exact floor|
|1011|shipWithinDays|Ordered greedy minimum capacity|
|1552|maxDistance|Copied sorting, greedy maximum gap|

1011/1552 narrow long outputs with Math.toIntExact, rejecting out-of-int results rather than wrapping; broader standalone methods return long.153/154 throw on empty rather than fabricate a minimum. Rotated/sorted/peak contracts are trusted, not fully validated in each adapter. Shared matrix adapters74/240 retain their own complete sources and contract-specific tests. Ternary/exponential/predicate originals are executable standalone exercises rather than misleading unrelated judge wrappers.

[Worked answers](../SOLUTIONS.md) · [Lessons](../README.md) · [Metadata provenance](../../problems.json).
