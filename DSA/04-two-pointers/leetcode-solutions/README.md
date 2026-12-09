# Isolated two-pointer judge adapters

Each numbered folder has a standalone Solution.java and JudgeChecks.java. The root validator compiles each separately, supplying a temporary conventional ListNode with val/next for linked-list adapters. Shared repository classes are not required by these submission sources. This is local validation, not an online accepted-submission claim; official current metadata/constraints/access remain unverified.

| Candidate | Method | Approach |
|---:|---|---|
| 11 | maxArea | Shorter-container endpoint; checked long-to-int output |
| 18 | fourSum | Generic copied/sorted k-sum, unique value tuples |
| 26 | removeDuplicates | Sorted unique logical prefix |
| 80 | removeDuplicates | At-most2 retained prefix |
| 88 | merge | Backward meaningful-prefix merge; distinct arrays |
| 167 | twoSum | Sorted endpoint sum,1-based indices |
| 141 | hasCycle | Floyd reference-identity entry existence |
| 142 | detectCycle | Floyd cycle entry node identity |
| 876 | middleNode | Upper even middle; cyclic input rejects |

All arithmetic that may exceed int is promoted before operations. Candidate11 rejects an out-of-int result rather than wrapping; its broader standalone method returns long.18 sorts a copy and keeps duplicates only when they occupy distinct positions.167 empty output means no pair even if a current judge excludes that case. Related3Sum is also solved by the generic standalone method; [the hash chapter's adapter15](../../03-hashing/leetcode-solutions/15/Solution.java) provides a different complete approach. Shared array adapter42 and Strings contracts are linked from the dedicated lessons.

[Worked answers](../SOLUTIONS.md) · [Lessons](../README.md) · [Metadata](../../problems.json)
