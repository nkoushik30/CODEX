# Isolated sliding-window judge adapters

Each folder contains self-contained Solution.java and JudgeChecks.java; compile separately because class names repeat. The [root validator](../../scripts/README.md) checks Java17 compilation and local method interfaces. These are not online accepted-submission claims. Official current metadata/constraints/access remain unverified.

| Candidate | Method | Approach |
|---:|---|---|
| 209 | minSubArrayLen | Nonnegative sum, shortest qualifying shrink |
| 239 | maxSlidingWindow | Decreasing-value candidate indices |
| 438 | findAnagrams | All fixed permutation starts |
| 567 | checkInclusion | First fixed permutation occurrence |
| 643 | findMaxAverage | Exact long rolling sum then floating division |
| 713 | numSubarrayProductLessThanK | Positive factors, predivision guard |
| 862 | shortestSubarray | Signed prefix/deque; missing0→−1 |
| 992 | subarraysWithKDistinct | AtMost(K)−AtMost(K−1) |

713/992 narrow long counts with Math.toIntExact, rejecting out-of-int outputs rather than wrapping. Permutation methods use UTF-16 units; empty pattern matches every boundary, though a current judge may exclude it.209's shared helper permits zeros and empty length0 for target≤0;862's helper always requires nonempty. Positive-product input excludes0/negative values explicitly. Shared Strings adapter76 handles minimum cover without a conflicting duplicate submission file.

[Worked answers](../SOLUTIONS.md) · [Lessons](../README.md) · [Metadata provenance](../../problems.json)
