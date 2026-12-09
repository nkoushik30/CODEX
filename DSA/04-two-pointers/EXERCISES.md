# Two Pointers — exercises

Attempt before [the separate answers](SOLUTIONS.md). State preconditions, mutation, tie/output semantics, invariant, safe movement and complexity. Verify at least one ordinary and boundary case per routine.

1. Prove sorted pair elimination for sums too small/large; compare existence with all index pairs, including overflow-safe extreme values.
2. Implement unique three/four/k-sum for k≥2 without mutating input. Compare k2..5 with subset enumeration; preserve repeated values when they occupy distinct positions.
3. Implement sorted unique and at-most-limit compaction. Ignore stale suffix cells; test limit0/1/2 and empty input.
4. Partition by a predicate in place, then implement a stable-copy alternative. Exhibit a swap that changes rejected-item order. Revisit the shared Dutch three-region invariant.
5. Check exact unit palindromes; compare emoji unit/point semantics with the shared StringBasics methods. Do not silently add filtering/casing.
6. Implement container maximum with a shorter-endpoint proof and compare with all endpoint pairs. Test equal heights, invalid negatives and long area.
7. Contrast the container proof with trapped-water boundary maxima. Reproduce the shared water normal/monotone/extreme cases and explain prefix versus constant-space approaches.
8. Merge two sorted arrays into a new output, then into spare destination capacity from the back. Test empty prefixes, duplicates, invalid counts and alias rejection.
9. Return the upper middle of a finite singly linked list, including null/singleton/even input, and reject cycles.
10. Find cycle entry by reference identity and compare with a visited-identity set. Test all short tail/cycle entry positions, self-loops and repeated payloads.

Runnable answers are in the linked [lesson route](README.md); [independent tests](tests/PointerApplicationsChecks.java) are provided for reassessment. Current judge metadata/access remain unverified.
