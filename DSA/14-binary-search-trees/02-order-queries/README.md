# Bounds, global validation, ranks, ranges, BST LCA and lazy iteration

## A — Purpose and contract

minimum/maximum and floor/ceiling/predecessor/successor return OptionalInt,so every int remains valid data. Floor/ceiling are inclusive;predecessor/successor strict and do not require the query key to exist. kth uses1-based positive long rank and returns empty beyond size;Iterator/select-style APIs elsewhere may use0-based ranks. rangeSum includes both endpoints and returns0for reversed bounds. BST LCA requires both queried keys present,otherwise null. Validation rejects cycles/shared ownership and returns false for ordering violations.

## B — Invariant and correctness

Minimum follows left links because no other key can be smaller;maximum mirrors it. A lower-bound candidate stores the best eligible key while moving right for improvement,otherwise left;upper bounds mirror directions. Strict validation carries inherited exclusive bounds through every subtree,not just parent comparisons. Inorder is strictly increasing iff a proper binary tree is a strict BST. Iterator stack holds the pending left spine;its top is the next key. Range pruning discards subtrees wholly outside bounds. LCA is the first split/endpoint after confirming both members.

## C — Model

```text
sorted keys [-2,0,3,5], balanced root3,left0(left-2),right5
query3: floor3,ceil3,pred0,succ5
query2: floor0,ceil3,pred0,succ3
inorder iterator: -2,0,3,5; reverse: 5,3,0,-2
```

## D — Steps

Walk one branch for extrema/bounds. Validate proper identity ownership,then process Range(node,low,high)frames using long sentinels wider than all int keys. Iterator pushes the chosen left/right spine;next pops one node and pushes the opposite subtree spine. kth consumes kvalues. rangeSum uses a stack and only schedules potentially intersecting children. LCA searches both keys first,then descends while root lies wholly below/above their numeric interval.

## E — Complete Java

[BstAlgorithms.java](../examples/BstAlgorithms.java):minimum,maximum,bound,validate,Iterator,kth,rangeSum,lowestCommonAncestor. [BstChecks.java](../tests/BstChecks.java) compares bounds/ranks/iteration/ranges with TreeSet and includes global-bound/extreme/deep cases. Adapters[98](../leetcode-solutions/98/Solution.java),[230](../leetcode-solutions/230/Solution.java),[938](../leetcode-solutions/938/Solution.java),[235](../leetcode-solutions/235/Solution.java),[173](../leetcode-solutions/173/BSTIterator.java). Iterator requires no structural/key mutation while active;it is not fail-fast.

## F — Normal and boundary dry runs

Normal keys[-2,0,3,5]:min walks3→0→−2;max3→5. Query2 producesfloor0/ceil3/pred0/succ3;query3producesfloor3/ceil3/pred0/succ5. Boundary queryMIN has no floor/pred and upper result−2;queryMAX has no ceil/succ and lower result5. Empty returns absence for all.

Validation normal MIN/0/MAX withroot0passes widened bounds;boundaryroot5,right8,left-of8=4fails inheritedlow5though4<8locally. Duplicate keys fail strictness. kth-smallest1/4returns−2/5;kth-largest1/4returns5/−2;k0rejects,k5empty. Iterator initially pushes3/0/−2,then yields−2,0,3,5;empty iterator is exhausted. Reverse yields5,3,0,−2.

Range[−1,3]sums0+3=3;reversed[3,−1]returns0,emptytree0;MIN/0/MAXfullrange sums−1inlong. LCA(−2,0)descendsfrom3to0andreturns0;LCA(−2,5)=3. Identical queried keys return that existing node;an absent key returns null.

## G — Approaches

A sorted array supports bounds/ranks cheaply but updates shift elements. A basic BST's kth traversal is O(h+k);cached subtree sizes in AVL/treap/red-black sets support O(log n)rank/select. Validation can also use increasing inorder,but inherited bounds make ancestor constraints explicit. BST LCA exploits numeric order;arbitrary-tree LCA needs structural information from Chapter13.

## H — Complexity

Extrema/bounds/LCA O(h)time/O(1)navigation. Validation O(n)time/O(n)identity/frame workspace. Iterator O(h)initial/pending space,O(h)worst single next but O(1)amortized over a full O(n)walk. kth O(h+min(k,n))time. Range sum O(n)worst,O(h)pending stack,with pruning often reducing visits. Ordinary trusted BST queries do not validate first.

## I — Recognition

Clarify inclusive versus strict bounds and rank indexing. Presence-aware LCA differs from merely finding where two numbers would split. Lazy iteration is useful when only a prefix is needed;the input must remain stable. Aggregate arithmetic may need long even though individual keys are ints.

## J — Common mistakes

Do not use MIN/MAX int as absent sentinels or exclusive validation limits,validate only direct children,confuse predecessor with floor,claim basic kth is logarithmic,mutate during iteration,or subtract keys to compare. Do not interpret the arithmetic total as an int without the judge's range guarantee.

## K — Practice

Must Do98/230/938/235/173,reported Medium/Medium/Easy/Medium/Medium,25–45minutes. Canonical links appear in[Problems](../PROBLEMS.md). Metadata/access unverified;Not Started.173's standalone BSTIterator primary is independently discovered by the validator.

## L — Worked task

173withroot2,left1,right3firstpushes2/1;next returns1,then2andpushes3,then3andbecomesexhausted.235canreturnthecurrentrootwhenthequerykeysstraddleit,butonlyafterbothsearchesconfirmmembership.98acceptsMINandMAXasdatausinglongbounds.

## M — Exercises

1. Derive all four bound answers for present,absent,extreme and empty queries.
2. Trace iterator/rank/range/LCA cases and build an ancestor-bound violation that passes local child comparisons. [Answers](../SOLUTIONS.md#2-ordered-queries).

## N — Interview checks

Why OptionalInt? Full int domain remains available. Why is one next potentially O(h)? Its right subtree may have a long left spine. Why amortized constant? Each node pushes/pops once. Why presence checks for LCA? Otherwise an absent number can suggest a nonexistent structural query.

## O — Revision and references

Original TreeSet model checks cover these APIs with signed/extreme keys and deep iterative paths. Shared pinned OpenJDK TreeMap documents sorted-key behavior;[receipts](../../research/source-checks.json). Code/proofs/tests are original,no online acceptance claim.

[Chapter](../README.md) · [Exercises](../EXERCISES.md) · [Separate answers](../SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [235. Lowest Common Ancestor of a Binary Search Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree, Lowest Common Ancestor, Binary Lifting | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#235) | Not Started |
| [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#98) | Not Started |
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Medium | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Must Do | 40 min | [Three prompts](../../PRACTICE_HINTS.md#230) | Not Started |
| [173. Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Medium | Stack, Tree, Design, Binary Search Tree, Binary Tree, Iterator | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#173) | Not Started |
| [938. Range Sum of BST](https://leetcode.com/problems/range-sum-of-bst) | Easy | Tree, Depth-First Search, Binary Search Tree, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#938) | Not Started |

[Previous lesson](../01-search-update/README.md) · [Next lesson](../03-recovery-balanced-build/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
