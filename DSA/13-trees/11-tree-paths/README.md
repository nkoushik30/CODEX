# Tree paths: root-to-leaf output, target filtering and arbitrary downward sums

## A — Purpose and contract

A root-to-leaf path starts at root and ends at an actual leaf. rootToLeafPaths returns all such value lists,left-first;rootToLeafSum filters by a long target. Empty tree has NO path,even target0. countDownwardSum counts NONEMPTY ancestor-to-descendant paths with any start/end,not necessarily root or leaf. Values may be negative/zero,repeated and extreme. Inputs are unchanged and validated as proper trees. Lists are immutable snapshots;numeric sums/counts are checked longs.

## B — Invariant and correctness

Path frames maintain a shared list equal to the active root-to-current route. Enter appends,exit removes exactly that node;copy only at qualifying leaves so later rollback cannot corrupt outputs. Downward counting maintains frequencies of prefix sums on the CURRENT ancestor route,including the virtual prefix0before root. A path ending at sumS has targetT exactly when an earlier prefix isS−T. Query BEFORE adding current prefix to exclude empty paths;remove it on exit to prevent sibling paths combining. Repeated equal prefixes contribute multiplicity,not just membership.

## C — Model

```text
sample paths: 1-2-4(sum7), 1-2-5(sum8), 1-3-6(sum10)
target7 downward: 1-2-4 and 2-5 -> count2
prefix frequencies belong only to ancestors of the current node
enter: query -> add; exit: decrement/remove
```

## D — Steps

Use explicit enter/exit PathFrame(node,parentSum,exit). Enter computes checked sum,appends value,schedules exit then right/left children. At a leaf copy if target absent or matched. Prefix variant starts{0:1},queries wanted=sum−target,adds its frequency to answer,increments sum frequency,and schedules exit rollback. An overflowing difference cannot equal any representable stored prefix,so it contributes zero without rejecting the whole target query. Prefix-sum arithmetic itself remains checked.

## E — Complete Java

[TreeRelations.java](../examples/TreeRelations.java):rootToLeafPaths,rootToLeafSum,paths,countDownwardSum. [TreeRelationChecks.java](../tests/TreeRelationChecks.java) compares recursive root-leaf lists/filters and an independent enumeration of every starting node/downward path. Adapters[112](../leetcode-solutions/112/Solution.java),[113](../leetcode-solutions/113/Solution.java),[437](../leetcode-solutions/437/Solution.java).112uses a separate early-return stack search rather than allocating every qualifying path;437checks the result's int conversion.

## F — Normal and boundary dry runs

Normal sample: enter1 gives[1], enter2 gives[1,2], enter4 copies[1,2,4]. Exit4 restores[1,2]; enter5 copies[1,2,5]. Exiting5/2 restores[1], then3/6 produces[1,3,6]. Target8 retains only[1,2,5]. For downward target7, node4's sum7 matches the virtual prefix0; node5's sum8 matches ancestor prefix1, representing2→5. Total2. The prefix for node2 is removed before exploring node3.

Boundary three-zero chain with target0: initial frequency0=1. Root queries1 match, then frequency becomes2; second queries2 matches, cumulative3, frequency3; third queries3, cumulative6. Exit rollback restores frequencies3/2/1. Null target0 has no paths and count0; singleton0 has one. Signed chain2→−2→2 has three downward target2 paths, so positivity pruning is invalid. If sum−target overflows, no representable stored prefix can match it.

## G — Approaches

Enumerating all start nodes and descending from each is O(n²)worst-case,used as the independent count oracle. Prefix frequencies give expected linear counting. Root-to-leaf output cannot be replaced by a scalar count:copying every returned path is part of its necessary output cost. If only existence is required,112can short-circuit at the first matching leaf without storing path lists.

## H — Complexity

Root-to-leaf methods O(n+total returned path elements)time;workspace O(n)because ownership validation retains maps,plusO(h)active path/frames and returned output. CountDownwardSum expectedO(n)time,O(n)total workspace including validation;active prefix map aloneO(h). Count can reach n(n+1)/2on zerochain,so long rather than int. No claim that a large requested path listing fits a constant memory budget.

## I — Recognition

Clarify allowed endpoints/direction before selecting recurrence. “Root-to-leaf,”“any ancestor-to-descendant,”and“any simple path”are different questions. The last belongs to the maximum-path metric lesson;this prefix method does not count paths that go upward then down another branch.

## J — Common mistakes

Do not accept a nonleaf prefix as a root-to-leaf answer,prune on sum>target with negative values,store the same mutable path object repeatedly,use a set instead of frequencies,insert before querying,or forget rollback before siblings. A missing long difference is not evidence that the entire query is invalid.

## K — Practice

Must Do112/113/437(reported Easy/Medium/Medium),estimate25/40/45minutes. [112](https://leetcode.com/problems/path-sum/),[113](https://leetcode.com/problems/path-sum-ii/),[437](https://leetcode.com/problems/path-sum-iii/). Metadata/access unverified;Not Started. Original negative/zero/target-extreme cases accompany them.

## L — Worked task

437zerochainlength3has6nonemptydownwardpaths:length1three,length2two,length3one. Querying after insertion adds an invalid empty path at each node.113sampletarget8returnsonecompletepath,while112target1mustreturnfalseonroot1withchild2because root1is not a leaf.

## M — Exercises

1. Trace the sample's path-list rollback and both target7downward matches.
2. Derive zerochainn(n+1)/2and test sibling contamination/negative values/empty root independently. [Answers](../RELATION_SOLUTIONS.md#1-paths).

## N — Interview checks

Why exit frames? They simulate recursive backtracking without JVM depth. Why virtualzero? It allows paths starting at root. Why query first? Empty current-to-current differences must not count. Why two different sum APIs? They admit different endpoints.

## O — Revision and references

Original relation suite passed111,507focused checks across2000randomtrees,all-start/path/serialization/transform oracles and20000-node iterative cases. Java17executed checked-long behavior;shared map/deque references:[receipts](../../research/source-checks.json). No online acceptance is claimed.

[Chapter](../README.md) · [Exercises](../RELATION_EXERCISES.md) · [Separate answers](../RELATION_SOLUTIONS.md)

<!-- generated-navigation -->

## Related practice and hints

Exact canonical lesson mappings appear first; remaining entries are **chapter extension practice**, whose output/state requirements may need adaptations. Reported difficulty/tags are secondary metadata; official verification/access unknown.

| Problem | Reported difficulty | Pattern tags | Priority | Estimate | Hints | Learner status |
|---|---|---|---|---|---|---|
| [113. Path Sum II](https://leetcode.com/problems/path-sum-ii/) | Medium | Tree, Depth-First Search, Backtracking, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#113) | Not Started |
| [437. Path Sum III](https://leetcode.com/problems/path-sum-iii/) | Medium | Tree, Depth-First Search, Binary Tree | Recommended | 40 min | [Three prompts](../../PRACTICE_HINTS.md#437) | Not Started |
| [112. Path Sum](https://leetcode.com/problems/path-sum/) | Easy | Tree, Depth-First Search, Breadth-First Search, Binary Tree | Recommended | 25 min | [Three prompts](../../PRACTICE_HINTS.md#112) | Not Started |

[Previous lesson](../10-positional-width/README.md) · [Next lesson](../12-tree-relations/README.md) · [Chapter](../README.md) · [Chapter problems](../PROBLEMS.md) · [Main handbook](../../README.md)
